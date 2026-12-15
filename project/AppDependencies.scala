import play.core.PlayVersion.current
import sbt._

object AppDependencies {

  val bootstrapVersion = "10.10.0"
  val playVersion      = "play-30"
  val mongoVersion     = "2.14.0"

  val compile: Seq[ModuleID] = Seq(
    "uk.gov.hmrc"       %% s"bootstrap-frontend-$playVersion" % bootstrapVersion exclude ("org.apache.commons", "commons-lang3"),
    "uk.gov.hmrc"       %% s"play-frontend-hmrc-$playVersion" % "13.19.0",
    "at.yawk.lz4"        % "lz4-java"                         % "1.16.0",
    "org.mozilla"        % "rhino"                            % "1.9.3",
    "ch.qos.logback"     % "logback-core"                     % "1.6.8",
    "ch.qos.logback"     % "logback-classic"                  % "1.6.8",
    "org.apache.commons" % "commons-lang3"                    % "3.22.0",
    "uk.gov.hmrc.mongo" %% s"hmrc-mongo-$playVersion"         % mongoVersion
  )

  val test: Seq[ModuleID] = Seq(
    "uk.gov.hmrc"            %% s"bootstrap-test-$playVersion" % bootstrapVersion,
    "uk.gov.hmrc.mongo"      %% "hmrc-mongo-test-play-30"      % mongoVersion,
    "org.scalatest"          %% "scalatest"                    % "3.2.20",
    "org.jsoup"               % "jsoup"                        % "1.23.2",
    "org.playframework"      %% "play-test"                    % current,
    "com.vladsch.flexmark"    % "flexmark-all"                 % "0.64.8",
    "org.scalatestplus.play" %% "scalatestplus-play"           % "7.0.2"
  ).map(_ % Test)
}
