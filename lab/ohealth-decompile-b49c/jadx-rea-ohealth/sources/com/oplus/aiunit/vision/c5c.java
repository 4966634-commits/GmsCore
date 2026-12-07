package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.gson.Gson;
import com.heytap.health.data_migration.protocol.Message;
import com.heytap.health.data_migration.protocol.bean.ExchangeMY;
import com.heytap.health.data_migration.protocol.bean.ExchangePublic;
import com.heytap.health.data_migration.protocol.bean.ReturnResult;
import com.heytap.health.data_migration.protocol.bean.StorageSize;
import com.heytap.health.data_migration.protocol.bean.User;
import com.heytap.health.data_migration.protocol.bean.Version;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \n2\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000f\u001a\u00020\u000e2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0012\u001a\b\u0012\u0002\b\u0003\u0018\u00010\f2\u0006\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/c5c;", "", "<init>", "()V", "", "text", "Lcom/heytap/health/data_migration/protocol/Message;", "c", "(Ljava/lang/String;)Lcom/heytap/health/data_migration/protocol/Message;", "value", "b", "(Ljava/lang/Object;)Ljava/lang/String;", "Ljava/lang/Class;", "cls", "", "d", "(Ljava/lang/Class;)I", "type", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)Ljava/lang/Class;", "Lcom/google/gson/Gson;", "Lcom/google/gson/Gson;", "gson", "data_migration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class c5c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Gson gson = new Gson();

    public final Class<?> a(int type) {
        switch (type) {
            case 1:
                return ReturnResult.class;
            case 2:
                return ExchangeMY.class;
            case 3:
                return ExchangePublic.class;
            case 4:
                return Version.class;
            case 5:
                return User.class;
            case 6:
                return StorageSize.class;
            default:
                return null;
        }
    }

    @Nullable
    public final String b(@NotNull Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        int iD = d(value.getClass());
        f2b.c("MessageConverter", "generateMessage() called with: value = " + value + ", type = " + iD);
        if (iD < 0) {
            return null;
        }
        try {
            return this.gson.toJson(new Message(iD, value));
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    public final Message c(@NotNull String text) throws JSONException {
        Intrinsics.checkNotNullParameter(text, "text");
        try {
            JSONObject jSONObject = new JSONObject(text);
            int i = jSONObject.getInt("type");
            Class<?> clsA = a(i);
            if (clsA == null) {
                return null;
            }
            Object objFromJson = this.gson.fromJson(jSONObject.getString("value"), (Class<Object>) clsA);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            return new Message(i, objFromJson);
        } catch (Exception e) {
            f2b.h("MessageConverter", "parse", e);
            return null;
        }
    }

    public final int d(Class<?> cls) {
        if (Intrinsics.areEqual(cls, ExchangeMY.class)) {
            return 2;
        }
        if (Intrinsics.areEqual(cls, Version.class)) {
            return 4;
        }
        if (Intrinsics.areEqual(cls, ExchangePublic.class)) {
            return 3;
        }
        if (Intrinsics.areEqual(cls, User.class)) {
            return 5;
        }
        if (Intrinsics.areEqual(cls, ReturnResult.class)) {
            return 1;
        }
        return Intrinsics.areEqual(cls, StorageSize.class) ? 6 : -1;
    }
}
