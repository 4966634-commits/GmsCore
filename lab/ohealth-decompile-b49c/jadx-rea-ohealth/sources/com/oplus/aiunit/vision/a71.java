package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\r\n\u0002\b\r\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000b\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\b\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\r\u0010\u0015R\"\u0010\u001e\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010 \u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u001a\u001a\u0004\b\u0007\u0010\u001b\"\u0004\b\u001f\u0010\u001dR\"\u0010\"\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001a\u001a\u0004\b\u0012\u0010\u001b\"\u0004\b!\u0010\u001d¨\u0006#"}, d2 = {"Lcom/oplus/aiunit/vision/a71;", "", "", DBHealthReviewPlan.TITLE, "summary", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/CharSequence;", "g", "()Ljava/lang/CharSequence;", "setTitle", "(Ljava/lang/CharSequence;)V", "b", "f", "setSummary", "", "", "c", "Ljava/util/List;", "d", "()Ljava/util/List;", "choices", "animTitles", "", "e", "I", "()I", "setSelectedIndex", "(I)V", "selectedIndex", "setAnimHeight", "animHeight", "setAnimWidth", "animWidth", "coui-support-card_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes9.dex */
public class a71 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public CharSequence title;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public CharSequence summary;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final List<String> choices;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<String> animTitles;

    /* renamed from: e, reason: from kotlin metadata */
    public int selectedIndex;

    /* renamed from: f, reason: from kotlin metadata */
    public int animHeight;

    /* renamed from: g, reason: from kotlin metadata */
    public int animWidth;

    public a71(@NotNull CharSequence title, @NotNull CharSequence summary) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(summary, "summary");
        this.title = title;
        this.summary = summary;
        this.choices = new ArrayList();
        this.animTitles = new ArrayList();
    }

    /* renamed from: a, reason: from getter */
    public final int getAnimHeight() {
        return this.animHeight;
    }

    @NotNull
    public final List<String> b() {
        return this.animTitles;
    }

    /* renamed from: c, reason: from getter */
    public final int getAnimWidth() {
        return this.animWidth;
    }

    @NotNull
    public final List<String> d() {
        return this.choices;
    }

    /* renamed from: e, reason: from getter */
    public final int getSelectedIndex() {
        return this.selectedIndex;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final CharSequence getSummary() {
        return this.summary;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final CharSequence getTitle() {
        return this.title;
    }
}
