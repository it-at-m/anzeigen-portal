# For documentation see https://jboss-container-images.github.io/openjdk/
FROM registry.access.redhat.com/ubi9/openjdk-25-runtime:1.24-17@sha256:ae20c60e248b8466217a438a910881a627bf6f67f762e4875586a10a01b9b66b

# Copy runnable jar to deployments
COPY target/backend-*.jar /deployments/application.jar
