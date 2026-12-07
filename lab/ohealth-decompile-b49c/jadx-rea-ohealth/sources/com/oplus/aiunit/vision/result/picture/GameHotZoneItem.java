package com.oplus.aiunit.vision.result.picture;

import android.graphics.RectF;
import androidx.health.connect.client.records.Vo2MaxRecord;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB'\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/result/picture/GameHotZoneItem;", "", "type", "", "name", "", "score", "", "rect", "Landroid/graphics/RectF;", "(ILjava/lang/String;FLandroid/graphics/RectF;)V", "getName", "()Ljava/lang/String;", "getRect", "()Landroid/graphics/RectF;", "getScore", "()F", "getType", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final /* data */ class GameHotZoneItem {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public final int a;

    @NotNull
    public final String b;
    public final float c;

    @NotNull
    public final RectF d;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/vision/result/picture/GameHotZoneItem$Companion;", "", "()V", "fromJsonObject", "Lcom/oplus/aiunit/vision/result/picture/GameHotZoneItem;", "jsonObj", "Lorg/json/JSONObject;", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @JvmStatic
        @Nullable
        public final GameHotZoneItem fromJsonObject(@Nullable JSONObject jsonObj) throws JSONException {
            if (jsonObj == null) {
                return null;
            }
            try {
                int i = jsonObj.getInt("labelId");
                String string = jsonObj.getString("text");
                float fFloatValue = BigDecimal.valueOf(jsonObj.getDouble("score")).floatValue();
                JSONArray jSONArray = jsonObj.getJSONArray("bbox");
                RectF rectF = new RectF(BigDecimal.valueOf(jSONArray.getDouble(0)).floatValue(), BigDecimal.valueOf(jSONArray.getDouble(1)).floatValue(), BigDecimal.valueOf(jSONArray.getDouble(2)).floatValue(), BigDecimal.valueOf(jSONArray.getDouble(3)).floatValue());
                Intrinsics.checkNotNull(string);
                return new GameHotZoneItem(i, string, fFloatValue, rectF);
            } catch (Exception unused) {
                return null;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public GameHotZoneItem(int i, @NotNull String name, float f, @NotNull RectF rect) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(rect, "rect");
        this.a = i;
        this.b = name;
        this.c = f;
        this.d = rect;
    }

    public static /* synthetic */ GameHotZoneItem copy$default(GameHotZoneItem gameHotZoneItem, int i, String str, float f, RectF rectF, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = gameHotZoneItem.a;
        }
        if ((i2 & 2) != 0) {
            str = gameHotZoneItem.b;
        }
        if ((i2 & 4) != 0) {
            f = gameHotZoneItem.c;
        }
        if ((i2 & 8) != 0) {
            rectF = gameHotZoneItem.d;
        }
        return gameHotZoneItem.copy(i, str, f, rectF);
    }

    @JvmStatic
    @Nullable
    public static final GameHotZoneItem fromJsonObject(@Nullable JSONObject jSONObject) {
        return INSTANCE.fromJsonObject(jSONObject);
    }

    /* renamed from: component1, reason: from getter */
    public final int getA() {
        return this.a;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getB() {
        return this.b;
    }

    /* renamed from: component3, reason: from getter */
    public final float getC() {
        return this.c;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final RectF getD() {
        return this.d;
    }

    @NotNull
    public final GameHotZoneItem copy(int type, @NotNull String name, float score, @NotNull RectF rect) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(rect, "rect");
        return new GameHotZoneItem(type, name, score, rect);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GameHotZoneItem)) {
            return false;
        }
        GameHotZoneItem gameHotZoneItem = (GameHotZoneItem) other;
        return this.a == gameHotZoneItem.a && Intrinsics.areEqual(this.b, gameHotZoneItem.b) && Float.compare(this.c, gameHotZoneItem.c) == 0 && Intrinsics.areEqual(this.d, gameHotZoneItem.d);
    }

    @NotNull
    public final String getName() {
        return this.b;
    }

    @NotNull
    public final RectF getRect() {
        return this.d;
    }

    public final float getScore() {
        return this.c;
    }

    public final int getType() {
        return this.a;
    }

    public int hashCode() {
        return this.d.hashCode() + ((Float.hashCode(this.c) + ((this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31)) * 31);
    }

    @NotNull
    public String toString() {
        return "GameHotZoneItem(type=" + this.a + ", name=" + this.b + ", score=" + this.c + ", rect=" + this.d + ')';
    }
}
