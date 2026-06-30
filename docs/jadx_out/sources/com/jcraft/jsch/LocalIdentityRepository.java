package com.jcraft.jsch;

import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
class LocalIdentityRepository implements IdentityRepository {
    private static final String name = "Local Identity Repository";
    private Vector identities = new Vector();
    private JSch jsch;

    LocalIdentityRepository(JSch jSch) {
        this.jsch = jSch;
    }

    private void removeDupulicates() {
        Vector vector = new Vector();
        int size = this.identities.size();
        if (size == 0) {
            return;
        }
        for (int i7 = 0; i7 < size; i7++) {
            Identity identity = (Identity) this.identities.elementAt(i7);
            byte[] publicKeyBlob = identity.getPublicKeyBlob();
            if (publicKeyBlob != null) {
                int i8 = i7 + 1;
                while (true) {
                    if (i8 >= size) {
                        break;
                    }
                    Identity identity2 = (Identity) this.identities.elementAt(i8);
                    byte[] publicKeyBlob2 = identity2.getPublicKeyBlob();
                    if (publicKeyBlob2 != null && Util.array_equals(publicKeyBlob, publicKeyBlob2) && identity.isEncrypted() == identity2.isEncrypted()) {
                        vector.addElement(publicKeyBlob);
                        break;
                    }
                    i8++;
                }
            }
        }
        for (int i9 = 0; i9 < vector.size(); i9++) {
            remove((byte[]) vector.elementAt(i9));
        }
    }

    public synchronized void add(Identity identity) {
        if (!this.identities.contains(identity)) {
            byte[] publicKeyBlob = identity.getPublicKeyBlob();
            if (publicKeyBlob == null) {
                this.identities.addElement(identity);
                return;
            }
            for (int i7 = 0; i7 < this.identities.size(); i7++) {
                byte[] publicKeyBlob2 = ((Identity) this.identities.elementAt(i7)).getPublicKeyBlob();
                if (publicKeyBlob2 != null && Util.array_equals(publicKeyBlob, publicKeyBlob2)) {
                    if (identity.isEncrypted() || !((Identity) this.identities.elementAt(i7)).isEncrypted()) {
                        return;
                    } else {
                        remove(publicKeyBlob2);
                    }
                }
            }
            this.identities.addElement(identity);
        }
    }

    @Override // com.jcraft.jsch.IdentityRepository
    public synchronized Vector getIdentities() {
        Vector vector;
        removeDupulicates();
        vector = new Vector();
        for (int i7 = 0; i7 < this.identities.size(); i7++) {
            vector.addElement(this.identities.elementAt(i7));
        }
        return vector;
    }

    @Override // com.jcraft.jsch.IdentityRepository
    public String getName() {
        return name;
    }

    @Override // com.jcraft.jsch.IdentityRepository
    public int getStatus() {
        return 2;
    }

    synchronized void remove(Identity identity) {
        try {
            if (this.identities.contains(identity)) {
                this.identities.removeElement(identity);
                identity.clear();
            } else {
                remove(identity.getPublicKeyBlob());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.jcraft.jsch.IdentityRepository
    public synchronized void removeAll() {
        for (int i7 = 0; i7 < this.identities.size(); i7++) {
            try {
                ((Identity) this.identities.elementAt(i7)).clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        this.identities.removeAllElements();
    }

    @Override // com.jcraft.jsch.IdentityRepository
    public synchronized boolean remove(byte[] bArr) {
        if (bArr == null) {
            return false;
        }
        for (int i7 = 0; i7 < this.identities.size(); i7++) {
            Identity identity = (Identity) this.identities.elementAt(i7);
            byte[] publicKeyBlob = identity.getPublicKeyBlob();
            if (publicKeyBlob != null && Util.array_equals(bArr, publicKeyBlob)) {
                this.identities.removeElement(identity);
                identity.clear();
                return true;
            }
        }
        return false;
    }

    @Override // com.jcraft.jsch.IdentityRepository
    public synchronized boolean add(byte[] bArr) {
        try {
            add(IdentityFile.newInstance("from remote:", bArr, null, this.jsch));
        } catch (JSchException unused) {
            return false;
        }
        return true;
    }
}
