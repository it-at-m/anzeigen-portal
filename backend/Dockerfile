# For documentation see https://jboss-container-images.github.io/openjdk/
FROM registry.access.redhat.com/ubi9/openjdk-25-runtime:1.24-5

# Copy runnable jar to deployments
COPY target/backend-*.jar /deployments/application.jar
