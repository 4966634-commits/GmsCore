package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\n\u0010\u000bJ7\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/vzg;", "", "<init>", "()V", ExifInterface.GPS_DIRECTION_TRUE, "", "timeTemplate", "Ljava/lang/Class;", "clazz", "", "b", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/util/List;", "Lcom/google/gson/Gson;", "gson", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/google/gson/Gson;Ljava/lang/String;Ljava/lang/Class;)Ljava/util/List;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class vzg {

    @NotNull
    public static final vzg a = new vzg();

    @NotNull
    public final <T> List<T> a(@NotNull Gson gson, @NotNull String timeTemplate, @NotNull Class<T> clazz) throws JsonSyntaxException {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(timeTemplate, "timeTemplate");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Object objFromJson = gson.fromJson(timeTemplate, TypeToken.getParameterized(List.class, clazz).getType());
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return (List) objFromJson;
    }

    @NotNull
    public final <T> List<T> b(@NotNull String timeTemplate, @NotNull Class<T> clazz) throws JsonSyntaxException {
        Intrinsics.checkNotNullParameter(timeTemplate, "timeTemplate");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return a(new Gson(), timeTemplate, clazz);
    }
}
