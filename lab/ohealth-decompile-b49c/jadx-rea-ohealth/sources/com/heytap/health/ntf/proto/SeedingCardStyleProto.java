package com.heytap.health.ntf.proto;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.ntf.proto.ImagesElement;
import com.heytap.health.ntf.proto.ProcessInfo;
import com.heytap.health.ntf.proto.TextElement;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes10.dex */
public final class SeedingCardStyleProto extends GeneratedMessageLite<SeedingCardStyleProto, Builder> implements SeedingCardStyleProtoOrBuilder {
    public static final int B0COLOR_FIELD_NUMBER = 12;
    public static final int B0_FIELD_NUMBER = 11;
    public static final int B1COLOR_FIELD_NUMBER = 5;
    public static final int B1_FIELD_NUMBER = 13;
    public static final int BCOLOR_FIELD_NUMBER = 10;
    public static final int BGCOLOR_FIELD_NUMBER = 4;
    public static final int B_FIELD_NUMBER = 9;
    public static final int C1COLOR_FIELD_NUMBER = 6;
    public static final int C1_FIELD_NUMBER = 1;
    public static final int C2COLOR_FIELD_NUMBER = 7;
    public static final int C2_FIELD_NUMBER = 2;
    public static final int C3COLOR_FIELD_NUMBER = 8;
    public static final int C3_FIELD_NUMBER = 3;
    public static final int COUNTDOWNTARGET_FIELD_NUMBER = 15;
    private static final SeedingCardStyleProto DEFAULT_INSTANCE;
    public static final int DISMISSONCE_FIELD_NUMBER = 95;
    public static final int FORCESHOW_FIELD_NUMBER = 98;
    public static final int GROUPPRIORITY_FIELD_NUMBER = 96;
    public static final int IMAGES_FIELD_NUMBER = 102;
    public static final int NOTIFYLEVEL_FIELD_NUMBER = 99;
    private static volatile Parser<SeedingCardStyleProto> PARSER = null;
    public static final int PROCESS_FIELD_NUMBER = 14;
    public static final int SCORE_FIELD_NUMBER = 97;
    public static final int STARTTEXT_FIELD_NUMBER = 16;
    public static final int STEP_FIELD_NUMBER = 17;
    public static final int TEXTS_FIELD_NUMBER = 101;
    public static final int TYPE_FIELD_NUMBER = 100;
    private int b0Color_;
    private int b1Color_;
    private int bColor_;
    private int bgColor_;
    private int bitField0_;
    private int c1Color_;
    private int c2Color_;
    private int c3Color_;
    private long countDownTarget_;
    private boolean dismissOnce_;
    private boolean forceShow_;
    private int groupPriority_;
    private int notifyLevel_;
    private ProcessInfo process_;
    private float score_;
    private boolean startText_;
    private int step_;
    private String c1_ = "";
    private String c2_ = "";
    private String c3_ = "";
    private String b_ = "";
    private String b0_ = "";
    private String b1_ = "";
    private String type_ = "";
    private Internal.ProtobufList<TextElement> texts_ = GeneratedMessageLite.emptyProtobufList();
    private Internal.ProtobufList<ImagesElement> images_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<SeedingCardStyleProto, Builder> implements SeedingCardStyleProtoOrBuilder {
        public Builder addAllImages(Iterable<? extends ImagesElement> iterable) {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).addAllImages(iterable);
            return this;
        }

        public Builder addAllTexts(Iterable<? extends TextElement> iterable) {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).addAllTexts(iterable);
            return this;
        }

        public Builder addImages(ImagesElement imagesElement) {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).addImages(imagesElement);
            return this;
        }

        public Builder addTexts(TextElement textElement) {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).addTexts(textElement);
            return this;
        }

        public Builder clearB() {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).clearB();
            return this;
        }

        public Builder clearB0() {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).clearB0();
            return this;
        }

        public Builder clearB0Color() {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).clearB0Color();
            return this;
        }

        public Builder clearB1() {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).clearB1();
            return this;
        }

        public Builder clearB1Color() {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).clearB1Color();
            return this;
        }

        public Builder clearBColor() {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).clearBColor();
            return this;
        }

        public Builder clearBgColor() {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).clearBgColor();
            return this;
        }

        public Builder clearC1() {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).clearC1();
            return this;
        }

        public Builder clearC1Color() {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).clearC1Color();
            return this;
        }

        public Builder clearC2() {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).clearC2();
            return this;
        }

        public Builder clearC2Color() {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).clearC2Color();
            return this;
        }

        public Builder clearC3() {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).clearC3();
            return this;
        }

        public Builder clearC3Color() {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).clearC3Color();
            return this;
        }

        public Builder clearCountDownTarget() {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).clearCountDownTarget();
            return this;
        }

        public Builder clearDismissOnce() {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).clearDismissOnce();
            return this;
        }

        public Builder clearForceShow() {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).clearForceShow();
            return this;
        }

        public Builder clearGroupPriority() {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).clearGroupPriority();
            return this;
        }

        public Builder clearImages() {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).clearImages();
            return this;
        }

        public Builder clearNotifyLevel() {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).clearNotifyLevel();
            return this;
        }

        public Builder clearProcess() {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).clearProcess();
            return this;
        }

        public Builder clearScore() {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).clearScore();
            return this;
        }

        public Builder clearStartText() {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).clearStartText();
            return this;
        }

        public Builder clearStep() {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).clearStep();
            return this;
        }

        public Builder clearTexts() {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).clearTexts();
            return this;
        }

        public Builder clearType() {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).clearType();
            return this;
        }

        @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
        public String getB() {
            return ((SeedingCardStyleProto) this.instance).getB();
        }

        @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
        public String getB0() {
            return ((SeedingCardStyleProto) this.instance).getB0();
        }

        @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
        public ByteString getB0Bytes() {
            return ((SeedingCardStyleProto) this.instance).getB0Bytes();
        }

        @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
        public int getB0Color() {
            return ((SeedingCardStyleProto) this.instance).getB0Color();
        }

        @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
        public String getB1() {
            return ((SeedingCardStyleProto) this.instance).getB1();
        }

        @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
        public ByteString getB1Bytes() {
            return ((SeedingCardStyleProto) this.instance).getB1Bytes();
        }

        @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
        public int getB1Color() {
            return ((SeedingCardStyleProto) this.instance).getB1Color();
        }

        @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
        public ByteString getBBytes() {
            return ((SeedingCardStyleProto) this.instance).getBBytes();
        }

        @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
        public int getBColor() {
            return ((SeedingCardStyleProto) this.instance).getBColor();
        }

        @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
        public int getBgColor() {
            return ((SeedingCardStyleProto) this.instance).getBgColor();
        }

        @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
        public String getC1() {
            return ((SeedingCardStyleProto) this.instance).getC1();
        }

        @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
        public ByteString getC1Bytes() {
            return ((SeedingCardStyleProto) this.instance).getC1Bytes();
        }

        @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
        public int getC1Color() {
            return ((SeedingCardStyleProto) this.instance).getC1Color();
        }

        @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
        public String getC2() {
            return ((SeedingCardStyleProto) this.instance).getC2();
        }

        @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
        public ByteString getC2Bytes() {
            return ((SeedingCardStyleProto) this.instance).getC2Bytes();
        }

        @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
        public int getC2Color() {
            return ((SeedingCardStyleProto) this.instance).getC2Color();
        }

        @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
        public String getC3() {
            return ((SeedingCardStyleProto) this.instance).getC3();
        }

        @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
        public ByteString getC3Bytes() {
            return ((SeedingCardStyleProto) this.instance).getC3Bytes();
        }

        @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
        public int getC3Color() {
            return ((SeedingCardStyleProto) this.instance).getC3Color();
        }

        @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
        public long getCountDownTarget() {
            return ((SeedingCardStyleProto) this.instance).getCountDownTarget();
        }

        @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
        public boolean getDismissOnce() {
            return ((SeedingCardStyleProto) this.instance).getDismissOnce();
        }

        @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
        public boolean getForceShow() {
            return ((SeedingCardStyleProto) this.instance).getForceShow();
        }

        @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
        public int getGroupPriority() {
            return ((SeedingCardStyleProto) this.instance).getGroupPriority();
        }

        @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
        public ImagesElement getImages(int i) {
            return ((SeedingCardStyleProto) this.instance).getImages(i);
        }

        @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
        public int getImagesCount() {
            return ((SeedingCardStyleProto) this.instance).getImagesCount();
        }

        @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
        public List<ImagesElement> getImagesList() {
            return Collections.unmodifiableList(((SeedingCardStyleProto) this.instance).getImagesList());
        }

        @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
        public int getNotifyLevel() {
            return ((SeedingCardStyleProto) this.instance).getNotifyLevel();
        }

        @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
        public ProcessInfo getProcess() {
            return ((SeedingCardStyleProto) this.instance).getProcess();
        }

        @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
        public float getScore() {
            return ((SeedingCardStyleProto) this.instance).getScore();
        }

        @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
        public boolean getStartText() {
            return ((SeedingCardStyleProto) this.instance).getStartText();
        }

        @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
        public int getStep() {
            return ((SeedingCardStyleProto) this.instance).getStep();
        }

        @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
        public TextElement getTexts(int i) {
            return ((SeedingCardStyleProto) this.instance).getTexts(i);
        }

        @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
        public int getTextsCount() {
            return ((SeedingCardStyleProto) this.instance).getTextsCount();
        }

        @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
        public List<TextElement> getTextsList() {
            return Collections.unmodifiableList(((SeedingCardStyleProto) this.instance).getTextsList());
        }

        @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
        public String getType() {
            return ((SeedingCardStyleProto) this.instance).getType();
        }

        @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
        public ByteString getTypeBytes() {
            return ((SeedingCardStyleProto) this.instance).getTypeBytes();
        }

        @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
        public boolean hasProcess() {
            return ((SeedingCardStyleProto) this.instance).hasProcess();
        }

        public Builder mergeProcess(ProcessInfo processInfo) {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).mergeProcess(processInfo);
            return this;
        }

        public Builder removeImages(int i) {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).removeImages(i);
            return this;
        }

        public Builder removeTexts(int i) {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).removeTexts(i);
            return this;
        }

        public Builder setB(String str) {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).setB(str);
            return this;
        }

        public Builder setB0(String str) {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).setB0(str);
            return this;
        }

        public Builder setB0Bytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).setB0Bytes(byteString);
            return this;
        }

        public Builder setB0Color(int i) {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).setB0Color(i);
            return this;
        }

        public Builder setB1(String str) {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).setB1(str);
            return this;
        }

        public Builder setB1Bytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).setB1Bytes(byteString);
            return this;
        }

        public Builder setB1Color(int i) {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).setB1Color(i);
            return this;
        }

        public Builder setBBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).setBBytes(byteString);
            return this;
        }

        public Builder setBColor(int i) {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).setBColor(i);
            return this;
        }

        public Builder setBgColor(int i) {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).setBgColor(i);
            return this;
        }

        public Builder setC1(String str) {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).setC1(str);
            return this;
        }

        public Builder setC1Bytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).setC1Bytes(byteString);
            return this;
        }

        public Builder setC1Color(int i) {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).setC1Color(i);
            return this;
        }

        public Builder setC2(String str) {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).setC2(str);
            return this;
        }

        public Builder setC2Bytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).setC2Bytes(byteString);
            return this;
        }

        public Builder setC2Color(int i) {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).setC2Color(i);
            return this;
        }

        public Builder setC3(String str) {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).setC3(str);
            return this;
        }

        public Builder setC3Bytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).setC3Bytes(byteString);
            return this;
        }

        public Builder setC3Color(int i) {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).setC3Color(i);
            return this;
        }

        public Builder setCountDownTarget(long j) {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).setCountDownTarget(j);
            return this;
        }

        public Builder setDismissOnce(boolean z) {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).setDismissOnce(z);
            return this;
        }

        public Builder setForceShow(boolean z) {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).setForceShow(z);
            return this;
        }

        public Builder setGroupPriority(int i) {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).setGroupPriority(i);
            return this;
        }

        public Builder setImages(int i, ImagesElement imagesElement) {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).setImages(i, imagesElement);
            return this;
        }

        public Builder setNotifyLevel(int i) {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).setNotifyLevel(i);
            return this;
        }

        public Builder setProcess(ProcessInfo processInfo) {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).setProcess(processInfo);
            return this;
        }

        public Builder setScore(float f) {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).setScore(f);
            return this;
        }

        public Builder setStartText(boolean z) {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).setStartText(z);
            return this;
        }

        public Builder setStep(int i) {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).setStep(i);
            return this;
        }

        public Builder setTexts(int i, TextElement textElement) {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).setTexts(i, textElement);
            return this;
        }

        public Builder setType(String str) {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).setType(str);
            return this;
        }

        public Builder setTypeBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).setTypeBytes(byteString);
            return this;
        }

        private Builder() {
            super(SeedingCardStyleProto.DEFAULT_INSTANCE);
        }

        public Builder addImages(int i, ImagesElement imagesElement) {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).addImages(i, imagesElement);
            return this;
        }

        public Builder addTexts(int i, TextElement textElement) {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).addTexts(i, textElement);
            return this;
        }

        public Builder setImages(int i, ImagesElement.Builder builder) {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).setImages(i, builder.build());
            return this;
        }

        public Builder setProcess(ProcessInfo.Builder builder) {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).setProcess(builder.build());
            return this;
        }

        public Builder setTexts(int i, TextElement.Builder builder) {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).setTexts(i, builder.build());
            return this;
        }

        public Builder addImages(ImagesElement.Builder builder) {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).addImages(builder.build());
            return this;
        }

        public Builder addTexts(TextElement.Builder builder) {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).addTexts(builder.build());
            return this;
        }

        public Builder addImages(int i, ImagesElement.Builder builder) {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).addImages(i, builder.build());
            return this;
        }

        public Builder addTexts(int i, TextElement.Builder builder) {
            copyOnWrite();
            ((SeedingCardStyleProto) this.instance).addTexts(i, builder.build());
            return this;
        }
    }

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    static {
        SeedingCardStyleProto seedingCardStyleProto = new SeedingCardStyleProto();
        DEFAULT_INSTANCE = seedingCardStyleProto;
        GeneratedMessageLite.registerDefaultInstance(SeedingCardStyleProto.class, seedingCardStyleProto);
    }

    private SeedingCardStyleProto() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllImages(Iterable<? extends ImagesElement> iterable) {
        ensureImagesIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.images_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllTexts(Iterable<? extends TextElement> iterable) {
        ensureTextsIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.texts_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addImages(ImagesElement imagesElement) {
        imagesElement.getClass();
        ensureImagesIsMutable();
        this.images_.add(imagesElement);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addTexts(TextElement textElement) {
        textElement.getClass();
        ensureTextsIsMutable();
        this.texts_.add(textElement);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearB() {
        this.b_ = getDefaultInstance().getB();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearB0() {
        this.b0_ = getDefaultInstance().getB0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearB0Color() {
        this.b0Color_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearB1() {
        this.b1_ = getDefaultInstance().getB1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearB1Color() {
        this.b1Color_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBColor() {
        this.bColor_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBgColor() {
        this.bgColor_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearC1() {
        this.c1_ = getDefaultInstance().getC1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearC1Color() {
        this.c1Color_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearC2() {
        this.c2_ = getDefaultInstance().getC2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearC2Color() {
        this.c2Color_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearC3() {
        this.c3_ = getDefaultInstance().getC3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearC3Color() {
        this.c3Color_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCountDownTarget() {
        this.countDownTarget_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDismissOnce() {
        this.dismissOnce_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearForceShow() {
        this.forceShow_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearGroupPriority() {
        this.groupPriority_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearImages() {
        this.images_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNotifyLevel() {
        this.notifyLevel_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearProcess() {
        this.process_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearScore() {
        this.score_ = 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStartText() {
        this.startText_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStep() {
        this.step_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTexts() {
        this.texts_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearType() {
        this.type_ = getDefaultInstance().getType();
    }

    private void ensureImagesIsMutable() {
        Internal.ProtobufList<ImagesElement> protobufList = this.images_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.images_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    private void ensureTextsIsMutable() {
        Internal.ProtobufList<TextElement> protobufList = this.texts_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.texts_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static SeedingCardStyleProto getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeProcess(ProcessInfo processInfo) {
        processInfo.getClass();
        ProcessInfo processInfo2 = this.process_;
        if (processInfo2 == null || processInfo2 == ProcessInfo.getDefaultInstance()) {
            this.process_ = processInfo;
        } else {
            this.process_ = ProcessInfo.newBuilder(this.process_).mergeFrom((ProcessInfo.Builder) processInfo).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static SeedingCardStyleProto parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (SeedingCardStyleProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static SeedingCardStyleProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (SeedingCardStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<SeedingCardStyleProto> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeImages(int i) {
        ensureImagesIsMutable();
        this.images_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeTexts(int i) {
        ensureTextsIsMutable();
        this.texts_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setB(String str) {
        str.getClass();
        this.b_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setB0(String str) {
        str.getClass();
        this.b0_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setB0Bytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.b0_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setB0Color(int i) {
        this.b0Color_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setB1(String str) {
        str.getClass();
        this.b1_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setB1Bytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.b1_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setB1Color(int i) {
        this.b1Color_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.b_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBColor(int i) {
        this.bColor_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBgColor(int i) {
        this.bgColor_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setC1(String str) {
        str.getClass();
        this.c1_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setC1Bytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.c1_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setC1Color(int i) {
        this.c1Color_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setC2(String str) {
        str.getClass();
        this.c2_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setC2Bytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.c2_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setC2Color(int i) {
        this.c2Color_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setC3(String str) {
        str.getClass();
        this.c3_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setC3Bytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.c3_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setC3Color(int i) {
        this.c3Color_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCountDownTarget(long j) {
        this.countDownTarget_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDismissOnce(boolean z) {
        this.dismissOnce_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setForceShow(boolean z) {
        this.forceShow_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGroupPriority(int i) {
        this.groupPriority_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setImages(int i, ImagesElement imagesElement) {
        imagesElement.getClass();
        ensureImagesIsMutable();
        this.images_.set(i, imagesElement);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNotifyLevel(int i) {
        this.notifyLevel_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProcess(ProcessInfo processInfo) {
        processInfo.getClass();
        this.process_ = processInfo;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScore(float f) {
        this.score_ = f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStartText(boolean z) {
        this.startText_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStep(int i) {
        this.step_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTexts(int i, TextElement textElement) {
        textElement.getClass();
        ensureTextsIsMutable();
        this.texts_.set(i, textElement);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setType(String str) {
        str.getClass();
        this.type_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTypeBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.type_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (a.a[methodToInvoke.ordinal()]) {
            case 1:
                return new SeedingCardStyleProto();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0019\u0000\u0001\u0001f\u0019\u0000\u0002\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004\u0004\u0005\u0004\u0006\u0004\u0007\u0004\b\u0004\tȈ\n\u0004\u000bȈ\f\u0004\rȈ\u000eဉ\u0000\u000f\u0002\u0010\u0007\u0011\u000b_\u0007`\u000ba\u0001b\u0007c\u0004dȈe\u001bf\u001b", new Object[]{"bitField0_", "c1_", "c2_", "c3_", "bgColor_", "b1Color_", "c1Color_", "c2Color_", "c3Color_", "b_", "bColor_", "b0_", "b0Color_", "b1_", "process_", "countDownTarget_", "startText_", "step_", "dismissOnce_", "groupPriority_", "score_", "forceShow_", "notifyLevel_", "type_", "texts_", TextElement.class, "images_", ImagesElement.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<SeedingCardStyleProto> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (SeedingCardStyleProto.class) {
                    try {
                        defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                            PARSER = defaultInstanceBasedParser;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return defaultInstanceBasedParser;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
    public String getB() {
        return this.b_;
    }

    @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
    public String getB0() {
        return this.b0_;
    }

    @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
    public ByteString getB0Bytes() {
        return ByteString.copyFromUtf8(this.b0_);
    }

    @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
    public int getB0Color() {
        return this.b0Color_;
    }

    @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
    public String getB1() {
        return this.b1_;
    }

    @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
    public ByteString getB1Bytes() {
        return ByteString.copyFromUtf8(this.b1_);
    }

    @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
    public int getB1Color() {
        return this.b1Color_;
    }

    @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
    public ByteString getBBytes() {
        return ByteString.copyFromUtf8(this.b_);
    }

    @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
    public int getBColor() {
        return this.bColor_;
    }

    @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
    public int getBgColor() {
        return this.bgColor_;
    }

    @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
    public String getC1() {
        return this.c1_;
    }

    @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
    public ByteString getC1Bytes() {
        return ByteString.copyFromUtf8(this.c1_);
    }

    @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
    public int getC1Color() {
        return this.c1Color_;
    }

    @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
    public String getC2() {
        return this.c2_;
    }

    @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
    public ByteString getC2Bytes() {
        return ByteString.copyFromUtf8(this.c2_);
    }

    @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
    public int getC2Color() {
        return this.c2Color_;
    }

    @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
    public String getC3() {
        return this.c3_;
    }

    @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
    public ByteString getC3Bytes() {
        return ByteString.copyFromUtf8(this.c3_);
    }

    @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
    public int getC3Color() {
        return this.c3Color_;
    }

    @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
    public long getCountDownTarget() {
        return this.countDownTarget_;
    }

    @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
    public boolean getDismissOnce() {
        return this.dismissOnce_;
    }

    @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
    public boolean getForceShow() {
        return this.forceShow_;
    }

    @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
    public int getGroupPriority() {
        return this.groupPriority_;
    }

    @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
    public ImagesElement getImages(int i) {
        return this.images_.get(i);
    }

    @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
    public int getImagesCount() {
        return this.images_.size();
    }

    @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
    public List<ImagesElement> getImagesList() {
        return this.images_;
    }

    public ImagesElementOrBuilder getImagesOrBuilder(int i) {
        return this.images_.get(i);
    }

    public List<? extends ImagesElementOrBuilder> getImagesOrBuilderList() {
        return this.images_;
    }

    @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
    public int getNotifyLevel() {
        return this.notifyLevel_;
    }

    @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
    public ProcessInfo getProcess() {
        ProcessInfo processInfo = this.process_;
        return processInfo == null ? ProcessInfo.getDefaultInstance() : processInfo;
    }

    @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
    public float getScore() {
        return this.score_;
    }

    @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
    public boolean getStartText() {
        return this.startText_;
    }

    @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
    public int getStep() {
        return this.step_;
    }

    @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
    public TextElement getTexts(int i) {
        return this.texts_.get(i);
    }

    @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
    public int getTextsCount() {
        return this.texts_.size();
    }

    @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
    public List<TextElement> getTextsList() {
        return this.texts_;
    }

    public TextElementOrBuilder getTextsOrBuilder(int i) {
        return this.texts_.get(i);
    }

    public List<? extends TextElementOrBuilder> getTextsOrBuilderList() {
        return this.texts_;
    }

    @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
    public String getType() {
        return this.type_;
    }

    @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
    public ByteString getTypeBytes() {
        return ByteString.copyFromUtf8(this.type_);
    }

    @Override // com.heytap.health.ntf.proto.SeedingCardStyleProtoOrBuilder
    public boolean hasProcess() {
        return (this.bitField0_ & 1) != 0;
    }

    public static Builder newBuilder(SeedingCardStyleProto seedingCardStyleProto) {
        return DEFAULT_INSTANCE.createBuilder(seedingCardStyleProto);
    }

    public static SeedingCardStyleProto parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (SeedingCardStyleProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static SeedingCardStyleProto parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (SeedingCardStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static SeedingCardStyleProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (SeedingCardStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addImages(int i, ImagesElement imagesElement) {
        imagesElement.getClass();
        ensureImagesIsMutable();
        this.images_.add(i, imagesElement);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addTexts(int i, TextElement textElement) {
        textElement.getClass();
        ensureTextsIsMutable();
        this.texts_.add(i, textElement);
    }

    public static SeedingCardStyleProto parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (SeedingCardStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static SeedingCardStyleProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (SeedingCardStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static SeedingCardStyleProto parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (SeedingCardStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static SeedingCardStyleProto parseFrom(InputStream inputStream) throws IOException {
        return (SeedingCardStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static SeedingCardStyleProto parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (SeedingCardStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static SeedingCardStyleProto parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (SeedingCardStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static SeedingCardStyleProto parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (SeedingCardStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
