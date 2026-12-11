import static net.grinder.script.Grinder.grinder
import static org.hamcrest.Matchers.*
import static org.junit.Assert.*

import net.grinder.script.GTest
import net.grinder.scriptengine.groovy.junit.GrinderRunner
import net.grinder.scriptengine.groovy.junit.annotation.BeforeProcess
import net.grinder.scriptengine.groovy.junit.annotation.BeforeThread
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

import org.ngrinder.http.HTTPRequest
import org.ngrinder.http.HTTPRequestControl
import org.ngrinder.http.HTTPResponse
import org.ngrinder.http.cookie.CookieManager

import java.util.UUID

@RunWith(GrinderRunner)
class CreateUserLoadTest {

    public static GTest test
    public static HTTPRequest request
    public static Map<String, String> headers = [:]

    // Docker 내 nGrinder Agent에서 로컬 호스트의 user-service(8081)를 호출
    public static final String TARGET_URL = "http://host.docker.internal:8081/graphql"

    @BeforeProcess
    static void beforeProcess() {
        HTTPRequestControl.setConnectionTimeout(5000)
        test = new GTest(1, "GraphQL createUser Load Test")
        request = new HTTPRequest()
        headers.put("Content-Type", "application/json")
    }

    @BeforeThread
    void beforeThread() {
        test.record(this, "test")
        grinder.statistics.delayReports = true
        CookieManager.addCookies(null)
    }

    @Before
    void before() {
        request.setHeaders(headers)
    }

    @Test
    void test() {
        String uniqueId = UUID.randomUUID().toString().substring(0, 8)
        String query = """
            {
              "query": "mutation { createUser(input: { name: \\"user-${uniqueId}\\", email: \\"user-${uniqueId}@example.com\\" }) { id name email } }"
            }
        """.stripIndent()

        HTTPResponse response = request.POST(TARGET_URL, query.getBytes("UTF-8"))

        assertThat(response.statusCode, is(200))
        assertThat(response.getBodyText(), containsString("createUser"))
    }
}
