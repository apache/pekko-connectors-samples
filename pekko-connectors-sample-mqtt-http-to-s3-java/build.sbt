organization := "org.apache.pekko"
name := "pekko-connectors-samples-mqtt-http-to-s3-java"

ThisBuild / scalaVersion := "2.13.18"

val PekkoVersion = "2.0.0"
val PekkoHttpVersion = "2.0.1"
val PekkoConnectorsVersion = "2.0.0"

libraryDependencies ++= Seq(
  "org.apache.pekko" %% "pekko-slf4j" % PekkoVersion,
  "org.apache.pekko" %% "pekko-stream" % PekkoVersion,
  "org.apache.pekko" %% "pekko-actor-typed" % PekkoVersion,
  "org.apache.pekko" %% "pekko-actor" % PekkoVersion,
  "org.apache.pekko" %% "pekko-http" % PekkoHttpVersion,
  "org.apache.pekko" %% "pekko-connectors-s3" % PekkoConnectorsVersion,
  "org.apache.pekko" %% "pekko-connectors-mqtt" % PekkoConnectorsVersion,
  "com.fasterxml.jackson.datatype" % "jackson-datatype-jdk8" % "2.22.3",
  "com.fasterxml.jackson.datatype" % "jackson-datatype-jsr310" % "2.22.3",
  "ch.qos.logback" % "logback-classic" % "1.3.15"
)

licenses := Seq(("CC0", url("http://creativecommons.org/publicdomain/zero/1.0")))

javacOptions ++= Seq(
  "-Xlint:deprecation"
)
