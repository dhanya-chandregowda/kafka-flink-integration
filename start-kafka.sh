#!/bin/bash

set -e

VOLUME_NAME=kafka-data
CLUSTER_ID_FILE=.kafka-cluster-id
DOCKER_IMAGE=confluentinc/cp-kafka:latest

echo "🔍 Checking for existing cluster ID..."

if [ -f "$CLUSTER_ID_FILE" ]; then
  CLUSTER_ID=$(cat $CLUSTER_ID_FILE)
  echo "✅ Found existing CLUSTER_ID: $CLUSTER_ID"
else
  echo "⚙️ Generating new Kafka CLUSTER_ID..."
  CLUSTER_ID=$(docker run --rm $DOCKER_IMAGE kafka-storage random-uuid)
  echo "$CLUSTER_ID" > $CLUSTER_ID_FILE
  echo "✅ Generated CLUSTER_ID: $CLUSTER_ID"
fi

echo "🧹 Formatting Kafka log directory volume ($VOLUME_NAME)..."

docker run --rm \
  -v $VOLUME_NAME:/var/lib/kafka/data \
  $DOCKER_IMAGE \
  bash -c "echo '
process.roles=broker,controller
node.id=1
controller.listener.names=CONTROLLER
listeners=PLAINTEXT://:9092,CONTROLLER://:9093
log.dirs=/var/lib/kafka/data
controller.quorum.voters=1@localhost:9093

offsets.topic.replication.factor=1
transaction.state.log.replication.factor=1
transaction.state.log.min.isr=1
' > /tmp/kafka.properties && \
  kafka-storage format --ignore-formatted --cluster-id $CLUSTER_ID --config /tmp/kafka.properties"

echo "🚀 Starting Kafka with Docker Compose..."
export KAFKA_CLUSTER_ID=$CLUSTER_ID
docker compose build
docker compose up -d