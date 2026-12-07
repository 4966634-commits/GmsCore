package com.google.android.libraries.wear.companion.bugreport;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.ValueStream;
import java.io.File;
import java.util.List;
import kotlin.Metadata;

@PublicApi
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0014\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00140\u0013H&J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00132\u0006\u0010\u0017\u001a\u00020\u0018H&J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u00132\u0006\u0010\u0017\u001a\u00020\u0018H&J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u00132\u0006\u0010\u0017\u001a\u00020\u0018H&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0006R\u0018\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0006R\u0018\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0006R\u0018\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001bÀ\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/bugreport/BugReportApi;", "", "lastReceivedBugReport", "Lcom/google/android/libraries/wear/common/stream/ValueStream;", "Lcom/google/android/libraries/wear/companion/bugreport/BugReport;", "getLastReceivedBugReport", "()Lcom/google/android/libraries/wear/common/stream/ValueStream;", "lastReceivedScreenshot", "Ljava/io/File;", "getLastReceivedScreenshot", "lastReceivedScreenRecording", "getLastReceivedScreenRecording", "lastBugreportRequest", "", "getLastBugreportRequest", "lastReceivedError", "Lcom/google/android/libraries/wear/companion/bugreport/BugreportError;", "getLastReceivedError", "getAllBugReports", "Lcom/google/android/libraries/wear/common/stream/SingleValueStream;", "", "requestBugReport", "Lcom/google/android/libraries/wear/common/result/SuccessOrFailure;", "peerId", "", "requestBugReportWithConsentUi", "requestScreenshot", "java.com.google.android.libraries.wear.companion.bugreport_bugreport"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface BugReportApi {
    SingleValueStream<List<BugReport>> getAllBugReports();

    ValueStream<Boolean> getLastBugreportRequest();

    ValueStream<BugReport> getLastReceivedBugReport();

    ValueStream<zza> getLastReceivedError();

    ValueStream<File> getLastReceivedScreenRecording();

    ValueStream<File> getLastReceivedScreenshot();

    SingleValueStream<SuccessOrFailure> requestBugReport(String peerId);

    SingleValueStream<SuccessOrFailure> requestBugReportWithConsentUi(String peerId);

    SingleValueStream<SuccessOrFailure> requestScreenshot(String peerId);
}
