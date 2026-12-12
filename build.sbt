enablePlugins(JavaServerAppPackaging)
enablePlugins(DebianPlugin)

val scala3Version = "3.10.1"

lazy val root = project
  .in(file("."))
  .settings(
    name := "spikesbot",
    version := "1.0.0",

    scalaVersion := scala3Version,
    libraryDependencies += "net.dv8tion" % "JDA" % "6.7.0",

    Debian / maintainer := "TheSpikes#2212 <spikes.no2212@gmail.com>",
    Debian / packageSummary := "A discord bot for the FRC team The Spikes #2212",
    Debian / packageDescription := """A fun package description of our software, with multiple lines.
    source code available at: https://github.com/Spikes-2212-Programming-Guild/SpikesBot""",
    Debian / debianPackageDependencies := Seq("openjdk-25-jre-headless"),
  )
