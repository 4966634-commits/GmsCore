package com.oplus.aiunit.vision.client;

import android.content.Context;
import android.graphics.Bitmap;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.protocol.common.ImageFormat;
import com.oplus.aiunit.vision.common.GameType;
import com.oplus.aiunit.vision.detector.ocr.OcrGameTimeDetector;
import com.oplus.aiunit.vision.i78;
import com.oplus.aiunit.vision.j78;
import com.oplus.aiunit.vision.k1;
import com.oplus.aiunit.vision.slot.ocr.GameTimeOutputSlot;
import com.oplus.aiunit.vision.slot.picture.DupInputSlot;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00192\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J=\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000f\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/client/GameTimeClient;", "Lcom/oplus/aiunit/vision/k1;", "Lcom/oplus/aiunit/vision/i78;", "Lcom/oplus/aiunit/vision/slot/ocr/GameTimeOutputSlot;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/graphics/Bitmap;", "bitmap", "Lcom/oplus/aiunit/vision/common/GameType;", "type", "", "autoCut", "", "process", "(Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/common/GameType;Z)Ljava/lang/String;", "", "bytes", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "Lcom/oplus/aiunit/core/protocol/common/ImageFormat;", "format", "([BIILcom/oplus/aiunit/core/protocol/common/ImageFormat;Lcom/oplus/aiunit/vision/common/GameType;)Ljava/lang/String;", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class GameTimeClient extends k1<i78, GameTimeOutputSlot> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameTimeClient(@NotNull Context context) {
        super(context, new OcrGameTimeDetector(context), "GameTimeClient");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ String process$default(GameTimeClient gameTimeClient, Bitmap bitmap, GameType gameType, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            gameType = GameType.WZ;
        }
        if ((i & 4) != 0) {
            z = true;
        }
        return gameTimeClient.process(bitmap, gameType, z);
    }

    @JvmOverloads
    @Nullable
    public final String process(@NotNull Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return process$default(this, bitmap, null, false, 6, null);
    }

    public static /* synthetic */ String process$default(GameTimeClient gameTimeClient, byte[] bArr, int i, int i2, ImageFormat imageFormat, GameType gameType, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            imageFormat = ImageFormat.RGBA;
        }
        ImageFormat imageFormat2 = imageFormat;
        if ((i3 & 16) != 0) {
            gameType = GameType.WZ;
        }
        return gameTimeClient.process(bArr, i, i2, imageFormat2, gameType);
    }

    @JvmOverloads
    @Nullable
    public final String process(@NotNull Bitmap bitmap, @NotNull GameType type) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(type, "type");
        return process$default(this, bitmap, type, false, 4, null);
    }

    @JvmOverloads
    @Nullable
    public final String process(@NotNull byte[] bytes, int i, int i2) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return process$default(this, bytes, i, i2, null, null, 24, null);
    }

    @JvmOverloads
    @Nullable
    public final String process(@NotNull byte[] bytes, int i, int i2, @NotNull ImageFormat format) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Intrinsics.checkNotNullParameter(format, "format");
        return process$default(this, bytes, i, i2, format, null, 16, null);
    }

    @JvmOverloads
    @Nullable
    public final String process(@NotNull final Bitmap bitmap, @NotNull final GameType type, final boolean autoCut) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(type, "type");
        return (String) runAction(new k1.a<String>() { // from class: com.oplus.aiunit.vision.client.GameTimeClient.process.1
            @Override // com.oplus.aiunit.vision.k1.a
            @Nullable
            public String failure(@NotNull ErrorCode errorCode, @NotNull String str) {
                return (String) k1.a.C0535a.a(this, errorCode, str);
            }

            @Override // com.oplus.aiunit.vision.k1.a
            @Nullable
            public String run() {
                Bitmap bitmapCreateBitmap;
                i78 i78VarCreateInputSlot = GameTimeClient.this.getDetector().createInputSlot();
                Intrinsics.checkNotNullExpressionValue(i78VarCreateInputSlot, "createInputSlot(...)");
                i78VarCreateInputSlot.setCustomParam("gametype", type.getAlias());
                j78 j78VarCreateOutputSlot = GameTimeClient.this.getDetector().createOutputSlot();
                Intrinsics.checkNotNullExpressionValue(j78VarCreateOutputSlot, "createOutputSlot(...)");
                GameTimeOutputSlot gameTimeOutputSlot = (GameTimeOutputSlot) j78VarCreateOutputSlot;
                if (autoCut) {
                    int width = bitmap.getWidth() / 2;
                    try {
                        if (type == GameType.WZ) {
                            bitmapCreateBitmap = Bitmap.createBitmap(bitmap, width - 320, 0, DupInputSlot.DupOptions.DEFAULT_COMPRESS_TARGET_HEIGHT, 300);
                        } else {
                            double d = width;
                            bitmapCreateBitmap = Bitmap.createBitmap(bitmap, width - ((int) (0.45d * d)), 80, (int) (d * 0.9d), 280);
                        }
                    } catch (IllegalArgumentException unused) {
                    }
                } else {
                    bitmapCreateBitmap = null;
                }
                if (bitmapCreateBitmap != null) {
                    i78VarCreateInputSlot.setTargetBitmap(bitmapCreateBitmap);
                    GameTimeClient.this.getDetector().process(i78VarCreateInputSlot, gameTimeOutputSlot);
                    bitmapCreateBitmap.recycle();
                } else {
                    i78VarCreateInputSlot.setTargetBitmap(bitmap);
                    GameTimeClient.this.getDetector().process(i78VarCreateInputSlot, gameTimeOutputSlot);
                }
                return gameTimeOutputSlot.getResult();
            }
        });
    }

    @JvmOverloads
    @Nullable
    public final String process(@NotNull final byte[] bytes, final int width, final int height, @NotNull final ImageFormat format, @NotNull final GameType type) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(type, "type");
        return (String) runAction(new k1.a<String>() { // from class: com.oplus.aiunit.vision.client.GameTimeClient.process.2
            @Override // com.oplus.aiunit.vision.k1.a
            @Nullable
            public String failure(@NotNull ErrorCode errorCode, @NotNull String str) {
                return (String) k1.a.C0535a.a(this, errorCode, str);
            }

            @Override // com.oplus.aiunit.vision.k1.a
            @Nullable
            public String run() {
                i78 i78VarCreateInputSlot = GameTimeClient.this.getDetector().createInputSlot();
                Intrinsics.checkNotNullExpressionValue(i78VarCreateInputSlot, "createInputSlot(...)");
                i78VarCreateInputSlot.setCustomParam("gametype", type.getAlias());
                j78 j78VarCreateOutputSlot = GameTimeClient.this.getDetector().createOutputSlot();
                Intrinsics.checkNotNullExpressionValue(j78VarCreateOutputSlot, "createOutputSlot(...)");
                GameTimeOutputSlot gameTimeOutputSlot = (GameTimeOutputSlot) j78VarCreateOutputSlot;
                i78VarCreateInputSlot.setTargetData(bytes, width, height, format);
                GameTimeClient.this.getDetector().process(i78VarCreateInputSlot, gameTimeOutputSlot);
                return gameTimeOutputSlot.getResult();
            }
        });
    }
}
