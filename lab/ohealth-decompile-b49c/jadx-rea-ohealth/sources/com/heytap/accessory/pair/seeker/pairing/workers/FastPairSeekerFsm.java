package com.heytap.accessory.pair.seeker.pairing.workers;

import com.heytap.accessory.pair.logging.PairLog;
import com.oplus.pantaconnect.sdk.connectionservice.lan.LanConstants;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public class FastPairSeekerFsm {
    public static final FastPairSeekerFsm ACCOUNT_KEY;
    public static final FastPairSeekerFsm AUTHENTICATION;
    public static final FastPairSeekerFsm EARLY_GATT;
    public static final FastPairSeekerFsm EARLY_INITIALIZATION;
    public static final FastPairSeekerFsm EARLY_WAIT;
    public static final FastPairSeekerFsm ERROR;
    public static final FastPairSeekerFsm GATT_CONNECTING;
    public static final FastPairSeekerFsm INITIALIZATION;
    public static final FastPairSeekerFsm KEY_BASED_PAIRING;
    public static final FastPairSeekerFsm KSC;
    public static final FastPairSeekerFsm PAIRING;
    private static final String TAG = "FastPairSeekerFsm";
    public static final FastPairSeekerFsm IDLE = new FastPairSeekerFsm(LanConstants.STATE_IDLE, 0);
    public static final FastPairSeekerFsm SUCCESS = new FastPairSeekerFsm("SUCCESS", 11);
    private static final /* synthetic */ FastPairSeekerFsm[] $VALUES = $values();

    /* renamed from: com.heytap.accessory.pair.seeker.pairing.workers.FastPairSeekerFsm$1, reason: invalid class name */
    public enum AnonymousClass1 extends FastPairSeekerFsm {
        @Override // com.heytap.accessory.pair.seeker.pairing.workers.FastPairSeekerFsm
        public void onEntry(AbsWorker absWorker) {
            super.onEntry(absWorker);
        }

        @Override // com.heytap.accessory.pair.seeker.pairing.workers.FastPairSeekerFsm
        public void onExit(AbsWorker absWorker) {
            super.onExit(absWorker);
        }

        private AnonymousClass1(String str, int i) {
            super(str, i);
        }
    }

    /* renamed from: com.heytap.accessory.pair.seeker.pairing.workers.FastPairSeekerFsm$10, reason: invalid class name */
    public enum AnonymousClass10 extends FastPairSeekerFsm {
        @Override // com.heytap.accessory.pair.seeker.pairing.workers.FastPairSeekerFsm
        public void onEntry(AbsWorker absWorker) {
            super.onEntry(absWorker);
        }

        @Override // com.heytap.accessory.pair.seeker.pairing.workers.FastPairSeekerFsm
        public void onExit(AbsWorker absWorker) {
            super.onExit(absWorker);
        }

        private AnonymousClass10(String str, int i) {
            super(str, i);
        }
    }

    /* renamed from: com.heytap.accessory.pair.seeker.pairing.workers.FastPairSeekerFsm$11, reason: invalid class name */
    public enum AnonymousClass11 extends FastPairSeekerFsm {
        @Override // com.heytap.accessory.pair.seeker.pairing.workers.FastPairSeekerFsm
        public void onEntry(AbsWorker absWorker) {
            super.onEntry(absWorker);
        }

        private AnonymousClass11(String str, int i) {
            super(str, i);
        }
    }

    /* renamed from: com.heytap.accessory.pair.seeker.pairing.workers.FastPairSeekerFsm$2, reason: invalid class name */
    public enum AnonymousClass2 extends FastPairSeekerFsm {
        @Override // com.heytap.accessory.pair.seeker.pairing.workers.FastPairSeekerFsm
        public void onEntry(AbsWorker absWorker) {
            super.onEntry(absWorker);
        }

        @Override // com.heytap.accessory.pair.seeker.pairing.workers.FastPairSeekerFsm
        public void onExit(AbsWorker absWorker) {
            super.onExit(absWorker);
        }

        private AnonymousClass2(String str, int i) {
            super(str, i);
        }
    }

    /* renamed from: com.heytap.accessory.pair.seeker.pairing.workers.FastPairSeekerFsm$3, reason: invalid class name */
    public enum AnonymousClass3 extends FastPairSeekerFsm {
        @Override // com.heytap.accessory.pair.seeker.pairing.workers.FastPairSeekerFsm
        public void onEntry(AbsWorker absWorker) {
            super.onEntry(absWorker);
        }

        @Override // com.heytap.accessory.pair.seeker.pairing.workers.FastPairSeekerFsm
        public void onExit(AbsWorker absWorker) {
            super.onExit(absWorker);
        }

        private AnonymousClass3(String str, int i) {
            super(str, i);
        }
    }

    /* renamed from: com.heytap.accessory.pair.seeker.pairing.workers.FastPairSeekerFsm$4, reason: invalid class name */
    public enum AnonymousClass4 extends FastPairSeekerFsm {
        @Override // com.heytap.accessory.pair.seeker.pairing.workers.FastPairSeekerFsm
        public void onEntry(AbsWorker absWorker) {
            super.onEntry(absWorker);
        }

        @Override // com.heytap.accessory.pair.seeker.pairing.workers.FastPairSeekerFsm
        public void onExit(AbsWorker absWorker) {
            super.onExit(absWorker);
        }

        private AnonymousClass4(String str, int i) {
            super(str, i);
        }
    }

    /* renamed from: com.heytap.accessory.pair.seeker.pairing.workers.FastPairSeekerFsm$5, reason: invalid class name */
    public enum AnonymousClass5 extends FastPairSeekerFsm {
        @Override // com.heytap.accessory.pair.seeker.pairing.workers.FastPairSeekerFsm
        public void onEntry(AbsWorker absWorker) {
            super.onEntry(absWorker);
        }

        @Override // com.heytap.accessory.pair.seeker.pairing.workers.FastPairSeekerFsm
        public void onExit(AbsWorker absWorker) {
            super.onExit(absWorker);
        }

        private AnonymousClass5(String str, int i) {
            super(str, i);
        }
    }

    /* renamed from: com.heytap.accessory.pair.seeker.pairing.workers.FastPairSeekerFsm$6, reason: invalid class name */
    public enum AnonymousClass6 extends FastPairSeekerFsm {
        @Override // com.heytap.accessory.pair.seeker.pairing.workers.FastPairSeekerFsm
        public void onEntry(AbsWorker absWorker) {
            super.onEntry(absWorker);
        }

        @Override // com.heytap.accessory.pair.seeker.pairing.workers.FastPairSeekerFsm
        public void onExit(AbsWorker absWorker) {
            super.onExit(absWorker);
        }

        private AnonymousClass6(String str, int i) {
            super(str, i);
        }
    }

    /* renamed from: com.heytap.accessory.pair.seeker.pairing.workers.FastPairSeekerFsm$7, reason: invalid class name */
    public enum AnonymousClass7 extends FastPairSeekerFsm {
        @Override // com.heytap.accessory.pair.seeker.pairing.workers.FastPairSeekerFsm
        public void onEntry(AbsWorker absWorker) {
            super.onEntry(absWorker);
        }

        @Override // com.heytap.accessory.pair.seeker.pairing.workers.FastPairSeekerFsm
        public void onExit(AbsWorker absWorker) {
            super.onExit(absWorker);
        }

        private AnonymousClass7(String str, int i) {
            super(str, i);
        }
    }

    /* renamed from: com.heytap.accessory.pair.seeker.pairing.workers.FastPairSeekerFsm$8, reason: invalid class name */
    public enum AnonymousClass8 extends FastPairSeekerFsm {
        @Override // com.heytap.accessory.pair.seeker.pairing.workers.FastPairSeekerFsm
        public void onEntry(AbsWorker absWorker) {
            super.onEntry(absWorker);
        }

        @Override // com.heytap.accessory.pair.seeker.pairing.workers.FastPairSeekerFsm
        public void onExit(AbsWorker absWorker) {
            super.onExit(absWorker);
        }

        private AnonymousClass8(String str, int i) {
            super(str, i);
        }
    }

    /* renamed from: com.heytap.accessory.pair.seeker.pairing.workers.FastPairSeekerFsm$9, reason: invalid class name */
    public enum AnonymousClass9 extends FastPairSeekerFsm {
        @Override // com.heytap.accessory.pair.seeker.pairing.workers.FastPairSeekerFsm
        public void onEntry(AbsWorker absWorker) {
            super.onEntry(absWorker);
        }

        @Override // com.heytap.accessory.pair.seeker.pairing.workers.FastPairSeekerFsm
        public void onExit(AbsWorker absWorker) {
            super.onExit(absWorker);
        }

        private AnonymousClass9(String str, int i) {
            super(str, i);
        }
    }

    private static /* synthetic */ FastPairSeekerFsm[] $values() {
        return new FastPairSeekerFsm[]{IDLE, EARLY_GATT, EARLY_INITIALIZATION, EARLY_WAIT, GATT_CONNECTING, INITIALIZATION, KEY_BASED_PAIRING, AUTHENTICATION, PAIRING, ACCOUNT_KEY, KSC, SUCCESS, ERROR};
    }

    static {
        EARLY_GATT = new AnonymousClass1("EARLY_GATT", 1);
        EARLY_INITIALIZATION = new AnonymousClass2("EARLY_INITIALIZATION", 2);
        EARLY_WAIT = new AnonymousClass3("EARLY_WAIT", 3);
        GATT_CONNECTING = new AnonymousClass4("GATT_CONNECTING", 4);
        INITIALIZATION = new AnonymousClass5("INITIALIZATION", 5);
        KEY_BASED_PAIRING = new AnonymousClass6("KEY_BASED_PAIRING", 6);
        AUTHENTICATION = new AnonymousClass7("AUTHENTICATION", 7);
        PAIRING = new AnonymousClass8("PAIRING", 8);
        ACCOUNT_KEY = new AnonymousClass9("ACCOUNT_KEY", 9);
        KSC = new AnonymousClass10("KSC", 10);
        ERROR = new AnonymousClass11("ERROR", 12);
    }

    public static FastPairSeekerFsm valueOf(String str) {
        return (FastPairSeekerFsm) Enum.valueOf(FastPairSeekerFsm.class, str);
    }

    public static FastPairSeekerFsm[] values() {
        return (FastPairSeekerFsm[]) $VALUES.clone();
    }

    public boolean enter(AbsWorker absWorker) {
        FastPairSeekerFsm fsm = absWorker.getFsm();
        if (fsm == this) {
            PairLog.w(TAG, absWorker + ", enter failed, duplicate FastPairSeekerFsm: " + this);
            return false;
        }
        FastPairSeekerFsm fastPairSeekerFsm = ERROR;
        if (fsm != fastPairSeekerFsm) {
            if (fsm != null) {
                fsm.onExit(absWorker);
            }
            absWorker.setFsm(this);
            onEntry(absWorker);
            return true;
        }
        PairLog.w(TAG, absWorker + ", enter " + this + " failed, preFsm is " + fastPairSeekerFsm);
        return false;
    }

    public void onEntry(AbsWorker absWorker) {
        PairLog.i(TAG, absWorker + ", onEntry: " + this);
    }

    public void onExit(AbsWorker absWorker) {
        PairLog.i(TAG, absWorker + ", onExit: " + this);
    }

    private FastPairSeekerFsm(String str, int i) {
    }
}
