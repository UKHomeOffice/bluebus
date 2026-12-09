ThisBuild / version := "v" + sys.env.getOrElse("DRONE_BUILD_NUMBER", sys.env.getOrElse("BUILD_ID", "DEV"))

scalaVersion := "2.13.18"

name := "bluebus"
organization := "uk.gov.homeoffice"
organizationName := "UK Home Office"
description := "Forked from https://github.com/sothach/bluebus"

val artifactory = "https://artifactory.digital.homeoffice.gov.uk/"

val pekkoVersion = "1.7.1"
val pekkoHttpVersion = "1.4.2"

libraryDependencies ++= Seq(
  "org.apache.pekko" %% "pekko-actor-typed" % pekkoVersion,
  "org.apache.pekko" %% "pekko-stream"      % pekkoVersion,
  "org.apache.pekko" %% "pekko-http"        % pekkoHttpVersion,
  "org.mockito"       % "mockito-all"       % "2.0.2-beta" % Test,
  "net.jadler"        % "jadler-all"        % "1.3.0"      % Test,
  "org.scalatest"    %% "scalatest"         % "3.2.20"     % Test
)

addCommandAlias("scalafmtAll", "all scalafmtSbt scalafmt Test/scalafmt")

Test / parallelExecution := false
dependencyUpdatesFailBuild := false
dependencyUpdatesFilter -= moduleFilter("org.scala-lang")
dependencyUpdatesFilter -= moduleFilter("org.apache.pekko")

Compile / wartremoverWarnings ++= Seq(
  Wart.Null,
  Wart.Throw,
  Wart.OptionPartial,
  Wart.TryPartial,
  Wart.AsInstanceOf,
  Wart.IsInstanceOf
)
Test / wartremoverWarnings += Wart.Null

publishTo := Some("release" at artifactory + "artifactory/libs-release")

trapExit := false
