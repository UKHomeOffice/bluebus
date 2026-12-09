ThisBuild / libraryDependencySchemes ++= Seq(
  "org.scala-lang.modules" %% "scala-xml" % VersionScheme.Always
)
addSbtPlugin("org.scalameta"          % "sbt-scalafmt"        % "2.6.1")
addSbtPlugin("org.scoverage"          % "sbt-scoverage"       % "2.4.4")
addSbtPlugin("org.wartremover"        % "sbt-wartremover"     % "3.5.7")
addSbtPlugin("com.timushev.sbt"       % "sbt-updates"         % "0.6.4")
addSbtPlugin("org.johnnei.scapegoat" %% "sbt-scapegoat"       % "1.3.7")
addSbtPlugin("software.purpledragon"  % "sbt-dependency-lock" % "1.5.1")
addDependencyTreePlugin
