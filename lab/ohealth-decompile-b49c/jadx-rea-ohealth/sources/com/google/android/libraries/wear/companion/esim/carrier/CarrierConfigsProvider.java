package com.google.android.libraries.wear.companion.esim.carrier;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;

@PublicApi
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bg\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/esim/carrier/CarrierConfigsProvider;", "", "getSupportedConfigs", "Lcom/google/android/libraries/wear/companion/esim/carrier/CarrierConfigurations;", "model", "", "java.com.google.android.libraries.wear.companion.esim.carrier_carrier"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface CarrierConfigsProvider {
    CarrierConfigurations getSupportedConfigs(String model);
}
