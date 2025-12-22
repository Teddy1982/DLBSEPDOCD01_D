import io.gatling.core.Predef._
import io.gatling.http.Predef._

class BasicSimulation extends Simulation {

    val httpProtocol = http
        .baseUrl("http://nginx")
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
