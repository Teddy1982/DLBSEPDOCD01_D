package simulations

import io.gatling.core.Predef._
import io.gatling.http.Predef._
import scala.concurrent.duration._

class BasicSimulation extends Simulation {

    val baseUrl = sys.env.getOrElse("GATLING_BASE_URL", "http://localhost:8080")

    val httpProtocol = http
        .baseUrl(baseUrl)
        .acceptHeader("text/html,application/json")
        .userAgentHeader("Gatling Performance Test")

    val scn = scenario("Basic Smoke Test")
        exec(
            http("GET /")
                .get("/")
                .check(status.is(200))
        )
        .pause(1)
    
    setUp(
        scn.inject(rampUsers(5).during(10))
    ).protocols(httpProtocol)
}
