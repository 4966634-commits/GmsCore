package com.heytap.health.base.sp;

import androidx.autofill.HintConstants;
import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.Serializer;
import androidx.datastore.preferences.PreferencesProto;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesFactory;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.qve;
import com.oplus.aiunit.vision.rv;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0096@¢\u0006\u0004\b\t\u0010\nJ \u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/base/sp/EncryptedPreferenceSerializer;", "Landroidx/datastore/core/Serializer;", "Landroidx/datastore/preferences/core/Preferences;", "", HintConstants.AUTOFILL_HINT_PASSWORD, "<init>", "(Ljava/lang/String;)V", "Ljava/io/InputStream;", "input", "readFrom", "(Ljava/io/InputStream;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "t", "Ljava/io/OutputStream;", "output", "", "b", "(Landroidx/datastore/preferences/core/Preferences;Ljava/io/OutputStream;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "()Landroidx/datastore/preferences/core/Preferences;", "defaultValue", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMultiProgressDataStoreRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiProgressDataStoreRepository.kt\ncom/heytap/health/base/sp/EncryptedPreferenceSerializer\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,871:1\n216#2,2:872\n*S KotlinDebug\n*F\n+ 1 MultiProgressDataStoreRepository.kt\ncom/heytap/health/base/sp/EncryptedPreferenceSerializer\n*L\n694#1:872,2\n*E\n"})
/* loaded from: classes8.dex */
public final class EncryptedPreferenceSerializer implements Serializer<Preferences> {

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public final String password;

    public EncryptedPreferenceSerializer(@Nullable String str) {
        this.password = str;
    }

    @Override // androidx.datastore.core.Serializer
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Preferences getDefaultValue() {
        return PreferencesFactory.createEmpty();
    }

    @Override // androidx.datastore.core.Serializer
    @Nullable
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Object writeTo(@NotNull Preferences preferences, @NotNull OutputStream outputStream, @NotNull Continuation<? super Unit> continuation) throws CorruptionException {
        try {
            String str = this.password;
            if (str != null && str.length() != 0) {
                outputStream = rv.a.b(outputStream, this.password);
            }
            try {
                Map<Preferences.Key<?>, Object> mapAsMap = preferences.asMap();
                PreferencesProto.PreferenceMap.Builder builderNewBuilder = PreferencesProto.PreferenceMap.newBuilder();
                for (Map.Entry<Preferences.Key<?>, Object> entry : mapAsMap.entrySet()) {
                    builderNewBuilder.putPreferences(entry.getKey().getName(), qve.a.b(entry.getValue()));
                }
                builderNewBuilder.build().writeTo(outputStream);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(outputStream, null);
                return Unit.INSTANCE;
            } finally {
            }
        } catch (Exception e) {
            throw new CorruptionException("writeTo, " + e.getMessage(), e);
        }
    }

    @Override // androidx.datastore.core.Serializer
    @Nullable
    public Object readFrom(@NotNull InputStream inputStream, @NotNull Continuation<? super Preferences> continuation) throws CorruptionException {
        try {
            String str = this.password;
            if (str != null && str.length() != 0) {
                inputStream = rv.a.a(inputStream, this.password);
            }
            try {
                PreferencesProto.PreferenceMap from = PreferencesProto.PreferenceMap.parseFrom(inputStream);
                MutablePreferences mutablePreferencesCreateMutable = PreferencesFactory.createMutable(new Preferences.Pair[0]);
                Map<String, PreferencesProto.Value> preferencesMap = from.getPreferencesMap();
                Intrinsics.checkNotNullExpressionValue(preferencesMap, "getPreferencesMap(...)");
                for (Map.Entry<String, PreferencesProto.Value> entry : preferencesMap.entrySet()) {
                    String key = entry.getKey();
                    PreferencesProto.Value value = entry.getValue();
                    qve qveVar = qve.a;
                    Intrinsics.checkNotNull(key);
                    Intrinsics.checkNotNull(value);
                    qveVar.a(key, value, mutablePreferencesCreateMutable);
                }
                Preferences preferences = mutablePreferencesCreateMutable.toPreferences();
                CloseableKt.closeFinally(inputStream, null);
                return preferences;
            } finally {
            }
        } catch (Exception e) {
            throw new CorruptionException("readFrom, " + e.getMessage(), e);
        }
    }
}
