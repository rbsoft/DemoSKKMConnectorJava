package rbsoftskkm;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.data.KkmTransport;

/**
 * Ответ коннектора в виде отформатированного JSON.
 */
public final class ResponseText {

    private ResponseText() {
    }

    public static String Format(SkkmConnector kkm) {
        ObjectNode envelope = KkmTransport.JsonOptions.createObjectNode();

        JsonNode last = kkm.LastResult;
        if (last != null && !last.isNull() && !last.isMissingNode()) {
            envelope.set("Result", last);
        }

        envelope.put("Code", kkm.ErrorCode);
        envelope.put("Description", kkm.ErrorDescription);
        envelope.put("Success", kkm.Ok);

        try {
            return KkmTransport.JsonOptions.writerWithDefaultPrettyPrinter().writeValueAsString(envelope);
        } catch (Exception e) {
            return String.valueOf(envelope);
        }
    }
}
