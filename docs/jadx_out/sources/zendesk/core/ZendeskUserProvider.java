package zendesk.core;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import d5.d;
import d5.f;
import e5.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class ZendeskUserProvider implements UserProvider {
    private final UserService userService;
    private static final d.b USER_EXTRACTOR = new d.b() { // from class: zendesk.core.ZendeskUserProvider.6
        @Override // d5.d.b
        public User extract(UserResponse userResponse) {
            return userResponse.getUser();
        }
    };
    private static final d.b FIELDS_EXTRACTOR = new d.b() { // from class: zendesk.core.ZendeskUserProvider.7
        @Override // d5.d.b
        public List<UserField> extract(UserFieldResponse userFieldResponse) {
            return userFieldResponse.getUserFields();
        }
    };
    private static final d.b FIELDS_MAP_EXTRACTOR = new d.b() { // from class: zendesk.core.ZendeskUserProvider.8
        @Override // d5.d.b
        public Map<String, String> extract(UserResponse userResponse) {
            return (userResponse == null || userResponse.getUser() == null) ? a.d(new HashMap()) : userResponse.getUser().getUserFields();
        }
    };
    private static final d.b TAGS_EXTRACTOR = new d.b() { // from class: zendesk.core.ZendeskUserProvider.9
        @Override // d5.d.b
        public List<String> extract(UserResponse userResponse) {
            return (userResponse == null || userResponse.getUser() == null) ? a.c(new ArrayList()) : userResponse.getUser().getTags();
        }
    };

    ZendeskUserProvider(UserService userService) {
        this.userService = userService;
    }

    @Override // zendesk.core.UserProvider
    public void addTags(@NonNull List<String> list, @Nullable final f fVar) {
        this.userService.addTags(new UserTagRequest(a.e(list))).enqueue(new d(new PassThroughErrorZendeskCallback<List<String>>(fVar) { // from class: zendesk.core.ZendeskUserProvider.1
            @Override // zendesk.core.PassThroughErrorZendeskCallback, d5.f
            public void onSuccess(List<String> list2) {
                f fVar2 = fVar;
                if (fVar2 != null) {
                    fVar2.onSuccess(list2);
                }
            }
        }, TAGS_EXTRACTOR));
    }

    @Override // zendesk.core.UserProvider
    public void deleteTags(@NonNull List<String> list, @Nullable final f fVar) {
        this.userService.deleteTags(e5.f.f(a.e(list))).enqueue(new d(new PassThroughErrorZendeskCallback<List<String>>(fVar) { // from class: zendesk.core.ZendeskUserProvider.2
            @Override // zendesk.core.PassThroughErrorZendeskCallback, d5.f
            public void onSuccess(List<String> list2) {
                f fVar2 = fVar;
                if (fVar2 != null) {
                    fVar2.onSuccess(list2);
                }
            }
        }, TAGS_EXTRACTOR));
    }

    @Override // zendesk.core.UserProvider
    public void getUser(@Nullable final f fVar) {
        this.userService.getUser().enqueue(new d(new PassThroughErrorZendeskCallback<User>(fVar) { // from class: zendesk.core.ZendeskUserProvider.5
            @Override // zendesk.core.PassThroughErrorZendeskCallback, d5.f
            public void onSuccess(User user) {
                f fVar2 = fVar;
                if (fVar2 != null) {
                    fVar2.onSuccess(user);
                }
            }
        }, USER_EXTRACTOR));
    }

    @Override // zendesk.core.UserProvider
    public void getUserFields(@Nullable final f fVar) {
        this.userService.getUserFields().enqueue(new d(new PassThroughErrorZendeskCallback<List<UserField>>(fVar) { // from class: zendesk.core.ZendeskUserProvider.3
            @Override // zendesk.core.PassThroughErrorZendeskCallback, d5.f
            public void onSuccess(List<UserField> list) {
                f fVar2 = fVar;
                if (fVar2 != null) {
                    fVar2.onSuccess(list);
                }
            }
        }, FIELDS_EXTRACTOR));
    }

    @Override // zendesk.core.UserProvider
    public void setUserFields(@NonNull Map<String, String> map, @Nullable final f fVar) {
        this.userService.setUserFields(new UserFieldRequest(map)).enqueue(new d(new PassThroughErrorZendeskCallback<Map<String, String>>(fVar) { // from class: zendesk.core.ZendeskUserProvider.4
            @Override // zendesk.core.PassThroughErrorZendeskCallback, d5.f
            public void onSuccess(Map<String, String> map2) {
                f fVar2 = fVar;
                if (fVar2 != null) {
                    fVar2.onSuccess(map2);
                }
            }
        }, FIELDS_MAP_EXTRACTOR));
    }
}
