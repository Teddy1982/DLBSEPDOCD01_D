package simulations

import io.gatling.core.Predef._
import io.gatling.http.Predef._
import scala.concurrent.duration._

class BasicSimulation extends Simulation {

    val baseUrl = sys.env.getOrElse("GATLING_BASE_URL", "http://localhost:8080")

    val httpProtocol = http
        .baseUrl(baseUrl)
        .acceptHeader("application/json")

    val scn = scenario("Basic Load")
        .repeat(199) {
            exec(
                http("GET /")
                    .get("/")
                    .check(status.is(200))
            )
        }
    
    setUp(
        scn.inject(rampUsers(1000).during(60))
    ).protocols(httpProtocol)
}
