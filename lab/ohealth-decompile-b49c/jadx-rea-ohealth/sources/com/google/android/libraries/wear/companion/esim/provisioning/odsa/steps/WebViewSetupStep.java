package com.google.android.libraries.wear.companion.esim.provisioning.odsa.steps;

import android.webkit.WebView;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.setup.SetupStep;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@PublicApi
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H&J\b\u0010\u0011\u001a\u00020\u000eH&R\u0018\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u0004\u0018\u00010\nX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/google/android/libraries/wear/companion/esim/provisioning/odsa/steps/WebViewSetupStep;", "Lcom/google/android/libraries/wear/companion/setup/SetupStep;", "<init>", "()V", "status", "Lcom/google/android/libraries/wear/common/stream/ValueStream;", "Lcom/google/android/libraries/wear/companion/esim/provisioning/odsa/steps/WebViewSetupStep$Status;", "getStatus", "()Lcom/google/android/libraries/wear/common/stream/ValueStream;", "userActionUri", "", "getUserActionUri", "()Ljava/lang/String;", "loadWebView", "", "webView", "Landroid/webkit/WebView;", "finish", "Status", "java.com.google.android.libraries.wear.companion.esim.provisioning.odsa.steps_steps"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class WebViewSetupStep implements SetupStep {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/google/android/libraries/wear/companion/esim/provisioning/odsa/steps/WebViewSetupStep$Status;", "", "<init>", "(Ljava/lang/String;I)V", "NOT_READY", "PROFILE_READY", "FINISHED", "ERROR", "ABORTED", "USER_ACTION", "java.com.google.android.libraries.wear.companion.esim.provisioning.odsa.steps_steps"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static final class Status {
        public static final Status ABORTED;
        public static final Status ERROR;
        public static final Status FINISHED;
        public static final Status NOT_READY;
        public static final Status PROFILE_READY;
        public static final Status USER_ACTION;
        private static final /* synthetic */ Status[] zza;
        private static final /* synthetic */ EnumEntries zzb;

        static {
            Status status = new Status("NOT_READY", 0);
            NOT_READY = status;
            Status status2 = new Status("PROFILE_READY", 1);
            PROFILE_READY = status2;
            Status status3 = new Status("FINISHED", 2);
            FINISHED = status3;
            Status status4 = new Status("ERROR", 3);
            ERROR = status4;
            Status status5 = new Status("ABORTED", 4);
            ABORTED = status5;
            Status status6 = new Status("USER_ACTION", 5);
            USER_ACTION = status6;
            Status[] statusArr = {status, status2, status3, status4, status5, status6};
            zza = statusArr;
            zzb = EnumEntriesKt.enumEntries(statusArr);
        }

        private Status(String str, int i) {
        }

        public static EnumEntries<Status> getEntries() {
            return zzb;
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public static Status[] values() {
            return (Status[]) zza.clone();
        }
    }

    public abstract void finish();

    public abstract ValueStream<Status> getStatus();

    public abstract String getUserActionUri();

    public abstract void loadWebView(WebView webView);
}
