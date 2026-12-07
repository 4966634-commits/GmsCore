package com.google.android.libraries.wear.companion.featurestates;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.stream.ValueStream;
import java.util.List;
import kotlin.Metadata;

@PublicApi
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001R\u001e\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/featurestates/FeatureStatesModel;", "", "featureStates", "Lcom/google/android/libraries/wear/common/stream/ValueStream;", "", "Lcom/google/android/libraries/wear/companion/featurestates/FeatureState;", "getFeatureStates", "()Lcom/google/android/libraries/wear/common/stream/ValueStream;", "java.com.google.android.libraries.wear.companion.featurestates_featurestates"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface FeatureStatesModel {
    ValueStream<List<FeatureState>> getFeatureStates();
}
