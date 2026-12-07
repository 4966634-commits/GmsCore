package com.heytap.health.telecom;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.ContactsContract;
import android.telecom.PhoneAccountHandle;
import android.telecom.TelecomManager;
import android.telephony.PhoneStateListener;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.autofill.HintConstants;
import com.heytap.accessory.pair.provider.ProtocolEventManager;
import com.heytap.health.telecom.PhoneTelecomUtils;
import com.heytap.health.telecom.proto.TelecomProto;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.kpl;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mxl;
import com.oplus.aiunit.vision.nie;
import com.oplus.aiunit.vision.oea;
import com.oplus.aiunit.vision.orf;
import com.oplus.aiunit.vision.rmm;
import com.oplus.aiunit.vision.tee;
import com.oplus.aiunit.vision.tmm;
import com.oplus.aiunit.vision.tq5;
import com.oplus.aiunit.vision.xim;
import com.oplus.aiunit.vision.ys3;
import com.oplus.aiunit.vision.zpl;
import java.util.List;

@SuppressLint({"NewApi", "MissingPermission"})
/* loaded from: classes11.dex */
public class PhoneTelecomUtils {
    public static final SparseArray<PhoneStateListener> a = new SparseArray<>(2);
    public static final ColorOsCallAbortReceiver b = new ColorOsCallAbortReceiver();
    public static final IntentFilter c = new IntentFilter("coloros.intent.action.telecom.CALL_ABNORMAL_ABORT");
    public static final PhoneSimStateReceiver d = new PhoneSimStateReceiver();
    public static final IntentFilter e = new IntentFilter("android.intent.action.SIM_STATE_CHANGED");

    public static class ColorOsCallAbortReceiver extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            f2b.o("TelHealth.PhoneTelecomUtils", "ColorOsCallAbortReceiver.onReceive");
            if (intent != null) {
                f2b.o("TelHealth.PhoneTelecomUtils", "ColorOsCallAbortReceiver.onReceive opDisCauseCode:" + intent.getIntExtra("oppo_disconnectCause", -1));
                nie.d(context).h(11, "", 0, 1, false);
            }
        }
    }

    public static class PhoneSimStateReceiver extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            f2b.o("TelHealth.PhoneTelecomUtils", "PhoneSimStateReceiver.onReceive");
            if (intent == null || !"android.intent.action.SIM_STATE_CHANGED".equals(intent.getAction())) {
                return;
            }
            PhoneTelecomUtils.j(context, intent);
        }
    }

    public static final class a extends PhoneStateListener {
        public static boolean c = false;
        public static int d = -1;
        public static String e = "";
        public final Context a;
        public final int b;

        public a(Context context, int i) {
            this.a = context.getApplicationContext();
            this.b = i;
        }

        /* JADX WARN: Removed duplicated region for block: B:41:0x00de  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x012c  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x0130  */
        @Override // android.telephony.PhoneStateListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onCallStateChanged(int i, String str) throws Throwable {
            boolean z;
            String strA;
            boolean z2;
            Cursor cursorQuery;
            Throwable th;
            StringBuilder sb = new StringBuilder();
            sb.append("onCallStateChanged() called with: state = [");
            sb.append(i);
            sb.append("], phoneNumber = [");
            int i2 = 2;
            sb.append(kpl.a(str, 2, 2));
            sb.append("], slotSubId = [");
            sb.append(this.b);
            sb.append("]");
            f2b.o("TelHealth.PhoneTelecomUtils", sb.toString());
            rmm rmmVarA = tmm.a(lo4.managerApi.getCurrentConnectId());
            boolean zT2 = rmmVarA.T2(this.a, i);
            f2b.o("TelHealth.PhoneTelecomUtils", "onCallStateChanged() supportHFPExtend = " + mxl.b());
            if (!zT2) {
                f2b.o("TelHealth.PhoneTelecomUtils", "onCallStateChanged() not allowed");
                return;
            }
            if (c && i == 1 && d == this.b && TextUtils.equals(e, str)) {
                f2b.o("TelHealth.PhoneTelecomUtils", "onCallStateChanged() ignore");
                return;
            }
            c = i == 1;
            if (TextUtils.isEmpty(str) || !rmmVarA.u5()) {
                f2b.o("TelHealth.PhoneTelecomUtils", "onCallStateChanged() get displayName unSupport");
                z = false;
                strA = "";
            } else {
                try {
                    cursorQuery = this.a.getContentResolver().query(Uri.withAppendedPath(ContactsContract.PhoneLookup.CONTENT_FILTER_URI, Uri.encode(str)), new String[]{"display_name"}, null, null, null);
                } catch (Exception e2) {
                    e = e2;
                    z2 = false;
                }
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            try {
                                strA = zpl.a(cursorQuery.getString(0), 127);
                                z2 = true;
                            } catch (Throwable th2) {
                                th = th2;
                                z2 = true;
                                try {
                                    try {
                                        cursorQuery.close();
                                        throw th;
                                    } catch (Throwable th3) {
                                        th.addSuppressed(th3);
                                        throw th;
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                    strA = "";
                                    f2b.g("TelHealth.PhoneTelecomUtils", "onCallStateChanged() " + e.getMessage());
                                    f2b.o("TelHealth.PhoneTelecomUtils", "onCallStateChanged() get displayName " + kpl.a(strA, 1, 0));
                                    z = z2;
                                    d = -1;
                                    e = "";
                                    if (i == 0) {
                                    }
                                    nie.d(this.a).i(i2, str, this.b, 0, z, false, strA);
                                }
                            }
                        } else {
                            z2 = false;
                            strA = "";
                        }
                        if (cursorQuery != null) {
                            try {
                                cursorQuery.close();
                            } catch (Exception e4) {
                                e = e4;
                                f2b.g("TelHealth.PhoneTelecomUtils", "onCallStateChanged() " + e.getMessage());
                                f2b.o("TelHealth.PhoneTelecomUtils", "onCallStateChanged() get displayName " + kpl.a(strA, 1, 0));
                                z = z2;
                                d = -1;
                                e = "";
                                if (i == 0) {
                                }
                                nie.d(this.a).i(i2, str, this.b, 0, z, false, strA);
                            }
                        }
                        f2b.o("TelHealth.PhoneTelecomUtils", "onCallStateChanged() get displayName " + kpl.a(strA, 1, 0));
                        z = z2;
                    } catch (Throwable th4) {
                        th = th4;
                        z2 = false;
                    }
                }
            }
            d = -1;
            e = "";
            if (i == 0) {
                i2 = 3;
            } else if (i == 1) {
                d = this.b;
                e = str;
                i2 = 1;
            } else if (i != 2) {
            }
            nie.d(this.a).i(i2, str, this.b, 0, z, false, strA);
        }
    }

    public static /* synthetic */ void a(TelephonyManager telephonyManager, int i, Context context) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            telephonyManager.createForSubscriptionId(i).listen(g(context, i), 32);
        } catch (Throwable th) {
            try {
                f2b.g("TelHealth.PhoneTelecomUtils", "listenPhoneStateBySub: error: " + th.getMessage());
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }
    }

    public static /* synthetic */ void b(TelephonyManager telephonyManager) {
        int size = a.size();
        for (int i = 0; i < size; i++) {
            SparseArray<PhoneStateListener> sparseArray = a;
            int iKeyAt = sparseArray.keyAt(i);
            PhoneStateListener phoneStateListenerValueAt = sparseArray.valueAt(i);
            if (phoneStateListenerValueAt != null) {
                long jClearCallingIdentity = Binder.clearCallingIdentity();
                try {
                    telephonyManager.createForSubscriptionId(iKeyAt).listen(phoneStateListenerValueAt, 0);
                } finally {
                    try {
                    } finally {
                    }
                }
            }
        }
        a.clear();
    }

    public static void c(Context context, String str, PhoneAccountHandle phoneAccountHandle) {
        TelecomManager telecomManager = (TelecomManager) context.getSystemService("telecom");
        if (telecomManager == null) {
            f2b.g("TelHealth.PhoneTelecomUtils", "callPhone: tm==null!!!");
            return;
        }
        f2b.o("TelHealth.PhoneTelecomUtils", "callPhone: tm is not null");
        Bundle bundle = new Bundle();
        bundle.putParcelable("android.telecom.extra.PHONE_ACCOUNT_HANDLE", phoneAccountHandle);
        bundle.putBoolean("coloros.telecom.extra.HIDE_UI", true);
        telecomManager.placeCall(Uri.parse("tel:" + str), bundle);
    }

    public static void d(Context context, String str, int i) {
        f2b.o("TelHealth.PhoneTelecomUtils", "callPhone() called with: phoneNumber = [" + kpl.a(str, 2, 2) + "], subId = [" + i + "]");
        if (mxl.b()) {
            c(context, str, f(context, i));
        } else {
            f2b.o("TelHealth.PhoneTelecomUtils", "callPhoneBySubId not supportHFPExtend");
        }
    }

    public static void e(Context context, boolean z) {
        int[] subscriptionIds;
        f2b.o("TelHealth.PhoneTelecomUtils", "getAndSendPhoneSimState forceSend: " + z);
        if (!tmm.a(lo4.managerApi.getCurrentConnectId()).k1()) {
            f2b.g("TelHealth.PhoneTelecomUtils", "getAndSendPhoneSimState not support");
            return;
        }
        TelecomProto.PhoneSimStateChangeList.Builder builderNewBuilder = TelecomProto.PhoneSimStateChangeList.newBuilder();
        if (mxl.b()) {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(HintConstants.AUTOFILL_HINT_PHONE);
            SubscriptionManager subscriptionManager = (SubscriptionManager) context.getSystemService("telephony_subscription_service");
            if (telephonyManager != null) {
                int phoneCount = telephonyManager.getPhoneCount();
                int defaultVoiceSubscriptionId = SubscriptionManager.getDefaultVoiceSubscriptionId();
                for (int i = 0; i < phoneCount; i++) {
                    if (subscriptionManager != null && (subscriptionIds = subscriptionManager.getSubscriptionIds(i)) != null && subscriptionIds.length != 0) {
                        int i2 = subscriptionIds[0];
                        if (i2 == -1) {
                            f2b.o("TelHealth.PhoneTelecomUtils", "getAndSendPhoneSimState: slotSubId is invalid");
                        } else {
                            long jClearCallingIdentity = Binder.clearCallingIdentity();
                            try {
                                TelephonyManager telephonyManagerCreateForSubscriptionId = telephonyManager.createForSubscriptionId(i2);
                                TelecomProto.PhoneSimStateChange.Builder slotSubId = TelecomProto.PhoneSimStateChange.newBuilder().setSlotId(i).setSlotSubId(i2);
                                slotSubId.setSlotSimState(telephonyManagerCreateForSubscriptionId.getSimState());
                                slotSubId.setIsDefaultCallCard(i2 == defaultVoiceSubscriptionId);
                                StringBuilder sb = new StringBuilder();
                                sb.append("getAndSendPhoneSimState: slotId=");
                                sb.append(slotSubId.getSlotId());
                                sb.append(" ,slotSubId=");
                                sb.append(i2);
                                sb.append(" ,defaultCallCard=");
                                sb.append(i2 == defaultVoiceSubscriptionId);
                                f2b.o("TelHealth.PhoneTelecomUtils", sb.toString());
                                builderNewBuilder.addList(slotSubId);
                            } finally {
                                try {
                                } finally {
                                }
                            }
                        }
                    }
                }
            }
            z = true;
        }
        if (z) {
            if (lo4.managerApi.m() == tq5.c.b.d) {
                builderNewBuilder.setPrimary(true);
                f2b.o("TelHealth.PhoneTelecomUtils", "getAndSendPhoneSimState: setPrimary=true");
            }
            TelecomProto.PhoneSimStateChangeList phoneSimStateChangeListBuild = builderNewBuilder.build();
            f2b.o("TelHealth.PhoneTelecomUtils", "getAndSendPhoneSimState:" + phoneSimStateChangeListBuild);
            nie.d(context).j(phoneSimStateChangeListBuild);
        }
    }

    public static PhoneAccountHandle f(Context context, int i) {
        TelecomManager telecomManager = (TelecomManager) context.getSystemService("telecom");
        SubscriptionManager subscriptionManager = (SubscriptionManager) context.getSystemService("telephony_subscription_service");
        if (telecomManager == null || subscriptionManager == null) {
            f2b.o("TelHealth.PhoneTelecomUtils", "getPhoneAccountHandleBySubId sm is null");
            return null;
        }
        List<PhoneAccountHandle> callCapablePhoneAccounts = telecomManager.getCallCapablePhoneAccounts();
        if (callCapablePhoneAccounts != null) {
            for (PhoneAccountHandle phoneAccountHandle : callCapablePhoneAccounts) {
                if (Build.VERSION.SDK_INT > 29) {
                    try {
                        if (i == tee.a(phoneAccountHandle)) {
                            f2b.o("TelHealth.PhoneTelecomUtils", "getPhoneAccountHandleBySoltId >Q for subId" + i + " " + phoneAccountHandle);
                            return phoneAccountHandle;
                        }
                    } catch (Throwable th) {
                        f2b.o("TelHealth.PhoneTelecomUtils", "getPhoneAccountHandleBySoltId  >Q t:" + th.getMessage());
                    }
                }
                SubscriptionInfo activeSubscriptionInfo = subscriptionManager.getActiveSubscriptionInfo(i);
                if (activeSubscriptionInfo != null && TextUtils.equals(activeSubscriptionInfo.getIccId(), phoneAccountHandle.getId())) {
                    f2b.o("TelHealth.PhoneTelecomUtils", "getPhoneAccountHandleBySoltId for subId" + i + " " + phoneAccountHandle);
                    return phoneAccountHandle;
                }
            }
        }
        f2b.o("TelHealth.PhoneTelecomUtils", "getPhoneAccountHandleBySubId handle is null");
        return null;
    }

    public static PhoneStateListener g(Context context, int i) {
        SparseArray<PhoneStateListener> sparseArray = a;
        PhoneStateListener phoneStateListener = sparseArray.get(i);
        if (phoneStateListener != null) {
            return phoneStateListener;
        }
        a aVar = new a(context, i);
        sparseArray.put(i, aVar);
        return aVar;
    }

    public static void h(Context context) {
        f2b.o("TelHealth.PhoneTelecomUtils", "listenPhoneState: ");
        if (!tmm.a(lo4.managerApi.getCurrentConnectId()).k1()) {
            f2b.g("TelHealth.PhoneTelecomUtils", "listenPhoneState not support");
            return;
        }
        if (mxl.c() || mxl.b()) {
            f2b.o("TelHealth.PhoneTelecomUtils", "listenPhoneState above Q");
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(HintConstants.AUTOFILL_HINT_PHONE);
            SubscriptionManager subscriptionManager = (SubscriptionManager) context.getSystemService("telephony_subscription_service");
            if (telephonyManager == null || subscriptionManager == null) {
                f2b.g("TelHealth.PhoneTelecomUtils", "telephonyManager or subscriptionManager is null");
                return;
            }
            int phoneCount = telephonyManager.getPhoneCount();
            for (int i = 0; i < phoneCount; i++) {
                int[] subscriptionIds = subscriptionManager.getSubscriptionIds(i);
                if (subscriptionIds == null || subscriptionIds.length == 0) {
                    f2b.g("TelHealth.PhoneTelecomUtils", "subscriptionIds is null at slotIndex = " + i);
                } else {
                    int i2 = subscriptionIds[0];
                    if (i2 == -1) {
                        f2b.o("TelHealth.PhoneTelecomUtils", "listenPhoneState: slotSubId is invalid");
                    } else {
                        i(context, i2);
                    }
                }
            }
        }
    }

    public static void i(final Context context, final int i) {
        final TelephonyManager telephonyManager;
        f2b.o("TelHealth.PhoneTelecomUtils", "listenPhoneStateBySub() called with: context = [" + context + "], slotSubId = [" + i + "]");
        if (!tmm.a(lo4.managerApi.getCurrentConnectId()).k1()) {
            f2b.g("TelHealth.PhoneTelecomUtils", "listenPhoneStateBySub not support");
        } else if ((mxl.c() || mxl.b()) && (telephonyManager = (TelephonyManager) context.getSystemService(HintConstants.AUTOFILL_HINT_PHONE)) != null) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.oplus.aiunit.vision.oie
                @Override // java.lang.Runnable
                public final void run() {
                    PhoneTelecomUtils.a(telephonyManager, i, context);
                }
            });
        }
    }

    public static void j(Context context, Intent intent) {
        int iE = oea.e(intent, "subscription", -1);
        String strH = oea.h(intent, "ss");
        f2b.o("TelHealth.PhoneTelecomUtils", "onSimStateChanged() called with: slotSubId = [" + iE + "], iccState = [" + strH + "]");
        if ("LOADED".equals(strH)) {
            i(context, iE);
        }
        e(context, false);
    }

    public static void k(Context context, boolean z, String str) {
        f2b.o("TelHealth.PhoneTelecomUtils", "onWearableConnectChange() called with: context = [" + context + "], connected = [" + z + "]");
        if (!tmm.a(str).k1()) {
            f2b.g("TelHealth.PhoneTelecomUtils", "onWearableConnectChange not support");
            return;
        }
        m(context, z, str);
        if (z) {
            orf.a(context, b, c, 2);
            orf.a(context, d, e, 2);
        } else {
            try {
                context.unregisterReceiver(b);
                context.unregisterReceiver(d);
            } catch (Exception e2) {
                f2b.o("TelHealth.PhoneTelecomUtils", "onWearableConnectChange: unregisterReceiver:" + e2.getMessage());
            }
            l(context);
        }
        if (z) {
            e(context, false);
            h(context);
        }
    }

    public static void l(Context context) {
        final TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(HintConstants.AUTOFILL_HINT_PHONE);
        if (telephonyManager == null) {
            return;
        }
        f2b.o("TelHealth.PhoneTelecomUtils", "removePhoneStateListener");
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.oplus.aiunit.vision.pie
            @Override // java.lang.Runnable
            public final void run() {
                PhoneTelecomUtils.b(telephonyManager);
            }
        });
    }

    public static void m(Context context, boolean z, String str) {
        Intent intent = new Intent("coloros.intent.action.health.DEVICE_CONNECTION_STATE_CHANGED");
        intent.setPackage("com.android.server.telecom");
        intent.putExtra("connect_status", z ? 1 : 0);
        intent.putExtra(ProtocolEventManager.Event.CONNECT_TYPE, 1);
        intent.putExtra("connect_mac_address", str);
        context.sendBroadcast(intent, xim.D() ? "oplus.permission.OPLUS_COMPONENT_SAFE" : "oppo.permission.OPPO_COMPONENT_SAFE");
    }

    public static void n(Context context, TelecomProto.WatchCallChange watchCallChange) {
        f2b.o("TelHealth.PhoneTelecomUtils", "sendWatchCallChange() called with: context = [" + context + "]");
        if (mxl.b() || mxl.c() || mxl.d()) {
            try {
                Bundle bundle = new Bundle();
                bundle.putInt("event_id", ys3.a(watchCallChange.getChangeStatus()));
                bundle.putBoolean("mute_state", watchCallChange.getMute());
                f2b.o("TelHealth.PhoneTelecomUtils", "sendWatchCallChange() called with: getChangeStatus = [" + watchCallChange.getChangeStatus() + "], mute = [" + watchCallChange.getMute() + "]");
                Intent intent = new Intent(context, (Class<?>) PhoneTelecomService.class);
                intent.putExtra("extra_data_bundle", bundle);
                context.startService(intent);
            } catch (Exception e2) {
                f2b.g("TelHealth.PhoneTelecomUtils", "sendWatchCallChange error " + e2.getMessage());
            }
        }
    }
}
