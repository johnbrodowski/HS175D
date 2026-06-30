package n4;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class c extends g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f9237d = b.None;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f9238e = a.None;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte[] f9239f = new byte[0];

    public enum a {
        None,
        Serial_Number,
        CAA_Registration_ID,
        UTM_Assigned_ID,
        Specific_Session_ID
    }

    public enum b {
        None,
        Aeroplane,
        Helicopter_or_Multirotor,
        Gyroplane,
        Hybrid_Lift,
        Ornithopter,
        Glider,
        Kite,
        Free_balloon,
        Captive_balloon,
        Airship,
        Free_fall_parachute,
        Rocket,
        Tethered_powered_aircraft,
        Ground_obstacle,
        Other
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        return this.f9237d == cVar.f9237d && this.f9238e == cVar.f9238e && Arrays.equals(this.f9239f, cVar.f9239f);
    }

    public a g() {
        return this.f9238e;
    }

    public byte[] h() {
        return this.f9239f;
    }

    public void i(int i7) {
        if (i7 == 1) {
            this.f9238e = a.Serial_Number;
            return;
        }
        if (i7 == 2) {
            this.f9238e = a.CAA_Registration_ID;
            return;
        }
        if (i7 == 3) {
            this.f9238e = a.UTM_Assigned_ID;
        } else if (i7 != 4) {
            this.f9238e = a.None;
        } else {
            this.f9238e = a.Specific_Session_ID;
        }
    }

    public void j(int i7) {
        switch (i7) {
            case 1:
                this.f9237d = b.Aeroplane;
                break;
            case 2:
                this.f9237d = b.Helicopter_or_Multirotor;
                break;
            case 3:
                this.f9237d = b.Gyroplane;
                break;
            case 4:
                this.f9237d = b.Hybrid_Lift;
                break;
            case 5:
                this.f9237d = b.Ornithopter;
                break;
            case 6:
                this.f9237d = b.Glider;
                break;
            case 7:
                this.f9237d = b.Kite;
                break;
            case 8:
                this.f9237d = b.Free_balloon;
                break;
            case 9:
                this.f9237d = b.Captive_balloon;
                break;
            case 10:
                this.f9237d = b.Airship;
                break;
            case 11:
                this.f9237d = b.Free_fall_parachute;
                break;
            case 12:
                this.f9237d = b.Rocket;
                break;
            case 13:
                this.f9237d = b.Tethered_powered_aircraft;
                break;
            case 14:
                this.f9237d = b.Ground_obstacle;
                break;
            case 15:
                this.f9237d = b.Other;
                break;
            default:
                this.f9237d = b.None;
                break;
        }
    }

    public void k(byte[] bArr) {
        if (bArr.length <= 20) {
            this.f9239f = bArr;
        }
    }
}
