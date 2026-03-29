/**
 * @author Hernan J
 * @created 03/28/2026 8:20 p. m.
 */
package co.com.screenplay.api.utils.jsonplaceholder;

import net.serenitybdd.core.Serenity;
import net.serenitybdd.rest.SerenityRest;

public class EvidenceLogger {

    public static void attachResponse() {

        String response = SerenityRest.lastResponse().prettyPrint();

        Serenity.recordReportData()
                .withTitle("API Response")
                .andContents(response);
    }
}
