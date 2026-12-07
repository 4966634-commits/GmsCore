package com.oplus.aiunit.vision.result.classify;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u007f\b\u0000\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010¢\u0006\u0002\u0010\u0011J\b\u0010!\u001a\u00020\"H\u0016R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0013¨\u0006#"}, d2 = {"Lcom/oplus/aiunit/vision/result/classify/SubjectResult;", "", "type", "", "confidence", "", "x1", "y1", "x2", "y2", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "cls", "area", TtmlNode.CENTER, "major", "", "(IFFFFFIIIFFZ)V", "getArea", "()F", "getCenter", "getCls", "()I", "getConfidence", "getHeight", "getMajor", "()Z", "getType", "getWidth", "getX1", "getX2", "getY1", "getY2", "toString", "", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SubjectResult {
    public final int a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final int g;
    public final int h;
    public final int i;
    public final float j;
    public final float k;
    public final boolean l;

    public SubjectResult() {
        this(0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0.0f, 0.0f, false, 4095, null);
    }

    /* renamed from: getArea, reason: from getter */
    public final float getJ() {
        return this.j;
    }

    /* renamed from: getCenter, reason: from getter */
    public final float getK() {
        return this.k;
    }

    /* renamed from: getCls, reason: from getter */
    public final int getI() {
        return this.i;
    }

    /* renamed from: getConfidence, reason: from getter */
    public final float getB() {
        return this.b;
    }

    /* renamed from: getHeight, reason: from getter */
    public final int getH() {
        return this.h;
    }

    /* renamed from: getMajor, reason: from getter */
    public final boolean getL() {
        return this.l;
    }

    /* renamed from: getType, reason: from getter */
    public final int getA() {
        return this.a;
    }

    /* renamed from: getWidth, reason: from getter */
    public final int getG() {
        return this.g;
    }

    /* renamed from: getX1, reason: from getter */
    public final float getC() {
        return this.c;
    }

    /* renamed from: getX2, reason: from getter */
    public final float getE() {
        return this.e;
    }

    /* renamed from: getY1, reason: from getter */
    public final float getD() {
        return this.d;
    }

    /* renamed from: getY2, reason: from getter */
    public final float getF() {
        return this.f;
    }

    @NotNull
    public String toString() {
        return "SubjectResult[type:" + this.a + ", confidence:" + this.b + AbstractJsonLexerKt.END_LIST;
    }

    public SubjectResult(int i, float f, float f2, float f3, float f4, float f5, int i2, int i3, int i4, float f6, float f7, boolean z) {
        this.a = i;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = f5;
        this.g = i2;
        this.h = i3;
        this.i = i4;
        this.j = f6;
        this.k = f7;
        this.l = z;
    }

    public /* synthetic */ SubjectResult(int i, float f, float f2, float f3, float f4, float f5, int i2, int i3, int i4, float f6, float f7, boolean z, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? -1 : i, (i5 & 2) != 0 ? 0.0f : f, (i5 & 4) != 0 ? 0.0f : f2, (i5 & 8) != 0 ? 0.0f : f3, (i5 & 16) != 0 ? 0.0f : f4, (i5 & 32) != 0 ? 0.0f : f5, (i5 & 64) != 0 ? 0 : i2, (i5 & 128) != 0 ? 0 : i3, (i5 & 256) != 0 ? 0 : i4, (i5 & 512) != 0 ? 0.0f : f6, (i5 & 1024) == 0 ? f7 : 0.0f, (i5 & 2048) != 0 ? false : z);
    }
}
