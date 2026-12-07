package com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview;

import com.heytap.databaseengineservice.db.table.DBTableConstants;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u001c\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0005H&J\u001c\u0010\t\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u000b\u001a\u00020\u0003H&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\u0003H&J\b\u0010\u000f\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/esim/provisioning/odsa/webview/Ts43V6JsInterface;", "", "profileReadyWithActivationCode", "", "activationCode", "", "profileReadyWithDefaultSmdp", "smdpAddress", "iccid", "SelectionCompleted", DBTableConstants.UserBoundDeviceTable.IMEI, "finishFlow", "pollIntervalMinutes", "", "dismissFlow", "deleteToken", "java.com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview_webview"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface Ts43V6JsInterface {
    void SelectionCompleted(String iccid, String imei);

    void deleteToken();

    void dismissFlow();

    void finishFlow();

    void finishFlow(int pollIntervalMinutes);

    void profileReadyWithActivationCode(String activationCode);

    void profileReadyWithDefaultSmdp(String smdpAddress, String iccid);
}
