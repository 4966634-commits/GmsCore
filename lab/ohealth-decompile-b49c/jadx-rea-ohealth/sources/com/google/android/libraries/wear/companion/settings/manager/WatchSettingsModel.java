package com.google.android.libraries.wear.companion.settings.manager;

import androidx.exifinterface.media.ExifInterface;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.protogen.SettingSpec;
import com.google.android.libraries.wear.protogen.manager.SettingResult;
import kotlin.Metadata;

@PublicApi
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J/\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\"\u0004\b\u0000\u0010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00050\u00072\u0006\u0010\b\u001a\u0002H\u0005H&¢\u0006\u0002\u0010\tJ(\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00050\u000b0\u0003\"\u0004\b\u0000\u0010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0007H&J(\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00050\u000b0\r\"\u0004\b\u0000\u0010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0007H&J\"\u0010\u000e\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u00052\u0012\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00050\u000b0\rH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/settings/manager/WatchSettingsModel;", "", "set", "Lcom/google/android/libraries/wear/common/stream/SingleValueStream;", "Lcom/google/android/libraries/wear/common/result/SuccessOrFailure;", ExifInterface.GPS_DIRECTION_TRUE, "setting", "Lcom/google/android/libraries/wear/protogen/SettingSpec;", "value", "(Lcom/google/android/libraries/wear/protogen/SettingSpec;Ljava/lang/Object;)Lcom/google/android/libraries/wear/common/stream/SingleValueStream;", "get", "Lcom/google/android/libraries/wear/protogen/manager/SettingResult;", "subscribeTo", "Lcom/google/android/libraries/wear/common/stream/ValueStream;", "unsubscribeFrom", "", "valueStream", "java.com.google.android.libraries.wear.companion.settings.manager_manager"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface WatchSettingsModel {
    <T> SingleValueStream<SettingResult<T>> get(SettingSpec<T> setting);

    <T> SingleValueStream<SuccessOrFailure> set(SettingSpec<T> setting, T value);

    <T> ValueStream<SettingResult<T>> subscribeTo(SettingSpec<T> setting);

    <T> void unsubscribeFrom(ValueStream<? extends SettingResult<? extends T>> valueStream);
}
