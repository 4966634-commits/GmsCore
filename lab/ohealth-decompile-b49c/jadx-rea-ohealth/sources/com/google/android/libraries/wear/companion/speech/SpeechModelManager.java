package com.google.android.libraries.wear.companion.speech;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.result.Result;
import com.heytap.health.band.cities.CityBean;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@PublicApi
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J6\u0010\u0002\u001a(\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0012\u00060\u0006j\u0002`\u00070\u0003j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004`\bH¦@¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fH&J2\u0010\u0010\u001a\u001c\u0012\u0004\u0012\u00020\u0011\u0012\b\u0012\u00060\u0006j\u0002`\u00070\u0003j\b\u0012\u0004\u0012\u00020\u0011`\b2\u0006\u0010\u000e\u001a\u00020\u000fH¦@¢\u0006\u0004\b\u0012\u0010\u0013ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0014À\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/speech/SpeechModelManager;", "", "getAllModels", "Lcom/google/android/libraries/wear/common/result/Result;", "", "Lcom/google/android/libraries/wear/companion/speech/SpeechModel;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Lcom/google/android/libraries/wear/common/result/ExceptionalResult;", "getAllModels-oBQ_aTA", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "installLanguagePackModel", "Lkotlinx/coroutines/flow/Flow;", "Lcom/google/android/libraries/wear/companion/speech/ModelDownloadStatus;", CityBean.LOCALE, "Ljava/util/Locale;", "uninstallLanguagePackModel", "Lcom/google/android/libraries/wear/companion/speech/ModelDeleteStatus;", "uninstallLanguagePackModel-nDV50x0", "(Ljava/util/Locale;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "java.com.google.android.libraries.wear.companion.speech_speech"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface SpeechModelManager {
    /* renamed from: getAllModels-oBQ_aTA, reason: not valid java name */
    Object m4820getAllModelsoBQ_aTA(Continuation<? super Result<? extends List<? extends SpeechModel>, ? extends Exception>> continuation);

    Flow<ModelDownloadStatus> installLanguagePackModel(Locale locale);

    /* renamed from: uninstallLanguagePackModel-nDV50x0, reason: not valid java name */
    Object m4821uninstallLanguagePackModelnDV50x0(Locale locale, Continuation<? super Result<? extends ModelDeleteStatus, ? extends Exception>> continuation);
}
