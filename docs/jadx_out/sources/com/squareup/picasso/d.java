package com.squareup.picasso;

import android.content.ContentResolver;
import android.content.Context;
import android.content.UriMatcher;
import android.net.Uri;
import android.provider.ContactsContract;
import com.squareup.picasso.q;
import com.squareup.picasso.v;
import java.io.InputStream;
import okio.Okio;

/* JADX INFO: loaded from: classes.dex */
class d extends v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final UriMatcher f6945b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f6946a;

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        f6945b = uriMatcher;
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*/#", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/#/photo", 2);
        uriMatcher.addURI("com.android.contacts", "contacts/#", 3);
        uriMatcher.addURI("com.android.contacts", "display_photo/#", 4);
    }

    d(Context context) {
        this.f6946a = context;
    }

    private InputStream j(t tVar) {
        ContentResolver contentResolver = this.f6946a.getContentResolver();
        Uri uriLookupContact = tVar.f7059d;
        int iMatch = f6945b.match(uriLookupContact);
        if (iMatch != 1) {
            if (iMatch != 2) {
                if (iMatch != 3) {
                    if (iMatch != 4) {
                        throw new IllegalStateException("Invalid uri: " + uriLookupContact);
                    }
                }
            }
            return contentResolver.openInputStream(uriLookupContact);
        }
        uriLookupContact = ContactsContract.Contacts.lookupContact(contentResolver, uriLookupContact);
        if (uriLookupContact == null) {
            return null;
        }
        return ContactsContract.Contacts.openContactPhotoInputStream(contentResolver, uriLookupContact, true);
    }

    @Override // com.squareup.picasso.v
    public boolean c(t tVar) {
        Uri uri = tVar.f7059d;
        return "content".equals(uri.getScheme()) && ContactsContract.Contacts.CONTENT_URI.getHost().equals(uri.getHost()) && f6945b.match(tVar.f7059d) != -1;
    }

    @Override // com.squareup.picasso.v
    public v.a f(t tVar, int i7) {
        InputStream inputStreamJ = j(tVar);
        if (inputStreamJ == null) {
            return null;
        }
        return new v.a(Okio.source(inputStreamJ), q.e.DISK);
    }
}
