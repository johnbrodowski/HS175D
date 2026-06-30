package zendesk.support;

import androidx.annotation.Nullable;
import d5.d;
import d5.f;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes2.dex */
class ZendeskRequestService {
    private static final String LOG_TAG = "ZendeskRequestService";
    private static final String ROLE_AGENT = "agent";
    private static final String ROLE_USER = "end_user";
    private static final String TICKET_FIELDS_INCLUDE = "ticket_fields";
    private final DateFormat iso8601;
    private final d.b requestExtractor;
    private final RequestService requestService;
    private final d.b requestsExtractor;

    ZendeskRequestService(RequestService requestService) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);
        this.iso8601 = simpleDateFormat;
        this.requestsExtractor = new d.b() { // from class: zendesk.support.ZendeskRequestService.3
            @Override // d5.d.b
            public List<Request> extract(RequestsResponse requestsResponse) {
                Map agentMap = ZendeskRequestService.getAgentMap(requestsResponse.getLastCommentingAgents());
                ArrayList arrayList = new ArrayList();
                Iterator<Request> it = requestsResponse.getRequests().iterator();
                while (it.hasNext()) {
                    arrayList.add(ZendeskRequestService.updateLastCommentingAgents(it.next(), agentMap));
                }
                return arrayList;
            }
        };
        this.requestExtractor = new d.b() { // from class: zendesk.support.ZendeskRequestService.4
            @Override // d5.d.b
            public Request extract(RequestResponse requestResponse) {
                return ZendeskRequestService.updateLastCommentingAgents(requestResponse.getRequest(), ZendeskRequestService.getAgentMap(requestResponse.getLastCommentingAgents()));
            }
        };
        this.requestService = requestService;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Map<Long, User> getAgentMap(List<User> list) {
        HashMap map = new HashMap(list.size());
        for (User user : list) {
            map.put(user.getId(), new User(user.getId(), user.getName(), user.getPhoto(), true, -1L, null, null));
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Request updateLastCommentingAgents(Request request, Map<Long, User> map) {
        ArrayList arrayList = new ArrayList(request.getLastCommentingAgentsIds().size());
        Iterator<Long> it = request.getLastCommentingAgentsIds().iterator();
        while (it.hasNext()) {
            arrayList.add(map.get(it.next()));
        }
        request.setLastCommentingAgents(arrayList);
        return request;
    }

    void addComment(String str, EndUserComment endUserComment, f fVar) {
        UpdateRequestWrapper updateRequestWrapper = new UpdateRequestWrapper();
        Request request = new Request();
        request.setComment(endUserComment);
        updateRequestWrapper.setRequest(request);
        this.requestService.addComment(str, updateRequestWrapper).enqueue(new d(fVar, new d.b() { // from class: zendesk.support.ZendeskRequestService.2
            @Override // d5.d.b
            public Request extract(RequestResponse requestResponse) {
                return requestResponse.getRequest();
            }
        }));
    }

    public void createRequest(@Nullable String str, CreateRequest createRequest, f fVar) {
        this.requestService.createRequest(str, new CreateRequestWrapper(createRequest)).enqueue(new d(fVar, new d.b() { // from class: zendesk.support.ZendeskRequestService.1
            @Override // d5.d.b
            public Request extract(RequestResponse requestResponse) {
                return requestResponse.getRequest();
            }
        }));
    }

    void getAllRequests(String str, String str2, f fVar) {
        this.requestService.getAllRequests(str, str2).enqueue(new d(fVar, this.requestsExtractor));
    }

    void getComments(String str, f fVar) {
        this.requestService.getComments(str).enqueue(new d(fVar));
    }

    void getCommentsSince(String str, Date date, boolean z7, f fVar) {
        this.requestService.getCommentsSince(str, this.iso8601.format(date), z7 ? ROLE_AGENT : null).enqueue(new d(fVar));
    }

    void getRequest(String str, String str2, f fVar) {
        this.requestService.getRequest(str, str2).enqueue(new d(fVar, this.requestExtractor));
    }

    void getTicketFormsById(String str, f fVar) {
        this.requestService.getTicketFormsById(str, TICKET_FIELDS_INCLUDE).enqueue(new d(fVar));
    }

    void getAllRequests(String str, String str2, String str3, f fVar) {
        this.requestService.getManyRequests(str, str2, str3).enqueue(new d(fVar, this.requestsExtractor));
    }
}
