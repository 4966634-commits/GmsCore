package com.google.android.libraries.wear.companion.watchlicenses;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.ValueStream;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;

@PublicApi
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J,\u0010\u001b\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00140\u0012j\b\u0012\u0004\u0012\u00020\u001c`\u00150\u00032\u0006\u0010\u001d\u001a\u00020\u001eH&J$\u0010\u001f\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00140\u0012j\b\u0012\u0004\u0012\u00020\u001c`\u00150\u0003H&J$\u0010 \u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00140\u0012j\b\u0012\u0004\u0012\u00020!`\u00150\u0003H&J,\u0010\"\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00140\u0012j\b\u0012\u0004\u0012\u00020\u001c`\u00150\u00032\u0006\u0010#\u001a\u00020\nH&R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038&X§\u0004¢\u0006\f\u0012\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\n8&X§\u0004¢\u0006\f\u0012\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\bR.\u0010\u0011\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012j\b\u0012\u0004\u0012\u00020\u0013`\u00150\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\bR\u0018\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u001aø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006$À\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/watchlicenses/LicensesModel;", "", "licenses", "Lcom/google/android/libraries/wear/common/stream/SingleValueStream;", "Lcom/google/android/libraries/wear/companion/watchlicenses/LicensesResult;", "getLicenses$annotations", "()V", "getLicenses", "()Lcom/google/android/libraries/wear/common/stream/SingleValueStream;", "licensesLabel", "", "getLicensesLabel$annotations", "getLicensesLabel", "()Ljava/lang/String;", "apiVersion", "Lcom/google/android/libraries/wear/companion/watchlicenses/Version;", "getApiVersion", "index", "Lcom/google/android/libraries/wear/common/result/Result;", "Lcom/google/android/libraries/wear/companion/watchlicenses/LicenseIndex;", "", "Lcom/google/android/libraries/wear/common/result/FailureOr;", "getIndex", "isLicenseSupported", "Lcom/google/android/libraries/wear/common/stream/ValueStream;", "", "()Lcom/google/android/libraries/wear/common/stream/ValueStream;", "getAppLicense", "Lcom/google/android/libraries/wear/companion/watchlicenses/LicenseContent;", "key", "Lcom/google/android/libraries/wear/companion/watchlicenses/LicenseKey;", "getSystemLicenses", "getSystemLicensePartitions", "Lcom/google/android/libraries/wear/companion/watchlicenses/SystemLicensePartitionResult;", "getSystemLicenseContent", "partition", "java.com.google.android.libraries.wear.companion.watchlicenses_watchlicenses"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface LicensesModel {
    @Deprecated(message = "Use license v2 API instead, if supported")
    static /* synthetic */ void getLicenses$annotations() {
    }

    @Deprecated(message = "Use license v2 API instead, if supported")
    static /* synthetic */ void getLicensesLabel$annotations() {
    }

    SingleValueStream<Version> getApiVersion();

    SingleValueStream<Result<LicenseContent, Unit>> getAppLicense(LicenseKey key);

    SingleValueStream<Result<LicenseIndex, Unit>> getIndex();

    SingleValueStream<LicensesResult> getLicenses();

    String getLicensesLabel();

    SingleValueStream<Result<LicenseContent, Unit>> getSystemLicenseContent(String partition);

    SingleValueStream<Result<SystemLicensePartitionResult, Unit>> getSystemLicensePartitions();

    SingleValueStream<Result<LicenseContent, Unit>> getSystemLicenses();

    ValueStream<Boolean> isLicenseSupported();
}
