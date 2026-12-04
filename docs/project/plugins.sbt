libraryDependencies += "org.scalameta" %% "scalameta" % "4.4.6"

addSbtPlugin("org.apache.pekko" % "pekko-sbt-paradox" % "2.0.0")
addSbtPlugin(("com.github.sbt" % "sbt-site-paradox" % "1.5.0").excludeAll(
  "com.lightbend.paradox", "sbt-paradox"))
