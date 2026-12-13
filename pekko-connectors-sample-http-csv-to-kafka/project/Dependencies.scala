import sbt._

object Dependencies {
  val scalaVer = "2.13.18"
  // #dependencies
  val ScalaTestVersion = "3.2.19"
  val PekkoVersion = "2.0.0"
  val PekkoHttpVersion = "2.0.1"
  val PekkoConnectorsVersion = "2.0.0"
  val PekkoConnectorsKafkaVersion = "2.0.0"

  val dependencies = List(
    "org.apache.pekko" %% "pekko-connectors-csv" % PekkoConnectorsVersion,
    "org.apache.pekko" %% "pekko-connectors-kafka" % PekkoConnectorsKafkaVersion,
    "org.apache.pekko" %% "pekko-actor-typed" % PekkoVersion,
    "org.apache.pekko" %% "pekko-stream" % PekkoVersion,
    "org.apache.pekko" %% "pekko-http" % PekkoHttpVersion,
    // Used from Scala
    "org.apache.pekko" %% "pekko-http-spray-json" % PekkoHttpVersion,
    // Used from Java
    "com.fasterxml.jackson.datatype" % "jackson-datatype-jdk8" % "2.22.3",
    "com.fasterxml.jackson.datatype" % "jackson-datatype-jsr310" % "2.22.3",

    "org.testcontainers" % "kafka" % "1.17.3",
    
    "org.apache.pekko" %% "pekko-slf4j" % PekkoVersion,
    "ch.qos.logback" % "logback-classic" % "1.3.15"
  )
  // #dependencies
}
