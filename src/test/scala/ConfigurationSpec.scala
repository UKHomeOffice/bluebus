import java.net.{ URI, URL }
import java.time.Duration
import bluebus.configuration.SBusConfig
import configuration.SBConfig
import org.scalatest.concurrent.ScalaFutures
import org.scalatest.matchers.should.Matchers
import org.scalatest.wordspec.AnyWordSpec
import org.scalatest.BeforeAndAfterAll

class ConfigurationSpec extends AnyWordSpec with Matchers with ScalaFutures with BeforeAndAfterAll {

  "when the SBusConfig is created, it" should {
    "return the expected endpoint" in {

      val subject = SBusConfig(SBConfig.config)

      subject.endpoint shouldBe "http://127.0.0.1/test/messages"
      subject.tokenLease shouldBe Duration.ofMinutes(5)
      subject.timeout shouldBe Duration.ofSeconds(30)
    }

    "use the constructor defaults" in {
      val subject = SBusConfig(new URL("http://localhost"), "queue", "keyName", "key")

      subject.tokenLease shouldBe Duration.ofMinutes(1)
      subject.timeout shouldBe Duration.ofSeconds(30)
      subject.contentType shouldBe "application/json;charset=utf-8"
    }
  }

  "when the SBusConfig is called with an invalid queue name" should {
    "fail the requirement" in {
      the[IllegalArgumentException] thrownBy {
        SBusConfig(rootUri = new URL("http://localhost"), queueName = "", sasKeyName = "", sasKey = "")
      } should have message "requirement failed: Queue name must be specified"
    }
  }

}
