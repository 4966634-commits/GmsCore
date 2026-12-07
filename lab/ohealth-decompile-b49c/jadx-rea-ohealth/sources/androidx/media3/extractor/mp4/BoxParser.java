package androidx.media3.extractor.mp4;

import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.media3.common.C;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.CodecSpecificDataUtil;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.container.MdtaMetadataEntry;
import androidx.media3.container.Mp4AlternateGroupData;
import androidx.media3.container.Mp4Box;
import androidx.media3.container.Mp4LocationData;
import androidx.media3.container.Mp4TimestampData;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.Ac3Util;
import androidx.media3.extractor.Ac4Util;
import androidx.media3.extractor.AvcConfig;
import androidx.media3.extractor.DolbyVisionConfig;
import androidx.media3.extractor.ExtractorUtil;
import androidx.media3.extractor.GaplessInfoHolder;
import androidx.media3.extractor.HevcConfig;
import androidx.media3.extractor.OpusUtil;
import androidx.media3.extractor.VorbisUtil;
import androidx.media3.extractor.mp4.FixedSampleSizeRechunker;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.Ints;
import com.oplus.aiunit.vision.f98;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

@UnstableApi
/* loaded from: classes5.dex */
public final class BoxParser {
    private static final int MAX_GAPLESS_TRIM_SIZE_SAMPLES = 4;
    private static final int SAMPLE_RATE_AMR_NB = 8000;
    private static final int SAMPLE_RATE_AMR_WB = 16000;
    private static final String TAG = "BoxParsers";
    private static final int TYPE_clcp = 1668047728;
    private static final int TYPE_mdta = 1835299937;
    private static final int TYPE_meta = 1835365473;
    private static final int TYPE_nclc = 1852009571;
    private static final int TYPE_nclx = 1852009592;
    private static final int TYPE_sbtl = 1935832172;
    private static final int TYPE_soun = 1936684398;
    private static final int TYPE_subt = 1937072756;
    private static final int TYPE_text = 1952807028;
    private static final int TYPE_vide = 1986618469;
    private static final byte[] opusMagic = Util.getUtf8Bytes("OpusHead");

    public static final class BtrtData {
        private final long avgBitrate;
        private final long maxBitrate;

        public BtrtData(long j, long j2) {
            this.avgBitrate = j;
            this.maxBitrate = j2;
        }
    }

    public static final class ChunkIterator {
        private final ParsableByteArray chunkOffsets;
        private final boolean chunkOffsetsAreLongs;
        public int index;
        public final int length;
        private int nextSamplesPerChunkChangeIndex;
        public int numSamples;
        public long offset;
        private int remainingSamplesPerChunkChanges;
        private final ParsableByteArray stsc;

        public ChunkIterator(ParsableByteArray parsableByteArray, ParsableByteArray parsableByteArray2, boolean z) throws ParserException {
            this.stsc = parsableByteArray;
            this.chunkOffsets = parsableByteArray2;
            this.chunkOffsetsAreLongs = z;
            parsableByteArray2.setPosition(12);
            this.length = parsableByteArray2.readUnsignedIntToInt();
            parsableByteArray.setPosition(12);
            this.remainingSamplesPerChunkChanges = parsableByteArray.readUnsignedIntToInt();
            ExtractorUtil.checkContainerInput(parsableByteArray.readInt() == 1, "first_chunk must be 1");
            this.index = -1;
        }

        public boolean moveNext() {
            int i = this.index + 1;
            this.index = i;
            if (i == this.length) {
                return false;
            }
            this.offset = this.chunkOffsetsAreLongs ? this.chunkOffsets.readUnsignedLongToLong() : this.chunkOffsets.readUnsignedInt();
            if (this.index == this.nextSamplesPerChunkChangeIndex) {
                this.numSamples = this.stsc.readUnsignedIntToInt();
                this.stsc.skipBytes(4);
                int i2 = this.remainingSamplesPerChunkChanges - 1;
                this.remainingSamplesPerChunkChanges = i2;
                this.nextSamplesPerChunkChangeIndex = i2 > 0 ? this.stsc.readUnsignedIntToInt() - 1 : -1;
            }
            return true;
        }
    }

    public static final class EsdsData {
        private final long bitrate;
        private final byte[] initializationData;
        private final String mimeType;
        private final long peakBitrate;

        public EsdsData(String str, byte[] bArr, long j, long j2) {
            this.mimeType = str;
            this.initializationData = bArr;
            this.bitrate = j;
            this.peakBitrate = j2;
        }
    }

    public static final class EyesData {
        private final StriData striData;

        public EyesData(StriData striData) {
            this.striData = striData;
        }
    }

    public static final class MdhdData {

        @Nullable
        private final String language;
        private final long mediaDurationUs;
        private final long timescale;

        public MdhdData(long j, long j2, @Nullable String str) {
            this.timescale = j;
            this.mediaDurationUs = j2;
            this.language = str;
        }
    }

    public interface SampleSizeBox {
        int getFixedSampleSize();

        int getSampleCount();

        int readNextSampleSize();
    }

    public static final class StriData {
        private final boolean eyeViewsReversed;
        private final boolean hasLeftEyeView;
        private final boolean hasRightEyeView;

        public StriData(boolean z, boolean z2, boolean z3) {
            this.hasLeftEyeView = z;
            this.hasRightEyeView = z2;
            this.eyeViewsReversed = z3;
        }
    }

    public static final class StsdData {
        public static final int STSD_HEADER_SIZE = 8;

        @Nullable
        public Format format;
        public int nalUnitLengthFieldLength;
        public int requiredSampleTransformation = 0;
        public final TrackEncryptionBox[] trackEncryptionBoxes;

        public StsdData(int i) {
            this.trackEncryptionBoxes = new TrackEncryptionBox[i];
        }
    }

    public static final class StszSampleSizeBox implements SampleSizeBox {
        private final ParsableByteArray data;
        private final int fixedSampleSize;
        private final int sampleCount;

        public StszSampleSizeBox(Mp4Box.LeafBox leafBox, Format format) {
            ParsableByteArray parsableByteArray = leafBox.data;
            this.data = parsableByteArray;
            parsableByteArray.setPosition(12);
            int unsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
            if (MimeTypes.AUDIO_RAW.equals(format.sampleMimeType)) {
                int pcmFrameSize = Util.getPcmFrameSize(format.pcmEncoding, format.channelCount);
                if (unsignedIntToInt == 0 || unsignedIntToInt % pcmFrameSize != 0) {
                    Log.w(BoxParser.TAG, "Audio sample size mismatch. stsd sample size: " + pcmFrameSize + ", stsz sample size: " + unsignedIntToInt);
                    unsignedIntToInt = pcmFrameSize;
                }
            }
            this.fixedSampleSize = unsignedIntToInt == 0 ? -1 : unsignedIntToInt;
            this.sampleCount = parsableByteArray.readUnsignedIntToInt();
        }

        @Override // androidx.media3.extractor.mp4.BoxParser.SampleSizeBox
        public int getFixedSampleSize() {
            return this.fixedSampleSize;
        }

        @Override // androidx.media3.extractor.mp4.BoxParser.SampleSizeBox
        public int getSampleCount() {
            return this.sampleCount;
        }

        @Override // androidx.media3.extractor.mp4.BoxParser.SampleSizeBox
        public int readNextSampleSize() {
            int i = this.fixedSampleSize;
            return i == -1 ? this.data.readUnsignedIntToInt() : i;
        }
    }

    public static final class Stz2SampleSizeBox implements SampleSizeBox {
        private int currentByte;
        private final ParsableByteArray data;
        private final int fieldSize;
        private final int sampleCount;
        private int sampleIndex;

        public Stz2SampleSizeBox(Mp4Box.LeafBox leafBox) {
            ParsableByteArray parsableByteArray = leafBox.data;
            this.data = parsableByteArray;
            parsableByteArray.setPosition(12);
            this.fieldSize = parsableByteArray.readUnsignedIntToInt() & 255;
            this.sampleCount = parsableByteArray.readUnsignedIntToInt();
        }

        @Override // androidx.media3.extractor.mp4.BoxParser.SampleSizeBox
        public int getFixedSampleSize() {
            return -1;
        }

        @Override // androidx.media3.extractor.mp4.BoxParser.SampleSizeBox
        public int getSampleCount() {
            return this.sampleCount;
        }

        @Override // androidx.media3.extractor.mp4.BoxParser.SampleSizeBox
        public int readNextSampleSize() {
            int i = this.fieldSize;
            if (i == 8) {
                return this.data.readUnsignedByte();
            }
            if (i == 16) {
                return this.data.readUnsignedShort();
            }
            int i2 = this.sampleIndex;
            this.sampleIndex = i2 + 1;
            if (i2 % 2 != 0) {
                return this.currentByte & 15;
            }
            int unsignedByte = this.data.readUnsignedByte();
            this.currentByte = unsignedByte;
            return (unsignedByte & 240) >> 4;
        }
    }

    public static final class TkhdData {
        private final int alternateGroup;
        private final long duration;
        private final int id;
        private final int rotationDegrees;

        public TkhdData(int i, long j, int i2, int i3) {
            this.id = i;
            this.duration = j;
            this.alternateGroup = i2;
            this.rotationDegrees = i3;
        }
    }

    public static final class VexuData {

        @Nullable
        private final EyesData eyesData;

        public VexuData(EyesData eyesData) {
            this.eyesData = eyesData;
        }

        public boolean hasBothEyeViews() {
            EyesData eyesData = this.eyesData;
            return eyesData != null && eyesData.striData.hasLeftEyeView && this.eyesData.striData.hasRightEyeView;
        }
    }

    private BoxParser() {
    }

    private static ByteBuffer allocateHdrStaticInfo() {
        return ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
    }

    private static boolean canApplyEditWithGaplessInfo(long[] jArr, long j, long j2, long j3) {
        int length = jArr.length - 1;
        return jArr[0] <= j2 && j2 < jArr[Util.constrainValue(4, 0, length)] && jArr[Util.constrainValue(jArr.length - 4, 0, length)] < j3 && j3 <= j;
    }

    private static int findBoxPosition(ParsableByteArray parsableByteArray, int i, int i2, int i3) throws ParserException {
        int position = parsableByteArray.getPosition();
        ExtractorUtil.checkContainerInput(position >= i2, null);
        while (position - i2 < i3) {
            parsableByteArray.setPosition(position);
            int i4 = parsableByteArray.readInt();
            ExtractorUtil.checkContainerInput(i4 > 0, "childAtomSize must be positive");
            if (parsableByteArray.readInt() == i) {
                return position;
            }
            position += i4;
        }
        return -1;
    }

    @Nullable
    private static String getLanguageFromCode(int i) {
        char[] cArr = {(char) (((i >> 10) & 31) + 96), (char) (((i >> 5) & 31) + 96), (char) ((i & 31) + 96)};
        for (int i2 = 0; i2 < 3; i2++) {
            char c = cArr[i2];
            if (c < 'a' || c > 'z') {
                return null;
            }
        }
        return new String(cArr);
    }

    private static int getTrackTypeForHdlr(int i) {
        if (i == TYPE_soun) {
            return 1;
        }
        if (i == TYPE_vide) {
            return 2;
        }
        if (i == TYPE_text || i == TYPE_sbtl || i == TYPE_subt || i == TYPE_clcp) {
            return 3;
        }
        return i == 1835365473 ? 5 : -1;
    }

    public static void maybeSkipRemainingMetaBoxHeaderBytes(ParsableByteArray parsableByteArray) {
        int position = parsableByteArray.getPosition();
        parsableByteArray.skipBytes(4);
        if (parsableByteArray.readInt() != 1751411826) {
            position += 4;
        }
        parsableByteArray.setPosition(position);
    }

    private static ColorInfo parseApvc(ParsableByteArray parsableByteArray) {
        ColorInfo.Builder builder = new ColorInfo.Builder();
        ParsableBitArray parsableBitArray = new ParsableBitArray(parsableByteArray.getData());
        parsableBitArray.setPosition(parsableByteArray.getPosition() * 8);
        parsableBitArray.skipBytes(1);
        int bits = parsableBitArray.readBits(8);
        for (int i = 0; i < bits; i++) {
            parsableBitArray.skipBytes(1);
            int bits2 = parsableBitArray.readBits(8);
            for (int i2 = 0; i2 < bits2; i2++) {
                parsableBitArray.skipBits(6);
                boolean bit = parsableBitArray.readBit();
                parsableBitArray.skipBit();
                parsableBitArray.skipBytes(11);
                parsableBitArray.skipBits(4);
                int bits3 = parsableBitArray.readBits(4) + 8;
                builder.setLumaBitdepth(bits3);
                builder.setChromaBitdepth(bits3);
                parsableBitArray.skipBytes(1);
                if (bit) {
                    int bits4 = parsableBitArray.readBits(8);
                    int bits5 = parsableBitArray.readBits(8);
                    parsableBitArray.skipBytes(1);
                    builder.setColorSpace(ColorInfo.isoColorPrimariesToColorSpace(bits4)).setColorRange(parsableBitArray.readBit() ? 1 : 2).setColorTransfer(ColorInfo.isoTransferCharacteristicsToColorTransfer(bits5));
                }
            }
        }
        return builder.build();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0160  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void parseAudioSampleEntry(ParsableByteArray parsableByteArray, int i, int i2, int i3, int i4, @Nullable String str, boolean z, @Nullable DrmInitData drmInitData, StsdData stsdData, int i5) throws ParserException {
        int unsignedShort;
        int i6;
        int i7;
        int unsignedShort2;
        int unsignedFixedPoint1616;
        int i8;
        int i9;
        String str2;
        String str3;
        int i10;
        int iIntValue = i;
        int i11 = i3;
        DrmInitData drmInitDataCopyWithSchemeType = drmInitData;
        parsableByteArray.setPosition(i2 + 16);
        if (z) {
            unsignedShort = parsableByteArray.readUnsignedShort();
            parsableByteArray.skipBytes(6);
        } else {
            parsableByteArray.skipBytes(8);
            unsignedShort = 0;
        }
        if (unsignedShort == 0 || unsignedShort == 1) {
            i6 = 2;
            i7 = 4;
            unsignedShort2 = parsableByteArray.readUnsignedShort();
            parsableByteArray.skipBytes(6);
            unsignedFixedPoint1616 = parsableByteArray.readUnsignedFixedPoint1616();
            parsableByteArray.setPosition(parsableByteArray.getPosition() - 4);
            i8 = parsableByteArray.readInt();
            if (unsignedShort == 1) {
                parsableByteArray.skipBytes(16);
            }
            i9 = -1;
        } else {
            if (unsignedShort != 2) {
                return;
            }
            parsableByteArray.skipBytes(16);
            i6 = 2;
            unsignedFixedPoint1616 = (int) Math.round(parsableByteArray.readDouble());
            int unsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
            parsableByteArray.skipBytes(4);
            int unsignedIntToInt2 = parsableByteArray.readUnsignedIntToInt();
            int unsignedIntToInt3 = parsableByteArray.readUnsignedIntToInt();
            boolean z2 = (unsignedIntToInt3 & 1) != 0;
            boolean z3 = (unsignedIntToInt3 & 2) != 0;
            i7 = 4;
            if (z2) {
                if (unsignedIntToInt2 == 32) {
                    i9 = 4;
                }
                parsableByteArray.skipBytes(8);
                unsignedShort2 = unsignedIntToInt;
                i8 = 0;
            } else {
                i9 = unsignedIntToInt2 == 8 ? 3 : unsignedIntToInt2 == 16 ? z3 ? 268435456 : 2 : unsignedIntToInt2 == 24 ? z3 ? C.ENCODING_PCM_24BIT_BIG_ENDIAN : 21 : unsignedIntToInt2 == 32 ? z3 ? C.ENCODING_PCM_32BIT_BIG_ENDIAN : 22 : -1;
                parsableByteArray.skipBytes(8);
                unsignedShort2 = unsignedIntToInt;
                i8 = 0;
            }
        }
        if (iIntValue == 1767992678) {
            unsignedFixedPoint1616 = -1;
            unsignedShort2 = -1;
        } else {
            if (iIntValue != 1935764850) {
                unsignedFixedPoint1616 = iIntValue == 1935767394 ? 16000 : 8000;
            }
            unsignedShort2 = 1;
        }
        int position = parsableByteArray.getPosition();
        if (iIntValue == 1701733217) {
            Pair<Integer, TrackEncryptionBox> sampleEntryEncryptionData = parseSampleEntryEncryptionData(parsableByteArray, i2, i11);
            if (sampleEntryEncryptionData != null) {
                iIntValue = ((Integer) sampleEntryEncryptionData.first).intValue();
                drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType == null ? null : drmInitDataCopyWithSchemeType.copyWithSchemeType(((TrackEncryptionBox) sampleEntryEncryptionData.second).schemeType);
                stsdData.trackEncryptionBoxes[i5] = (TrackEncryptionBox) sampleEntryEncryptionData.second;
            }
            parsableByteArray.setPosition(position);
        }
        String str4 = MimeTypes.AUDIO_MPEGH_MHM1;
        if (iIntValue == 1633889587) {
            str2 = MimeTypes.AUDIO_AC3;
        } else if (iIntValue == 1700998451) {
            str2 = MimeTypes.AUDIO_E_AC3;
        } else if (iIntValue == 1633889588) {
            str2 = MimeTypes.AUDIO_AC4;
        } else if (iIntValue == 1685353315) {
            str2 = MimeTypes.AUDIO_DTS;
        } else if (iIntValue == 1685353320 || iIntValue == 1685353324) {
            str2 = MimeTypes.AUDIO_DTS_HD;
        } else if (iIntValue == 1685353317) {
            str2 = MimeTypes.AUDIO_DTS_EXPRESS;
        } else if (iIntValue == 1685353336) {
            str2 = MimeTypes.AUDIO_DTS_X;
        } else if (iIntValue == 1935764850) {
            str2 = MimeTypes.AUDIO_AMR_NB;
        } else if (iIntValue == 1935767394) {
            str2 = MimeTypes.AUDIO_AMR_WB;
        } else if (iIntValue != 1936684916) {
            if (iIntValue == 1953984371) {
                str2 = MimeTypes.AUDIO_RAW;
                i9 = 268435456;
            } else if (iIntValue != 1819304813) {
                str2 = (iIntValue == 778924082 || iIntValue == 778924083) ? MimeTypes.AUDIO_MPEG : iIntValue == 1835557169 ? MimeTypes.AUDIO_MPEGH_MHA1 : iIntValue == 1835560241 ? MimeTypes.AUDIO_MPEGH_MHM1 : iIntValue == 1634492771 ? MimeTypes.AUDIO_ALAC : iIntValue == 1634492791 ? MimeTypes.AUDIO_ALAW : iIntValue == 1970037111 ? MimeTypes.AUDIO_MLAW : iIntValue == 1332770163 ? MimeTypes.AUDIO_OPUS : iIntValue == 1716281667 ? MimeTypes.AUDIO_FLAC : iIntValue == 1835823201 ? MimeTypes.AUDIO_TRUEHD : iIntValue == 1767992678 ? MimeTypes.AUDIO_IAMF : null;
            } else if (i9 == -1) {
                str2 = MimeTypes.AUDIO_RAW;
                i9 = i6;
            } else {
                str2 = MimeTypes.AUDIO_RAW;
            }
        }
        String str5 = null;
        List<byte[]> listOf = null;
        EsdsData esdsFromParent = null;
        BtrtData btrtFromParent = null;
        while (position - i2 < i11) {
            parsableByteArray.setPosition(position);
            int i12 = parsableByteArray.readInt();
            int i13 = i9;
            ExtractorUtil.checkContainerInput(i12 > 0, "childAtomSize must be positive");
            int i14 = parsableByteArray.readInt();
            if (i14 == 1835557187) {
                parsableByteArray.setPosition(position + 8);
                parsableByteArray.skipBytes(1);
                int unsignedByte = parsableByteArray.readUnsignedByte();
                parsableByteArray.skipBytes(1);
                String str6 = Objects.equals(str2, str4) ? String.format("mhm1.%02X", Integer.valueOf(unsignedByte)) : String.format("mha1.%02X", Integer.valueOf(unsignedByte));
                int unsignedShort3 = parsableByteArray.readUnsignedShort();
                byte[] bArr = new byte[unsignedShort3];
                parsableByteArray.readBytes(bArr, 0, unsignedShort3);
                listOf = listOf == null ? ImmutableList.of(bArr) : ImmutableList.of(bArr, listOf.get(0));
                str5 = str6;
            } else {
                if (i14 == 1835557200) {
                    parsableByteArray.setPosition(position + 8);
                    int unsignedByte2 = parsableByteArray.readUnsignedByte();
                    if (unsignedByte2 > 0) {
                        byte[] bArr2 = new byte[unsignedByte2];
                        str3 = str4;
                        parsableByteArray.readBytes(bArr2, 0, unsignedByte2);
                        listOf = listOf == null ? ImmutableList.of(bArr2) : ImmutableList.of(listOf.get(0), bArr2);
                    }
                } else {
                    str3 = str4;
                    if (i14 == 1702061171 || (z && i14 == 2002876005)) {
                        i10 = i7;
                        int iFindBoxPosition = i14 == 1702061171 ? position : findBoxPosition(parsableByteArray, Mp4Box.TYPE_esds, position, i12);
                        if (iFindBoxPosition != -1) {
                            esdsFromParent = parseEsdsFromParent(parsableByteArray, iFindBoxPosition);
                            str2 = esdsFromParent.mimeType;
                            byte[] bArr3 = esdsFromParent.initializationData;
                            if (bArr3 != null) {
                                if (MimeTypes.AUDIO_VORBIS.equals(str2)) {
                                    listOf = VorbisUtil.parseVorbisCsdFromEsdsInitializationData(bArr3);
                                } else {
                                    if (MimeTypes.AUDIO_AAC.equals(str2)) {
                                        AacUtil.Config audioSpecificConfig = AacUtil.parseAudioSpecificConfig(bArr3);
                                        int i15 = audioSpecificConfig.sampleRateHz;
                                        int i16 = audioSpecificConfig.channelCount;
                                        str5 = audioSpecificConfig.codecs;
                                        unsignedFixedPoint1616 = i15;
                                        unsignedShort2 = i16;
                                    }
                                    listOf = ImmutableList.of(bArr3);
                                }
                            }
                        }
                    } else if (i14 == 1651798644) {
                        btrtFromParent = parseBtrtFromParent(parsableByteArray, position);
                    } else {
                        if (i14 == 1684103987) {
                            parsableByteArray.setPosition(position + 8);
                            stsdData.format = Ac3Util.parseAc3AnnexFFormat(parsableByteArray, Integer.toString(i4), str, drmInitDataCopyWithSchemeType);
                        } else if (i14 == 1684366131) {
                            parsableByteArray.setPosition(position + 8);
                            stsdData.format = Ac3Util.parseEAc3AnnexFFormat(parsableByteArray, Integer.toString(i4), str, drmInitDataCopyWithSchemeType);
                        } else if (i14 == 1684103988) {
                            parsableByteArray.setPosition(position + 8);
                            stsdData.format = Ac4Util.parseAc4AnnexEFormat(parsableByteArray, Integer.toString(i4), str, drmInitDataCopyWithSchemeType);
                        } else if (i14 == 1684892784) {
                            if (i8 <= 0) {
                                throw ParserException.createForMalformedContainer("Invalid sample rate for Dolby TrueHD MLP stream: " + i8, null);
                            }
                            unsignedFixedPoint1616 = i8;
                            i10 = i7;
                            unsignedShort2 = i6;
                        } else if (i14 == 1684305011 || i14 == 1969517683) {
                            i10 = i7;
                            stsdData.format = new Format.Builder().setId(i4).setSampleMimeType(str2).setChannelCount(unsignedShort2).setSampleRate(unsignedFixedPoint1616).setDrmInitData(drmInitDataCopyWithSchemeType).setLanguage(str).build();
                        } else if (i14 == 1682927731) {
                            int i17 = i12 - 8;
                            byte[] bArr4 = opusMagic;
                            byte[] bArrCopyOf = Arrays.copyOf(bArr4, bArr4.length + i17);
                            parsableByteArray.setPosition(position + 8);
                            parsableByteArray.readBytes(bArrCopyOf, bArr4.length, i17);
                            listOf = OpusUtil.buildInitializationData(bArrCopyOf);
                        } else if (i14 == 1684425825) {
                            byte[] bArr5 = new byte[i12 - 8];
                            bArr5[0] = 102;
                            bArr5[1] = 76;
                            bArr5[i6] = 97;
                            bArr5[3] = 67;
                            parsableByteArray.setPosition(position + 12);
                            i10 = i7;
                            parsableByteArray.readBytes(bArr5, i10, i12 - 12);
                            listOf = ImmutableList.of(bArr5);
                        } else {
                            i10 = i7;
                            if (i14 == 1634492771) {
                                int i18 = i12 - 12;
                                byte[] bArr6 = new byte[i18];
                                parsableByteArray.setPosition(position + 12);
                                parsableByteArray.readBytes(bArr6, 0, i18);
                                Pair<Integer, Integer> alacAudioSpecificConfig = CodecSpecificDataUtil.parseAlacAudioSpecificConfig(bArr6);
                                int iIntValue2 = ((Integer) alacAudioSpecificConfig.first).intValue();
                                int iIntValue3 = ((Integer) alacAudioSpecificConfig.second).intValue();
                                listOf = ImmutableList.of(bArr6);
                                unsignedFixedPoint1616 = iIntValue2;
                                unsignedShort2 = iIntValue3;
                            } else if (i14 == 1767990114) {
                                parsableByteArray.setPosition(position + 9);
                                int unsignedLeb128ToInt = parsableByteArray.readUnsignedLeb128ToInt();
                                byte[] bArr7 = new byte[unsignedLeb128ToInt];
                                parsableByteArray.readBytes(bArr7, 0, unsignedLeb128ToInt);
                                listOf = ImmutableList.of(bArr7);
                            }
                        }
                        i10 = i7;
                    }
                    position += i12;
                    i11 = i3;
                    i7 = i10;
                    i9 = i13;
                    str4 = str3;
                }
                i10 = i7;
                position += i12;
                i11 = i3;
                i7 = i10;
                i9 = i13;
                str4 = str3;
            }
            str3 = str4;
            i10 = i7;
            position += i12;
            i11 = i3;
            i7 = i10;
            i9 = i13;
            str4 = str3;
        }
        int i19 = i9;
        if (stsdData.format != null || str2 == null) {
            return;
        }
        Format.Builder language = new Format.Builder().setId(i4).setSampleMimeType(str2).setCodecs(str5).setChannelCount(unsignedShort2).setSampleRate(unsignedFixedPoint1616).setPcmEncoding(i19).setInitializationData(listOf).setDrmInitData(drmInitDataCopyWithSchemeType).setLanguage(str);
        if (esdsFromParent != null) {
            language.setAverageBitrate(Ints.m(esdsFromParent.bitrate)).setPeakBitrate(Ints.m(esdsFromParent.peakBitrate));
        } else if (btrtFromParent != null) {
            language.setAverageBitrate(Ints.m(btrtFromParent.avgBitrate)).setPeakBitrate(Ints.m(btrtFromParent.maxBitrate));
        }
        stsdData.format = language.build();
    }

    private static ColorInfo parseAv1c(ParsableByteArray parsableByteArray) {
        ColorInfo.Builder builder = new ColorInfo.Builder();
        ParsableBitArray parsableBitArray = new ParsableBitArray(parsableByteArray.getData());
        parsableBitArray.setPosition(parsableByteArray.getPosition() * 8);
        parsableBitArray.skipBytes(1);
        int bits = parsableBitArray.readBits(3);
        parsableBitArray.skipBits(6);
        boolean bit = parsableBitArray.readBit();
        boolean bit2 = parsableBitArray.readBit();
        if (bits == 2 && bit) {
            builder.setLumaBitdepth(bit2 ? 12 : 10);
            builder.setChromaBitdepth(bit2 ? 12 : 10);
        } else if (bits <= 2) {
            builder.setLumaBitdepth(bit ? 10 : 8);
            builder.setChromaBitdepth(bit ? 10 : 8);
        }
        parsableBitArray.skipBits(13);
        parsableBitArray.skipBit();
        int bits2 = parsableBitArray.readBits(4);
        if (bits2 != 1) {
            Log.i(TAG, "Unsupported obu_type: " + bits2);
            return builder.build();
        }
        if (parsableBitArray.readBit()) {
            Log.i(TAG, "Unsupported obu_extension_flag");
            return builder.build();
        }
        boolean bit3 = parsableBitArray.readBit();
        parsableBitArray.skipBit();
        if (bit3 && parsableBitArray.readBits(8) > 127) {
            Log.i(TAG, "Excessive obu_size");
            return builder.build();
        }
        int bits3 = parsableBitArray.readBits(3);
        parsableBitArray.skipBit();
        if (parsableBitArray.readBit()) {
            Log.i(TAG, "Unsupported reduced_still_picture_header");
            return builder.build();
        }
        if (parsableBitArray.readBit()) {
            Log.i(TAG, "Unsupported timing_info_present_flag");
            return builder.build();
        }
        if (parsableBitArray.readBit()) {
            Log.i(TAG, "Unsupported initial_display_delay_present_flag");
            return builder.build();
        }
        int bits4 = parsableBitArray.readBits(5);
        boolean z = false;
        for (int i = 0; i <= bits4; i++) {
            parsableBitArray.skipBits(12);
            if (parsableBitArray.readBits(5) > 7) {
                parsableBitArray.skipBit();
            }
        }
        int bits5 = parsableBitArray.readBits(4);
        int bits6 = parsableBitArray.readBits(4);
        parsableBitArray.skipBits(bits5 + 1);
        parsableBitArray.skipBits(bits6 + 1);
        if (parsableBitArray.readBit()) {
            parsableBitArray.skipBits(7);
        }
        parsableBitArray.skipBits(7);
        boolean bit4 = parsableBitArray.readBit();
        if (bit4) {
            parsableBitArray.skipBits(2);
        }
        if ((parsableBitArray.readBit() ? 2 : parsableBitArray.readBits(1)) > 0 && !parsableBitArray.readBit()) {
            parsableBitArray.skipBits(1);
        }
        if (bit4) {
            parsableBitArray.skipBits(3);
        }
        parsableBitArray.skipBits(3);
        boolean bit5 = parsableBitArray.readBit();
        if (bits3 == 2 && bit5) {
            parsableBitArray.skipBit();
        }
        if (bits3 != 1 && parsableBitArray.readBit()) {
            z = true;
        }
        if (parsableBitArray.readBit()) {
            int bits7 = parsableBitArray.readBits(8);
            int bits8 = parsableBitArray.readBits(8);
            builder.setColorSpace(ColorInfo.isoColorPrimariesToColorSpace(bits7)).setColorRange(((z || bits7 != 1 || bits8 != 13 || parsableBitArray.readBits(8) != 0) ? parsableBitArray.readBits(1) : 1) != 1 ? 2 : 1).setColorTransfer(ColorInfo.isoTransferCharacteristicsToColorTransfer(bits8));
        }
        return builder.build();
    }

    private static BtrtData parseBtrtFromParent(ParsableByteArray parsableByteArray, int i) {
        parsableByteArray.setPosition(i + 8);
        parsableByteArray.skipBytes(4);
        return new BtrtData(parsableByteArray.readUnsignedInt(), parsableByteArray.readUnsignedInt());
    }

    @Nullable
    public static Pair<Integer, TrackEncryptionBox> parseCommonEncryptionSinfFromParent(ParsableByteArray parsableByteArray, int i, int i2) throws ParserException {
        int i3 = i + 8;
        int i4 = -1;
        int i5 = 0;
        String string = null;
        Integer numValueOf = null;
        while (i3 - i < i2) {
            parsableByteArray.setPosition(i3);
            int i6 = parsableByteArray.readInt();
            int i7 = parsableByteArray.readInt();
            if (i7 == 1718775137) {
                numValueOf = Integer.valueOf(parsableByteArray.readInt());
            } else if (i7 == 1935894637) {
                parsableByteArray.skipBytes(4);
                string = parsableByteArray.readString(4);
            } else if (i7 == 1935894633) {
                i4 = i3;
                i5 = i6;
            }
            i3 += i6;
        }
        if (!C.CENC_TYPE_cenc.equals(string) && !C.CENC_TYPE_cbc1.equals(string) && !C.CENC_TYPE_cens.equals(string) && !C.CENC_TYPE_cbcs.equals(string)) {
            return null;
        }
        ExtractorUtil.checkContainerInput(numValueOf != null, "frma atom is mandatory");
        ExtractorUtil.checkContainerInput(i4 != -1, "schi atom is mandatory");
        TrackEncryptionBox schiFromParent = parseSchiFromParent(parsableByteArray, i4, i5, string);
        ExtractorUtil.checkContainerInput(schiFromParent != null, "tenc atom is mandatory");
        return Pair.create(numValueOf, (TrackEncryptionBox) Util.castNonNull(schiFromParent));
    }

    @Nullable
    private static Pair<long[], long[]> parseEdts(Mp4Box.ContainerBox containerBox) {
        Mp4Box.LeafBox leafBoxOfType = containerBox.getLeafBoxOfType(Mp4Box.TYPE_elst);
        if (leafBoxOfType == null) {
            return null;
        }
        ParsableByteArray parsableByteArray = leafBoxOfType.data;
        parsableByteArray.setPosition(8);
        int fullBoxVersion = parseFullBoxVersion(parsableByteArray.readInt());
        int unsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
        long[] jArr = new long[unsignedIntToInt];
        long[] jArr2 = new long[unsignedIntToInt];
        for (int i = 0; i < unsignedIntToInt; i++) {
            jArr[i] = fullBoxVersion == 1 ? parsableByteArray.readUnsignedLongToLong() : parsableByteArray.readUnsignedInt();
            jArr2[i] = fullBoxVersion == 1 ? parsableByteArray.readLong() : parsableByteArray.readInt();
            if (parsableByteArray.readShort() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            parsableByteArray.skipBytes(2);
        }
        return Pair.create(jArr, jArr2);
    }

    private static EsdsData parseEsdsFromParent(ParsableByteArray parsableByteArray, int i) {
        parsableByteArray.setPosition(i + 12);
        parsableByteArray.skipBytes(1);
        parseExpandableClassSize(parsableByteArray);
        parsableByteArray.skipBytes(2);
        int unsignedByte = parsableByteArray.readUnsignedByte();
        if ((unsignedByte & 128) != 0) {
            parsableByteArray.skipBytes(2);
        }
        if ((unsignedByte & 64) != 0) {
            parsableByteArray.skipBytes(parsableByteArray.readUnsignedByte());
        }
        if ((unsignedByte & 32) != 0) {
            parsableByteArray.skipBytes(2);
        }
        parsableByteArray.skipBytes(1);
        parseExpandableClassSize(parsableByteArray);
        String mimeTypeFromMp4ObjectType = MimeTypes.getMimeTypeFromMp4ObjectType(parsableByteArray.readUnsignedByte());
        if (MimeTypes.AUDIO_MPEG.equals(mimeTypeFromMp4ObjectType) || MimeTypes.AUDIO_DTS.equals(mimeTypeFromMp4ObjectType) || MimeTypes.AUDIO_DTS_HD.equals(mimeTypeFromMp4ObjectType)) {
            return new EsdsData(mimeTypeFromMp4ObjectType, null, -1L, -1L);
        }
        parsableByteArray.skipBytes(4);
        long unsignedInt = parsableByteArray.readUnsignedInt();
        long unsignedInt2 = parsableByteArray.readUnsignedInt();
        parsableByteArray.skipBytes(1);
        int expandableClassSize = parseExpandableClassSize(parsableByteArray);
        long j = unsignedInt2;
        byte[] bArr = new byte[expandableClassSize];
        parsableByteArray.readBytes(bArr, 0, expandableClassSize);
        if (j <= 0) {
            j = -1;
        }
        return new EsdsData(mimeTypeFromMp4ObjectType, bArr, j, unsignedInt > 0 ? unsignedInt : -1L);
    }

    private static int parseExpandableClassSize(ParsableByteArray parsableByteArray) {
        int unsignedByte = parsableByteArray.readUnsignedByte();
        int i = unsignedByte & 127;
        while ((unsignedByte & 128) == 128) {
            unsignedByte = parsableByteArray.readUnsignedByte();
            i = (i << 7) | (unsignedByte & 127);
        }
        return i;
    }

    public static int parseFullBoxFlags(int i) {
        return i & ViewCompat.MEASURED_SIZE_MASK;
    }

    public static int parseFullBoxVersion(int i) {
        return (i >> 24) & 255;
    }

    private static int parseHdlr(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(16);
        return parsableByteArray.readInt();
    }

    @Nullable
    private static Metadata parseIlst(ParsableByteArray parsableByteArray, int i) {
        parsableByteArray.skipBytes(8);
        ArrayList arrayList = new ArrayList();
        while (parsableByteArray.getPosition() < i) {
            Metadata.Entry ilstElement = MetadataUtil.parseIlstElement(parsableByteArray);
            if (ilstElement != null) {
                arrayList.add(ilstElement);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    private static MdhdData parseMdhd(ParsableByteArray parsableByteArray) {
        long j;
        parsableByteArray.setPosition(8);
        int fullBoxVersion = parseFullBoxVersion(parsableByteArray.readInt());
        parsableByteArray.skipBytes(fullBoxVersion == 0 ? 8 : 16);
        long unsignedInt = parsableByteArray.readUnsignedInt();
        int position = parsableByteArray.getPosition();
        int i = fullBoxVersion == 0 ? 4 : 8;
        int i2 = 0;
        while (true) {
            j = C.TIME_UNSET;
            if (i2 >= i) {
                parsableByteArray.skipBytes(i);
                break;
            }
            if (parsableByteArray.getData()[position + i2] != -1) {
                long unsignedInt2 = fullBoxVersion == 0 ? parsableByteArray.readUnsignedInt() : parsableByteArray.readUnsignedLongToLong();
                if (unsignedInt2 != 0) {
                    long jScaleLargeTimestamp = Util.scaleLargeTimestamp(unsignedInt2, 1000000L, unsignedInt);
                    unsignedInt = unsignedInt;
                    j = jScaleLargeTimestamp;
                }
            } else {
                i2++;
            }
        }
        return new MdhdData(unsignedInt, j, getLanguageFromCode(parsableByteArray.readUnsignedShort()));
    }

    @Nullable
    public static Metadata parseMdtaFromMeta(Mp4Box.ContainerBox containerBox) {
        Mp4Box.LeafBox leafBoxOfType = containerBox.getLeafBoxOfType(Mp4Box.TYPE_hdlr);
        Mp4Box.LeafBox leafBoxOfType2 = containerBox.getLeafBoxOfType(Mp4Box.TYPE_keys);
        Mp4Box.LeafBox leafBoxOfType3 = containerBox.getLeafBoxOfType(Mp4Box.TYPE_ilst);
        if (leafBoxOfType == null || leafBoxOfType2 == null || leafBoxOfType3 == null || parseHdlr(leafBoxOfType.data) != TYPE_mdta) {
            return null;
        }
        ParsableByteArray parsableByteArray = leafBoxOfType2.data;
        parsableByteArray.setPosition(12);
        int i = parsableByteArray.readInt();
        String[] strArr = new String[i];
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = parsableByteArray.readInt();
            parsableByteArray.skipBytes(4);
            strArr[i2] = parsableByteArray.readString(i3 - 8);
        }
        ParsableByteArray parsableByteArray2 = leafBoxOfType3.data;
        parsableByteArray2.setPosition(8);
        ArrayList arrayList = new ArrayList();
        while (parsableByteArray2.bytesLeft() > 8) {
            int position = parsableByteArray2.getPosition();
            int i4 = parsableByteArray2.readInt();
            int i5 = parsableByteArray2.readInt() - 1;
            if (i5 < 0 || i5 >= i) {
                Log.w(TAG, "Skipped metadata with unknown key index: " + i5);
            } else {
                MdtaMetadataEntry mdtaMetadataEntryFromIlst = MetadataUtil.parseMdtaMetadataEntryFromIlst(parsableByteArray2, position + i4, strArr[i5]);
                if (mdtaMetadataEntryFromIlst != null) {
                    arrayList.add(mdtaMetadataEntryFromIlst);
                }
            }
            parsableByteArray2.setPosition(position + i4);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    private static void parseMetaDataSampleEntry(ParsableByteArray parsableByteArray, int i, int i2, int i3, StsdData stsdData) {
        parsableByteArray.setPosition(i2 + 16);
        if (i == 1835365492) {
            parsableByteArray.readNullTerminatedString();
            String nullTerminatedString = parsableByteArray.readNullTerminatedString();
            if (nullTerminatedString != null) {
                stsdData.format = new Format.Builder().setId(i3).setSampleMimeType(nullTerminatedString).build();
            }
        }
    }

    public static Mp4TimestampData parseMvhd(ParsableByteArray parsableByteArray) {
        long unsignedInt;
        long unsignedInt2;
        parsableByteArray.setPosition(8);
        if (parseFullBoxVersion(parsableByteArray.readInt()) == 0) {
            unsignedInt = parsableByteArray.readUnsignedInt();
            unsignedInt2 = parsableByteArray.readUnsignedInt();
        } else {
            unsignedInt = parsableByteArray.readLong();
            unsignedInt2 = parsableByteArray.readLong();
        }
        return new Mp4TimestampData(unsignedInt, unsignedInt2, parsableByteArray.readUnsignedInt());
    }

    private static float parsePaspFromParent(ParsableByteArray parsableByteArray, int i) {
        parsableByteArray.setPosition(i + 8);
        return parsableByteArray.readUnsignedIntToInt() / parsableByteArray.readUnsignedIntToInt();
    }

    @Nullable
    private static byte[] parseProjFromParent(ParsableByteArray parsableByteArray, int i, int i2) {
        int i3 = i + 8;
        while (i3 - i < i2) {
            parsableByteArray.setPosition(i3);
            int i4 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == 1886547818) {
                return Arrays.copyOfRange(parsableByteArray.getData(), i3, i4 + i3);
            }
            i3 += i4;
        }
        return null;
    }

    @Nullable
    private static Pair<Integer, TrackEncryptionBox> parseSampleEntryEncryptionData(ParsableByteArray parsableByteArray, int i, int i2) throws ParserException {
        Pair<Integer, TrackEncryptionBox> commonEncryptionSinfFromParent;
        int position = parsableByteArray.getPosition();
        while (position - i < i2) {
            parsableByteArray.setPosition(position);
            int i3 = parsableByteArray.readInt();
            ExtractorUtil.checkContainerInput(i3 > 0, "childAtomSize must be positive");
            if (parsableByteArray.readInt() == 1936289382 && (commonEncryptionSinfFromParent = parseCommonEncryptionSinfFromParent(parsableByteArray, position, i3)) != null) {
                return commonEncryptionSinfFromParent;
            }
            position += i3;
        }
        return null;
    }

    @Nullable
    private static TrackEncryptionBox parseSchiFromParent(ParsableByteArray parsableByteArray, int i, int i2, String str) {
        int i3;
        int i4;
        int i5 = i + 8;
        while (true) {
            byte[] bArr = null;
            if (i5 - i >= i2) {
                return null;
            }
            parsableByteArray.setPosition(i5);
            int i6 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == 1952804451) {
                int fullBoxVersion = parseFullBoxVersion(parsableByteArray.readInt());
                parsableByteArray.skipBytes(1);
                if (fullBoxVersion == 0) {
                    parsableByteArray.skipBytes(1);
                    i4 = 0;
                    i3 = 0;
                } else {
                    int unsignedByte = parsableByteArray.readUnsignedByte();
                    i3 = unsignedByte & 15;
                    i4 = (unsignedByte & 240) >> 4;
                }
                boolean z = parsableByteArray.readUnsignedByte() == 1;
                int unsignedByte2 = parsableByteArray.readUnsignedByte();
                byte[] bArr2 = new byte[16];
                parsableByteArray.readBytes(bArr2, 0, 16);
                if (z && unsignedByte2 == 0) {
                    int unsignedByte3 = parsableByteArray.readUnsignedByte();
                    bArr = new byte[unsignedByte3];
                    parsableByteArray.readBytes(bArr, 0, unsignedByte3);
                }
                return new TrackEncryptionBox(z, str, unsignedByte2, bArr2, i4, i3, bArr);
            }
            i5 += i6;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02b2  */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v15, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static TrackSampleTable parseStbl(Track track, Mp4Box.ContainerBox containerBox, GaplessInfoHolder gaplessInfoHolder) throws ParserException {
        SampleSizeBox stz2SampleSizeBox;
        boolean z;
        int unsignedIntToInt;
        int unsignedIntToInt2;
        int unsignedIntToInt3;
        int i;
        int i2;
        int i3;
        int i4;
        int[] iArr;
        int i5;
        int i6;
        long[] jArr;
        int[] iArr2;
        long j;
        long j2;
        int i7;
        long[] jArr2;
        int[] iArr3;
        int[] iArr4;
        int i8;
        int[] iArr5;
        int i9;
        ?? r8;
        int i10;
        Track trackCopyWithFormat = track;
        Mp4Box.LeafBox leafBoxOfType = containerBox.getLeafBoxOfType(Mp4Box.TYPE_stsz);
        if (leafBoxOfType != null) {
            stz2SampleSizeBox = new StszSampleSizeBox(leafBoxOfType, trackCopyWithFormat.format);
        } else {
            Mp4Box.LeafBox leafBoxOfType2 = containerBox.getLeafBoxOfType(Mp4Box.TYPE_stz2);
            if (leafBoxOfType2 == null) {
                throw ParserException.createForMalformedContainer("Track has no sample table size information", null);
            }
            stz2SampleSizeBox = new Stz2SampleSizeBox(leafBoxOfType2);
        }
        int sampleCount = stz2SampleSizeBox.getSampleCount();
        if (sampleCount == 0) {
            return new TrackSampleTable(trackCopyWithFormat, new long[0], new int[0], 0, new long[0], new int[0], 0L);
        }
        if (trackCopyWithFormat.type == 2) {
            long j3 = trackCopyWithFormat.mediaDurationUs;
            if (j3 > 0) {
                trackCopyWithFormat = trackCopyWithFormat.copyWithFormat(trackCopyWithFormat.format.buildUpon().setFrameRate(sampleCount / (j3 / 1000000.0f)).build());
            }
        }
        Mp4Box.LeafBox leafBoxOfType3 = containerBox.getLeafBoxOfType(Mp4Box.TYPE_stco);
        if (leafBoxOfType3 == null) {
            leafBoxOfType3 = (Mp4Box.LeafBox) Assertions.checkNotNull(containerBox.getLeafBoxOfType(Mp4Box.TYPE_co64));
            z = true;
        } else {
            z = false;
        }
        ParsableByteArray parsableByteArray = leafBoxOfType3.data;
        ParsableByteArray parsableByteArray2 = ((Mp4Box.LeafBox) Assertions.checkNotNull(containerBox.getLeafBoxOfType(Mp4Box.TYPE_stsc))).data;
        ParsableByteArray parsableByteArray3 = ((Mp4Box.LeafBox) Assertions.checkNotNull(containerBox.getLeafBoxOfType(Mp4Box.TYPE_stts))).data;
        Mp4Box.LeafBox leafBoxOfType4 = containerBox.getLeafBoxOfType(Mp4Box.TYPE_stss);
        ParsableByteArray parsableByteArray4 = leafBoxOfType4 != null ? leafBoxOfType4.data : null;
        Mp4Box.LeafBox leafBoxOfType5 = containerBox.getLeafBoxOfType(Mp4Box.TYPE_ctts);
        ParsableByteArray parsableByteArray5 = leafBoxOfType5 != null ? leafBoxOfType5.data : null;
        ChunkIterator chunkIterator = new ChunkIterator(parsableByteArray2, parsableByteArray, z);
        parsableByteArray3.setPosition(12);
        int unsignedIntToInt4 = parsableByteArray3.readUnsignedIntToInt() - 1;
        int unsignedIntToInt5 = parsableByteArray3.readUnsignedIntToInt();
        int unsignedIntToInt6 = parsableByteArray3.readUnsignedIntToInt();
        if (parsableByteArray5 != null) {
            parsableByteArray5.setPosition(12);
            unsignedIntToInt = parsableByteArray5.readUnsignedIntToInt();
        } else {
            unsignedIntToInt = 0;
        }
        if (parsableByteArray4 != null) {
            parsableByteArray4.setPosition(12);
            unsignedIntToInt3 = parsableByteArray4.readUnsignedIntToInt();
            if (unsignedIntToInt3 > 0) {
                unsignedIntToInt2 = parsableByteArray4.readUnsignedIntToInt() - 1;
                i = 0;
            } else {
                unsignedIntToInt2 = -1;
                i = 0;
                parsableByteArray4 = null;
            }
        } else {
            unsignedIntToInt2 = -1;
            unsignedIntToInt3 = 0;
            i = 0;
        }
        int fixedSampleSize = stz2SampleSizeBox.getFixedSampleSize();
        String str = trackCopyWithFormat.format.sampleMimeType;
        if (((fixedSampleSize == -1 || !((MimeTypes.AUDIO_RAW.equals(str) || MimeTypes.AUDIO_MLAW.equals(str) || MimeTypes.AUDIO_ALAW.equals(str)) && unsignedIntToInt4 == 0 && unsignedIntToInt == 0 && unsignedIntToInt3 == 0)) ? i : 1) != 0) {
            int i11 = chunkIterator.length;
            long[] jArr3 = new long[i11];
            int[] iArr6 = new int[i11];
            while (chunkIterator.moveNext()) {
                int i12 = chunkIterator.index;
                jArr3[i12] = chunkIterator.offset;
                iArr6[i12] = chunkIterator.numSamples;
            }
            FixedSampleSizeRechunker.Results resultsRechunk = FixedSampleSizeRechunker.rechunk(fixedSampleSize, jArr3, iArr6, unsignedIntToInt6);
            long[] jArr4 = resultsRechunk.offsets;
            int[] iArr7 = resultsRechunk.sizes;
            int i13 = resultsRechunk.maximumSize;
            long[] jArr5 = resultsRechunk.timestamps;
            int[] iArr8 = resultsRechunk.flags;
            long j4 = resultsRechunk.duration;
            j2 = resultsRechunk.totalSize;
            j = j4;
            i2 = 1;
            jArr = jArr5;
            iArr2 = iArr8;
            i7 = i13;
            iArr3 = iArr7;
            jArr2 = jArr4;
        } else {
            long[] jArr6 = new long[sampleCount];
            int[] iArr9 = new int[sampleCount];
            long[] jArrCopyOf = new long[sampleCount];
            i2 = 1;
            int[] iArrCopyOf = new int[sampleCount];
            ParsableByteArray parsableByteArray6 = parsableByteArray5;
            SampleSizeBox sampleSizeBox = stz2SampleSizeBox;
            int i14 = unsignedIntToInt6;
            ParsableByteArray parsableByteArray7 = parsableByteArray4;
            long j5 = 0;
            long j6 = 0;
            int i15 = unsignedIntToInt;
            int unsignedIntToInt7 = unsignedIntToInt2;
            int i16 = i;
            int i17 = i16;
            int i18 = i17;
            int i19 = i18;
            int unsignedIntToInt8 = unsignedIntToInt5;
            long j7 = 0;
            int i20 = unsignedIntToInt4;
            int i21 = unsignedIntToInt3;
            int i22 = i19;
            while (true) {
                if (i16 >= sampleCount) {
                    i3 = i20;
                    i4 = unsignedIntToInt8;
                    iArr = iArr9;
                    i5 = i18;
                    break;
                }
                long j8 = j6;
                int i23 = i18;
                boolean zMoveNext = true;
                while (i23 == 0) {
                    zMoveNext = chunkIterator.moveNext();
                    if (!zMoveNext) {
                        break;
                    }
                    int i24 = i20;
                    long j9 = chunkIterator.offset;
                    i23 = chunkIterator.numSamples;
                    j8 = j9;
                    i20 = i24;
                    unsignedIntToInt8 = unsignedIntToInt8;
                    sampleCount = sampleCount;
                }
                int i25 = sampleCount;
                i3 = i20;
                i4 = unsignedIntToInt8;
                if (!zMoveNext) {
                    Log.w(TAG, "Unexpected end of chunk data");
                    long[] jArrCopyOf2 = Arrays.copyOf(jArr6, i16);
                    int[] iArrCopyOf2 = Arrays.copyOf(iArr9, i16);
                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i16);
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i16);
                    jArr6 = jArrCopyOf2;
                    iArr = iArrCopyOf2;
                    sampleCount = i16;
                    i5 = i23;
                    break;
                }
                if (parsableByteArray6 != null) {
                    int unsignedIntToInt9 = i19;
                    while (unsignedIntToInt9 == 0 && i15 > 0) {
                        unsignedIntToInt9 = parsableByteArray6.readUnsignedIntToInt();
                        i17 = parsableByteArray6.readInt();
                        i15--;
                    }
                    i19 = unsignedIntToInt9 - 1;
                }
                jArr6[i16] = j8;
                int nextSampleSize = sampleSizeBox.readNextSampleSize();
                iArr9[i16] = nextSampleSize;
                j7 += nextSampleSize;
                if (nextSampleSize > i22) {
                    i22 = nextSampleSize;
                }
                jArrCopyOf[i16] = j5 + i17;
                iArrCopyOf[i16] = parsableByteArray7 == null ? 1 : i;
                if (i16 == unsignedIntToInt7) {
                    iArrCopyOf[i16] = 1;
                    i21--;
                    if (i21 > 0) {
                        unsignedIntToInt7 = ((ParsableByteArray) Assertions.checkNotNull(parsableByteArray7)).readUnsignedIntToInt() - 1;
                    }
                }
                j5 += i14;
                unsignedIntToInt8 = i4 - 1;
                if (unsignedIntToInt8 != 0 || i3 <= 0) {
                    i20 = i3;
                } else {
                    i20 = i3 - 1;
                    unsignedIntToInt8 = parsableByteArray3.readUnsignedIntToInt();
                    i14 = parsableByteArray3.readInt();
                }
                long j10 = j8 + iArr9[i16];
                i18 = i23 - 1;
                i16++;
                j6 = j10;
                sampleCount = i25;
            }
            long j11 = j5 + i17;
            if (parsableByteArray6 != null) {
                while (i15 > 0) {
                    if (parsableByteArray6.readUnsignedIntToInt() != 0) {
                        i6 = i;
                        break;
                    }
                    parsableByteArray6.readInt();
                    i15--;
                }
                i6 = 1;
                if (i21 == 0 || i4 != 0 || i5 != 0 || i3 != 0 || i19 != 0 || i6 == 0) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Inconsistent stbl box for track ");
                    sb.append(trackCopyWithFormat.id);
                    sb.append(": remainingSynchronizationSamples ");
                    sb.append(i21);
                    sb.append(", remainingSamplesAtTimestampDelta ");
                    sb.append(i4);
                    sb.append(", remainingSamplesInChunk ");
                    sb.append(i5);
                    sb.append(", remainingTimestampDeltaChanges ");
                    sb.append(i3);
                    sb.append(", remainingSamplesAtTimestampOffset ");
                    sb.append(i19);
                    sb.append(i6 != 0 ? ", ctts invalid" : "");
                    Log.w(TAG, sb.toString());
                }
                jArr = jArrCopyOf;
                iArr2 = iArrCopyOf;
                j = j11;
                j2 = j7;
                i7 = i22;
                jArr2 = jArr6;
                iArr3 = iArr;
            } else {
                i6 = 1;
                if (i21 == 0) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Inconsistent stbl box for track ");
                    sb2.append(trackCopyWithFormat.id);
                    sb2.append(": remainingSynchronizationSamples ");
                    sb2.append(i21);
                    sb2.append(", remainingSamplesAtTimestampDelta ");
                    sb2.append(i4);
                    sb2.append(", remainingSamplesInChunk ");
                    sb2.append(i5);
                    sb2.append(", remainingTimestampDeltaChanges ");
                    sb2.append(i3);
                    sb2.append(", remainingSamplesAtTimestampOffset ");
                    sb2.append(i19);
                    sb2.append(i6 != 0 ? ", ctts invalid" : "");
                    Log.w(TAG, sb2.toString());
                    jArr = jArrCopyOf;
                    iArr2 = iArrCopyOf;
                    j = j11;
                    j2 = j7;
                    i7 = i22;
                    jArr2 = jArr6;
                    iArr3 = iArr;
                }
            }
        }
        long j12 = trackCopyWithFormat.mediaDurationUs;
        if (j12 > 0) {
            long jScaleLargeValue = Util.scaleLargeValue(j2 * 8, 1000000L, j12, RoundingMode.HALF_DOWN);
            if (jScaleLargeValue > 0 && jScaleLargeValue < 2147483647L) {
                trackCopyWithFormat = trackCopyWithFormat.copyWithFormat(trackCopyWithFormat.format.buildUpon().setAverageBitrate((int) jScaleLargeValue).build());
            }
        }
        Track trackCopyWithFormat2 = trackCopyWithFormat;
        long jScaleLargeTimestamp = Util.scaleLargeTimestamp(j, 1000000L, trackCopyWithFormat2.timescale);
        long[] jArr7 = trackCopyWithFormat2.editListDurations;
        if (jArr7 == null) {
            Util.scaleLargeTimestampsInPlace(jArr, 1000000L, trackCopyWithFormat2.timescale);
            return new TrackSampleTable(trackCopyWithFormat2, jArr2, iArr3, i7, jArr, iArr2, jScaleLargeTimestamp);
        }
        int[] iArr10 = iArr2;
        int i26 = i2;
        if (jArr7.length == i26 && trackCopyWithFormat2.type == i26 && jArr.length >= 2) {
            long j13 = ((long[]) Assertions.checkNotNull(trackCopyWithFormat2.editListMediaTimes))[i];
            long jScaleLargeTimestamp2 = j13 + Util.scaleLargeTimestamp(trackCopyWithFormat2.editListDurations[i], trackCopyWithFormat2.timescale, trackCopyWithFormat2.movieTimescale);
            if (canApplyEditWithGaplessInfo(jArr, j, j13, jScaleLargeTimestamp2)) {
                long jScaleLargeTimestamp3 = Util.scaleLargeTimestamp(j13 - jArr[i], trackCopyWithFormat2.format.sampleRate, trackCopyWithFormat2.timescale);
                long jScaleLargeTimestamp4 = Util.scaleLargeTimestamp(j - jScaleLargeTimestamp2, trackCopyWithFormat2.format.sampleRate, trackCopyWithFormat2.timescale);
                if ((jScaleLargeTimestamp3 != 0 || jScaleLargeTimestamp4 != 0) && jScaleLargeTimestamp3 <= 2147483647L && jScaleLargeTimestamp4 <= 2147483647L) {
                    gaplessInfoHolder.encoderDelay = (int) jScaleLargeTimestamp3;
                    gaplessInfoHolder.encoderPadding = (int) jScaleLargeTimestamp4;
                    Util.scaleLargeTimestampsInPlace(jArr, 1000000L, trackCopyWithFormat2.timescale);
                    return new TrackSampleTable(trackCopyWithFormat2, jArr2, iArr3, i7, jArr, iArr10, Util.scaleLargeTimestamp(trackCopyWithFormat2.editListDurations[i], 1000000L, trackCopyWithFormat2.movieTimescale));
                }
            }
        }
        long[] jArr8 = trackCopyWithFormat2.editListDurations;
        if (jArr8.length == 1 && jArr8[i] == 0) {
            long j14 = ((long[]) Assertions.checkNotNull(trackCopyWithFormat2.editListMediaTimes))[i];
            for (int i27 = i; i27 < jArr.length; i27++) {
                jArr[i27] = Util.scaleLargeTimestamp(jArr[i27] - j14, 1000000L, trackCopyWithFormat2.timescale);
            }
            return new TrackSampleTable(trackCopyWithFormat2, jArr2, iArr3, i7, jArr, iArr10, Util.scaleLargeTimestamp(j - j14, 1000000L, trackCopyWithFormat2.timescale));
        }
        ?? r1 = trackCopyWithFormat2.type == 1 ? 1 : i;
        int[] iArr11 = new int[jArr8.length];
        int[] iArr12 = new int[jArr8.length];
        long[] jArr9 = (long[]) Assertions.checkNotNull(trackCopyWithFormat2.editListMediaTimes);
        int i28 = i;
        int i29 = i28;
        int i30 = i29;
        int i31 = i30;
        while (true) {
            long[] jArr10 = trackCopyWithFormat2.editListDurations;
            iArr4 = iArr12;
            if (i28 >= jArr10.length) {
                break;
            }
            int i32 = i28;
            int i33 = i29;
            long j15 = jArr9[i32];
            if (j15 != -1) {
                long j16 = jArr10[i32];
                iArr5 = iArr3;
                i9 = i7;
                long jScaleLargeTimestamp5 = Util.scaleLargeTimestamp(j16, trackCopyWithFormat2.timescale, trackCopyWithFormat2.movieTimescale);
                i8 = i32;
                iArr11[i8] = Util.binarySearchFloor(jArr, j15, true, true);
                long j17 = j15 + jScaleLargeTimestamp5;
                r8 = i;
                iArr4[i8] = Util.binarySearchCeil(jArr, j17, (boolean) r1, (boolean) r8);
                int i34 = iArr11[i8];
                while (true) {
                    i10 = iArr11[i8];
                    if (i10 < 0 || (iArr10[i10] & 1) != 0) {
                        break;
                    }
                    iArr11[i8] = i10 - 1;
                }
                if (i10 < 0) {
                    iArr11[i8] = i34;
                    while (true) {
                        int i35 = iArr11[i8];
                        if (i35 >= iArr4[i8] || (iArr10[i35] & 1) != 0) {
                            break;
                        }
                        iArr11[i8] = i35 + 1;
                    }
                }
                if (trackCopyWithFormat2.type == 2 && iArr11[i8] != iArr4[i8]) {
                    while (true) {
                        int i36 = iArr4[i8];
                        if (i36 >= jArr.length - 1 || jArr[i36 + 1] > j17) {
                            break;
                        }
                        iArr4[i8] = i36 + 1;
                    }
                }
                int i37 = iArr4[i8];
                int i38 = iArr11[i8];
                i30 += i37 - i38;
                i29 = i33 | (i31 != i38 ? 1 : r8 == true ? 1 : 0);
                i31 = i37;
            } else {
                i8 = i32;
                iArr5 = iArr3;
                i9 = i7;
                r8 = i;
                i29 = i33;
            }
            i28 = i8 + 1;
            i = r8;
            iArr3 = iArr5;
            iArr12 = iArr4;
            i7 = i9;
        }
        int[] iArr13 = iArr3;
        int i39 = i7;
        int i40 = i;
        int i41 = i29 | (i30 != sampleCount ? 1 : i40);
        long[] jArr11 = i41 != 0 ? new long[i30] : jArr2;
        int[] iArr14 = i41 != 0 ? new int[i30] : iArr13;
        int i42 = i41 != 0 ? i40 : i39;
        int[] iArr15 = i41 != 0 ? new int[i30] : iArr10;
        long[] jArr12 = new long[i30];
        int i43 = i42;
        int i44 = i40;
        int i45 = i44;
        long j18 = 0;
        while (i40 < trackCopyWithFormat2.editListDurations.length) {
            long j19 = trackCopyWithFormat2.editListMediaTimes[i40];
            int i46 = i41;
            int i47 = iArr11[i40];
            int[] iArr16 = iArr11;
            int i48 = iArr4[i40];
            int i49 = i44;
            if (i46 != 0) {
                int i50 = i48 - i47;
                System.arraycopy(jArr2, i47, jArr11, i45, i50);
                System.arraycopy(iArr13, i47, iArr14, i45, i50);
                System.arraycopy(iArr10, i47, iArr15, i45, i50);
            }
            int i51 = i49;
            long[] jArr13 = jArr11;
            int i52 = i43;
            while (i47 < i48) {
                int i53 = i48;
                int i54 = i51;
                long jScaleLargeTimestamp6 = Util.scaleLargeTimestamp(j18, 1000000L, trackCopyWithFormat2.movieTimescale);
                long jScaleLargeTimestamp7 = Util.scaleLargeTimestamp(jArr[i47] - j19, 1000000L, trackCopyWithFormat2.timescale);
                int i55 = jScaleLargeTimestamp7 < 0 ? 1 : i54;
                jArr12[i45] = jScaleLargeTimestamp6 + jScaleLargeTimestamp7;
                if (i46 != 0 && iArr14[i45] > i52) {
                    i52 = iArr13[i47];
                }
                i45++;
                i47++;
                i48 = i53;
                i51 = i55;
            }
            j18 += trackCopyWithFormat2.editListDurations[i40];
            i40++;
            i41 = i46;
            i44 = i51;
            i43 = i52;
            iArr11 = iArr16;
            jArr11 = jArr13;
        }
        long[] jArr14 = jArr11;
        int i56 = i44;
        long jScaleLargeTimestamp8 = Util.scaleLargeTimestamp(j18, 1000000L, trackCopyWithFormat2.movieTimescale);
        if (i56 != 0) {
            trackCopyWithFormat2 = trackCopyWithFormat2.copyWithFormat(trackCopyWithFormat2.format.buildUpon().setHasPrerollSamples(true).build());
        }
        return new TrackSampleTable(trackCopyWithFormat2, jArr14, iArr14, i43, jArr12, iArr15, jScaleLargeTimestamp8);
    }

    @Nullable
    private static EyesData parseStereoViewBox(ParsableByteArray parsableByteArray, int i, int i2) throws ParserException {
        parsableByteArray.setPosition(i + 8);
        int position = parsableByteArray.getPosition();
        while (position - i < i2) {
            parsableByteArray.setPosition(position);
            int i3 = parsableByteArray.readInt();
            ExtractorUtil.checkContainerInput(i3 > 0, "childAtomSize must be positive");
            if (parsableByteArray.readInt() == 1937011305) {
                parsableByteArray.skipBytes(4);
                int unsignedByte = parsableByteArray.readUnsignedByte();
                return new EyesData(new StriData((unsignedByte & 1) == 1, (unsignedByte & 2) == 2, (unsignedByte & 8) == 8));
            }
            position += i3;
        }
        return null;
    }

    private static StsdData parseStsd(ParsableByteArray parsableByteArray, int i, int i2, @Nullable String str, @Nullable DrmInitData drmInitData, boolean z) throws ParserException {
        parsableByteArray.setPosition(12);
        int i3 = parsableByteArray.readInt();
        StsdData stsdData = new StsdData(i3);
        for (int i4 = 0; i4 < i3; i4++) {
            int position = parsableByteArray.getPosition();
            int i5 = parsableByteArray.readInt();
            ExtractorUtil.checkContainerInput(i5 > 0, "childAtomSize must be positive");
            int i6 = parsableByteArray.readInt();
            if (i6 == 1635148593 || i6 == 1635148595 || i6 == 1701733238 || i6 == 1831958048 || i6 == 1836070006 || i6 == 1752589105 || i6 == 1751479857 || i6 == 1932670515 || i6 == 1211250227 || i6 == 1748121139 || i6 == 1987063864 || i6 == 1987063865 || i6 == 1635135537 || i6 == 1685479798 || i6 == 1685479729 || i6 == 1685481573 || i6 == 1685481521 || i6 == 1634760241) {
                parseVideoSampleEntry(parsableByteArray, i6, position, i5, i, str, i2, drmInitData, stsdData, i4);
            } else if (i6 == 1836069985 || i6 == 1701733217 || i6 == 1633889587 || i6 == 1700998451 || i6 == 1633889588 || i6 == 1835823201 || i6 == 1685353315 || i6 == 1685353317 || i6 == 1685353320 || i6 == 1685353324 || i6 == 1685353336 || i6 == 1935764850 || i6 == 1935767394 || i6 == 1819304813 || i6 == 1936684916 || i6 == 1953984371 || i6 == 778924082 || i6 == 778924083 || i6 == 1835557169 || i6 == 1835560241 || i6 == 1634492771 || i6 == 1634492791 || i6 == 1970037111 || i6 == 1332770163 || i6 == 1716281667 || i6 == 1767992678) {
                parseAudioSampleEntry(parsableByteArray, i6, position, i5, i, str, z, drmInitData, stsdData, i4);
            } else if (i6 == 1414810956 || i6 == 1954034535 || i6 == 2004251764 || i6 == 1937010800 || i6 == 1664495672) {
                StsdData stsdData2 = stsdData;
                parseTextSampleEntry(parsableByteArray, i6, position, i5, i, str, stsdData2);
                stsdData = stsdData2;
            } else if (i6 == 1835365492) {
                parseMetaDataSampleEntry(parsableByteArray, i6, position, i, stsdData);
            } else if (i6 == 1667329389) {
                stsdData.format = new Format.Builder().setId(i).setSampleMimeType(MimeTypes.APPLICATION_CAMERA_MOTION).build();
            }
            parsableByteArray.setPosition(position + i5);
        }
        return stsdData;
    }

    private static void parseTextSampleEntry(ParsableByteArray parsableByteArray, int i, int i2, int i3, int i4, @Nullable String str, StsdData stsdData) {
        parsableByteArray.setPosition(i2 + 16);
        String str2 = MimeTypes.APPLICATION_TTML;
        ImmutableList immutableListOf = null;
        long j = Long.MAX_VALUE;
        if (i != 1414810956) {
            if (i == 1954034535) {
                int i5 = i3 - 16;
                byte[] bArr = new byte[i5];
                parsableByteArray.readBytes(bArr, 0, i5);
                immutableListOf = ImmutableList.of(bArr);
                str2 = MimeTypes.APPLICATION_TX3G;
            } else if (i == 2004251764) {
                str2 = MimeTypes.APPLICATION_MP4VTT;
            } else if (i == 1937010800) {
                j = 0;
            } else {
                if (i != 1664495672) {
                    throw new IllegalStateException();
                }
                stsdData.requiredSampleTransformation = 1;
                str2 = MimeTypes.APPLICATION_MP4CEA608;
            }
        }
        stsdData.format = new Format.Builder().setId(i4).setSampleMimeType(str2).setLanguage(str).setSubsampleOffsetUs(j).setInitializationData(immutableListOf).build();
    }

    private static TkhdData parseTkhd(ParsableByteArray parsableByteArray) {
        long j;
        int i;
        int i2;
        parsableByteArray.setPosition(8);
        int fullBoxVersion = parseFullBoxVersion(parsableByteArray.readInt());
        parsableByteArray.skipBytes(fullBoxVersion == 0 ? 8 : 16);
        int i3 = parsableByteArray.readInt();
        parsableByteArray.skipBytes(4);
        int position = parsableByteArray.getPosition();
        int i4 = fullBoxVersion == 0 ? 4 : 8;
        int i5 = 0;
        while (true) {
            j = C.TIME_UNSET;
            if (i5 >= i4) {
                parsableByteArray.skipBytes(i4);
                break;
            }
            if (parsableByteArray.getData()[position + i5] != -1) {
                long unsignedInt = fullBoxVersion == 0 ? parsableByteArray.readUnsignedInt() : parsableByteArray.readUnsignedLongToLong();
                if (unsignedInt != 0) {
                    j = unsignedInt;
                }
            } else {
                i5++;
            }
        }
        parsableByteArray.skipBytes(10);
        long j2 = j;
        int unsignedShort = parsableByteArray.readUnsignedShort();
        parsableByteArray.skipBytes(4);
        int i6 = parsableByteArray.readInt();
        int i7 = parsableByteArray.readInt();
        parsableByteArray.skipBytes(4);
        int i8 = parsableByteArray.readInt();
        int i9 = parsableByteArray.readInt();
        if (i6 == 0 && i7 == 65536 && i8 == -65536 && i9 == 0) {
            i2 = 90;
        } else if (i6 == 0 && i7 == -65536 && i8 == 65536 && i9 == 0) {
            i2 = 270;
        } else {
            if (i6 != -65536 || i7 != 0 || i8 != 0 || i9 != -65536) {
                i = 0;
                return new TkhdData(i3, j2, unsignedShort, i);
            }
            i2 = 180;
        }
        i = i2;
        return new TkhdData(i3, j2, unsignedShort, i);
    }

    @Nullable
    public static Track parseTrak(Mp4Box.ContainerBox containerBox, Mp4Box.LeafBox leafBox, long j, @Nullable DrmInitData drmInitData, boolean z, boolean z2) throws ParserException {
        long[] jArr;
        long[] jArr2;
        Format formatBuild;
        Mp4Box.ContainerBox containerBoxOfType;
        Pair<long[], long[]> edts;
        Mp4Box.ContainerBox containerBox2 = (Mp4Box.ContainerBox) Assertions.checkNotNull(containerBox.getContainerBoxOfType(Mp4Box.TYPE_mdia));
        int trackTypeForHdlr = getTrackTypeForHdlr(parseHdlr(((Mp4Box.LeafBox) Assertions.checkNotNull(containerBox2.getLeafBoxOfType(Mp4Box.TYPE_hdlr))).data));
        if (trackTypeForHdlr == -1) {
            return null;
        }
        TkhdData tkhd = parseTkhd(((Mp4Box.LeafBox) Assertions.checkNotNull(containerBox.getLeafBoxOfType(Mp4Box.TYPE_tkhd))).data);
        long jScaleLargeTimestamp = C.TIME_UNSET;
        long j2 = j == C.TIME_UNSET ? tkhd.duration : j;
        long j3 = parseMvhd(leafBox.data).timescale;
        if (j2 != C.TIME_UNSET) {
            jScaleLargeTimestamp = Util.scaleLargeTimestamp(j2, 1000000L, j3);
        }
        long j4 = jScaleLargeTimestamp;
        Mp4Box.ContainerBox containerBox3 = (Mp4Box.ContainerBox) Assertions.checkNotNull(((Mp4Box.ContainerBox) Assertions.checkNotNull(containerBox2.getContainerBoxOfType(Mp4Box.TYPE_minf))).getContainerBoxOfType(Mp4Box.TYPE_stbl));
        MdhdData mdhd = parseMdhd(((Mp4Box.LeafBox) Assertions.checkNotNull(containerBox2.getLeafBoxOfType(Mp4Box.TYPE_mdhd))).data);
        Mp4Box.LeafBox leafBoxOfType = containerBox3.getLeafBoxOfType(Mp4Box.TYPE_stsd);
        if (leafBoxOfType == null) {
            throw ParserException.createForMalformedContainer("Malformed sample table (stbl) missing sample description (stsd)", null);
        }
        StsdData stsd = parseStsd(leafBoxOfType.data, tkhd.id, tkhd.rotationDegrees, mdhd.language, drmInitData, z2);
        if (z || (containerBoxOfType = containerBox.getContainerBoxOfType(Mp4Box.TYPE_edts)) == null || (edts = parseEdts(containerBoxOfType)) == null) {
            jArr = null;
            jArr2 = null;
        } else {
            long[] jArr3 = (long[]) edts.first;
            jArr2 = (long[]) edts.second;
            jArr = jArr3;
        }
        if (stsd.format == null) {
            return null;
        }
        if (tkhd.alternateGroup != 0) {
            Mp4AlternateGroupData mp4AlternateGroupData = new Mp4AlternateGroupData(tkhd.alternateGroup);
            Format.Builder builderBuildUpon = stsd.format.buildUpon();
            Metadata metadata = stsd.format.metadata;
            formatBuild = builderBuildUpon.setMetadata(metadata != null ? metadata.copyWithAppendedEntries(mp4AlternateGroupData) : new Metadata(mp4AlternateGroupData)).build();
        } else {
            formatBuild = stsd.format;
        }
        return new Track(tkhd.id, trackTypeForHdlr, mdhd.timescale, j3, j4, mdhd.mediaDurationUs, formatBuild, stsd.requiredSampleTransformation, stsd.trackEncryptionBoxes, stsd.nalUnitLengthFieldLength, jArr, jArr2);
    }

    public static List<TrackSampleTable> parseTraks(Mp4Box.ContainerBox containerBox, GaplessInfoHolder gaplessInfoHolder, long j, @Nullable DrmInitData drmInitData, boolean z, boolean z2, f98<Track, Track> f98Var) throws ParserException {
        Track trackApply;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < containerBox.containerChildren.size(); i++) {
            Mp4Box.ContainerBox containerBox2 = containerBox.containerChildren.get(i);
            if (containerBox2.type == 1953653099 && (trackApply = f98Var.apply(parseTrak(containerBox2, (Mp4Box.LeafBox) Assertions.checkNotNull(containerBox.getLeafBoxOfType(Mp4Box.TYPE_mvhd)), j, drmInitData, z, z2))) != null) {
                arrayList.add(parseStbl(trackApply, (Mp4Box.ContainerBox) Assertions.checkNotNull(((Mp4Box.ContainerBox) Assertions.checkNotNull(((Mp4Box.ContainerBox) Assertions.checkNotNull(containerBox2.getContainerBoxOfType(Mp4Box.TYPE_mdia))).getContainerBoxOfType(Mp4Box.TYPE_minf))).getContainerBoxOfType(Mp4Box.TYPE_stbl)), gaplessInfoHolder));
            }
        }
        return arrayList;
    }

    public static Metadata parseUdta(Mp4Box.LeafBox leafBox) {
        ParsableByteArray parsableByteArray = leafBox.data;
        parsableByteArray.setPosition(8);
        Metadata metadata = new Metadata(new Metadata.Entry[0]);
        while (parsableByteArray.bytesLeft() >= 8) {
            int position = parsableByteArray.getPosition();
            int i = parsableByteArray.readInt();
            int i2 = parsableByteArray.readInt();
            if (i2 == 1835365473) {
                parsableByteArray.setPosition(position);
                metadata = metadata.copyWithAppendedEntriesFrom(parseUdtaMeta(parsableByteArray, position + i));
            } else if (i2 == 1936553057) {
                parsableByteArray.setPosition(position);
                metadata = metadata.copyWithAppendedEntriesFrom(SmtaAtomUtil.parseSmta(parsableByteArray, position + i));
            } else if (i2 == -1451722374) {
                metadata = metadata.copyWithAppendedEntriesFrom(parseXyz(parsableByteArray));
            }
            parsableByteArray.setPosition(position + i);
        }
        return metadata;
    }

    @Nullable
    private static Metadata parseUdtaMeta(ParsableByteArray parsableByteArray, int i) {
        parsableByteArray.skipBytes(8);
        maybeSkipRemainingMetaBoxHeaderBytes(parsableByteArray);
        while (parsableByteArray.getPosition() < i) {
            int position = parsableByteArray.getPosition();
            int i2 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == 1768715124) {
                parsableByteArray.setPosition(position);
                return parseIlst(parsableByteArray, position + i2);
            }
            parsableByteArray.setPosition(position + i2);
        }
        return null;
    }

    @Nullable
    public static VexuData parseVideoExtendedUsageBox(ParsableByteArray parsableByteArray, int i, int i2) throws ParserException {
        parsableByteArray.setPosition(i + 8);
        int position = parsableByteArray.getPosition();
        EyesData stereoViewBox = null;
        while (position - i < i2) {
            parsableByteArray.setPosition(position);
            int i3 = parsableByteArray.readInt();
            ExtractorUtil.checkContainerInput(i3 > 0, "childAtomSize must be positive");
            if (parsableByteArray.readInt() == 1702454643) {
                stereoViewBox = parseStereoViewBox(parsableByteArray, position, i3);
            }
            position += i3;
        }
        if (stereoViewBox == null) {
            return null;
        }
        return new VexuData(stereoViewBox);
    }

    private static void parseVideoSampleEntry(ParsableByteArray parsableByteArray, int i, int i2, int i3, int i4, @Nullable String str, int i5, @Nullable DrmInitData drmInitData, StsdData stsdData, int i6) throws ParserException {
        int i7;
        String str2;
        int i8;
        DrmInitData drmInitData2;
        List<byte[]> list;
        int i9;
        int i10;
        int i11;
        int i12;
        int iIsoColorPrimariesToColorSpace;
        int iIsoTransferCharacteristicsToColorTransfer;
        NalUnitUtil.H265VpsData h265VpsData;
        int i13;
        int i14;
        int i15;
        int i16 = i2;
        int i17 = i3;
        DrmInitData drmInitDataCopyWithSchemeType = drmInitData;
        StsdData stsdData2 = stsdData;
        parsableByteArray.setPosition(i16 + 16);
        parsableByteArray.skipBytes(16);
        int unsignedShort = parsableByteArray.readUnsignedShort();
        int unsignedShort2 = parsableByteArray.readUnsignedShort();
        parsableByteArray.skipBytes(50);
        int position = parsableByteArray.getPosition();
        int iIntValue = i;
        if (iIntValue == 1701733238) {
            Pair<Integer, TrackEncryptionBox> sampleEntryEncryptionData = parseSampleEntryEncryptionData(parsableByteArray, i16, i17);
            if (sampleEntryEncryptionData != null) {
                iIntValue = ((Integer) sampleEntryEncryptionData.first).intValue();
                drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType == null ? null : drmInitDataCopyWithSchemeType.copyWithSchemeType(((TrackEncryptionBox) sampleEntryEncryptionData.second).schemeType);
                stsdData2.trackEncryptionBoxes[i6] = (TrackEncryptionBox) sampleEntryEncryptionData.second;
            }
            parsableByteArray.setPosition(position);
        }
        String str3 = MimeTypes.VIDEO_H263;
        String str4 = iIntValue == 1831958048 ? MimeTypes.VIDEO_MPEG : iIntValue == 1211250227 ? MimeTypes.VIDEO_H263 : null;
        float paspFromParent = 1.0f;
        int i18 = 8;
        int i19 = 8;
        List<byte[]> listOf = null;
        String str5 = null;
        byte[] projFromParent = null;
        int i20 = -1;
        int i21 = -1;
        int i22 = -1;
        int iIsoColorPrimariesToColorSpace2 = -1;
        int i23 = -1;
        int iIsoTransferCharacteristicsToColorTransfer2 = -1;
        ByteBuffer byteBufferAllocateHdrStaticInfo = null;
        BtrtData btrtFromParent = null;
        EsdsData esdsFromParent = null;
        NalUnitUtil.H265VpsData h265VpsData2 = null;
        boolean z = false;
        while (position - i16 < i17) {
            parsableByteArray.setPosition(position);
            int position2 = parsableByteArray.getPosition();
            int i24 = parsableByteArray.readInt();
            if (i24 == 0 && parsableByteArray.getPosition() - i2 == i17) {
                break;
            }
            ExtractorUtil.checkContainerInput(i24 > 0, "childAtomSize must be positive");
            int i25 = parsableByteArray.readInt();
            if (i25 == 1635148611) {
                ExtractorUtil.checkContainerInput(str4 == null, null);
                parsableByteArray.setPosition(position2 + 8);
                AvcConfig avcConfig = AvcConfig.parse(parsableByteArray);
                List<byte[]> list2 = avcConfig.initializationData;
                stsdData2.nalUnitLengthFieldLength = avcConfig.nalUnitLengthFieldLength;
                if (!z) {
                    paspFromParent = avcConfig.pixelWidthHeightRatio;
                }
                String str6 = avcConfig.codecs;
                int i26 = avcConfig.maxNumReorderFrames;
                int i27 = avcConfig.colorSpace;
                int i28 = avcConfig.colorRange;
                listOf = list2;
                int i29 = avcConfig.colorTransfer;
                int i30 = avcConfig.bitdepthLuma;
                i7 = position;
                i9 = iIntValue;
                str2 = str3;
                iIsoColorPrimariesToColorSpace2 = i27;
                i8 = i28;
                iIsoTransferCharacteristicsToColorTransfer2 = i29;
                i19 = avcConfig.bitdepthChroma;
                i18 = i30;
                str5 = str6;
                str4 = MimeTypes.VIDEO_H264;
                h265VpsData = h265VpsData2;
                drmInitData2 = drmInitDataCopyWithSchemeType;
                i21 = i26;
            } else {
                i7 = position;
                if (i25 == 1752589123) {
                    ExtractorUtil.checkContainerInput(str4 == null, null);
                    parsableByteArray.setPosition(position2 + 8);
                    HevcConfig hevcConfig = HevcConfig.parse(parsableByteArray);
                    List<byte[]> list3 = hevcConfig.initializationData;
                    stsdData2.nalUnitLengthFieldLength = hevcConfig.nalUnitLengthFieldLength;
                    if (!z) {
                        paspFromParent = hevcConfig.pixelWidthHeightRatio;
                    }
                    int i31 = hevcConfig.maxNumReorderPics;
                    int i32 = hevcConfig.maxSubLayers;
                    String str7 = hevcConfig.codecs;
                    int i33 = hevcConfig.stereoMode;
                    listOf = list3;
                    if (i33 != -1) {
                        i20 = i33;
                    }
                    int i34 = hevcConfig.colorSpace;
                    int i35 = hevcConfig.colorRange;
                    int i36 = hevcConfig.colorTransfer;
                    int i37 = hevcConfig.bitdepthLuma;
                    int i38 = hevcConfig.bitdepthChroma;
                    h265VpsData = hevcConfig.vpsData;
                    drmInitData2 = drmInitDataCopyWithSchemeType;
                    i9 = iIntValue;
                    str2 = str3;
                    i8 = i35;
                    iIsoColorPrimariesToColorSpace2 = i34;
                    iIsoTransferCharacteristicsToColorTransfer2 = i36;
                    i18 = i37;
                    i21 = i31;
                    i22 = i32;
                    str5 = str7;
                    i19 = i38;
                    str4 = MimeTypes.VIDEO_H265;
                } else {
                    str2 = str3;
                    if (i25 == 1818785347) {
                        ExtractorUtil.checkContainerInput(MimeTypes.VIDEO_H265.equals(str4), "lhvC must follow hvcC atom");
                        NalUnitUtil.H265VpsData h265VpsData3 = h265VpsData2;
                        ExtractorUtil.checkContainerInput(h265VpsData3 != null && h265VpsData3.layerInfos.size() >= 2, "must have at least two layers");
                        parsableByteArray.setPosition(position2 + 8);
                        HevcConfig layered = HevcConfig.parseLayered(parsableByteArray, (NalUnitUtil.H265VpsData) Assertions.checkNotNull(h265VpsData3));
                        ExtractorUtil.checkContainerInput(stsdData2.nalUnitLengthFieldLength == layered.nalUnitLengthFieldLength, "nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms");
                        int i39 = layered.colorSpace;
                        int i40 = iIsoColorPrimariesToColorSpace2;
                        if (i39 != -1) {
                            ExtractorUtil.checkContainerInput(i40 == i39, "colorSpace must be the same for both views");
                        }
                        int i41 = layered.colorRange;
                        int i42 = i23;
                        if (i41 != -1) {
                            ExtractorUtil.checkContainerInput(i42 == i41, "colorRange must be the same for both views");
                        }
                        int i43 = layered.colorTransfer;
                        if (i43 != -1) {
                            int i44 = iIsoTransferCharacteristicsToColorTransfer2;
                            i14 = i44;
                            ExtractorUtil.checkContainerInput(i44 == i43, "colorTransfer must be the same for both views");
                        } else {
                            i14 = iIsoTransferCharacteristicsToColorTransfer2;
                        }
                        ExtractorUtil.checkContainerInput(i18 == layered.bitdepthLuma, "bitdepthLuma must be the same for both views");
                        ExtractorUtil.checkContainerInput(i19 == layered.bitdepthChroma, "bitdepthChroma must be the same for both views");
                        List<byte[]> listE = listOf;
                        if (listE != null) {
                            listE = ImmutableList.builder().l(listE).l(layered.initializationData).e();
                            i15 = i40;
                        } else {
                            i15 = i40;
                            ExtractorUtil.checkContainerInput(false, "initializationData must be already set from hvcC atom");
                        }
                        String str8 = layered.codecs;
                        str4 = MimeTypes.VIDEO_MV_HEVC;
                        drmInitData2 = drmInitDataCopyWithSchemeType;
                        i9 = iIntValue;
                        i8 = i42;
                        iIsoColorPrimariesToColorSpace2 = i15;
                        iIsoTransferCharacteristicsToColorTransfer2 = i14;
                        str5 = str8;
                        h265VpsData = h265VpsData3;
                        listOf = listE;
                    } else {
                        List<byte[]> listBuildVp9CodecPrivateInitializationData = listOf;
                        int i45 = iIsoColorPrimariesToColorSpace2;
                        i8 = i23;
                        int i46 = iIsoTransferCharacteristicsToColorTransfer2;
                        NalUnitUtil.H265VpsData h265VpsData4 = h265VpsData2;
                        if (i25 == 1986361461) {
                            VexuData videoExtendedUsageBox = parseVideoExtendedUsageBox(parsableByteArray, position2, i24);
                            if (videoExtendedUsageBox == null || videoExtendedUsageBox.eyesData == null) {
                                i13 = i20;
                                i20 = i13;
                                h265VpsData = h265VpsData4;
                                drmInitData2 = drmInitDataCopyWithSchemeType;
                                listOf = listBuildVp9CodecPrivateInitializationData;
                                i9 = iIntValue;
                                iIsoColorPrimariesToColorSpace2 = i45;
                                iIsoTransferCharacteristicsToColorTransfer2 = i46;
                            } else if (h265VpsData4 == null || h265VpsData4.layerInfos.size() < 2) {
                                i13 = i20;
                                if (i13 == -1) {
                                    i20 = videoExtendedUsageBox.eyesData.striData.eyeViewsReversed ? 5 : 4;
                                } else {
                                    i20 = i13;
                                }
                                h265VpsData = h265VpsData4;
                                drmInitData2 = drmInitDataCopyWithSchemeType;
                                listOf = listBuildVp9CodecPrivateInitializationData;
                                i9 = iIntValue;
                                iIsoColorPrimariesToColorSpace2 = i45;
                                iIsoTransferCharacteristicsToColorTransfer2 = i46;
                            } else {
                                ExtractorUtil.checkContainerInput(videoExtendedUsageBox.hasBothEyeViews(), "both eye views must be marked as available");
                                ExtractorUtil.checkContainerInput(!videoExtendedUsageBox.eyesData.striData.eyeViewsReversed, "for MV-HEVC, eye_views_reversed must be set to false");
                                i13 = i20;
                                i20 = i13;
                                h265VpsData = h265VpsData4;
                                drmInitData2 = drmInitDataCopyWithSchemeType;
                                listOf = listBuildVp9CodecPrivateInitializationData;
                                i9 = iIntValue;
                                iIsoColorPrimariesToColorSpace2 = i45;
                                iIsoTransferCharacteristicsToColorTransfer2 = i46;
                            }
                            i17 = i3;
                            stsdData2 = stsdData;
                            position = i7 + i24;
                            iIntValue = i9;
                            drmInitDataCopyWithSchemeType = drmInitData2;
                            str3 = str2;
                            i23 = i8;
                            h265VpsData2 = h265VpsData;
                            i16 = i2;
                        } else {
                            int i47 = i20;
                            if (i25 == 1685480259 || i25 == 1685485123) {
                                drmInitData2 = drmInitDataCopyWithSchemeType;
                                list = listBuildVp9CodecPrivateInitializationData;
                                i9 = iIntValue;
                                i10 = i47;
                                i11 = i19;
                                i12 = i18;
                                iIsoColorPrimariesToColorSpace = i45;
                                iIsoTransferCharacteristicsToColorTransfer = i46;
                                DolbyVisionConfig dolbyVisionConfig = DolbyVisionConfig.parse(parsableByteArray);
                                if (dolbyVisionConfig != null) {
                                    String str9 = dolbyVisionConfig.codecs;
                                    str4 = MimeTypes.VIDEO_DOLBY_VISION;
                                    str5 = str9;
                                }
                            } else if (i25 == 1987076931) {
                                ExtractorUtil.checkContainerInput(str4 == null, null);
                                String str10 = iIntValue == 1987063864 ? MimeTypes.VIDEO_VP8 : MimeTypes.VIDEO_VP9;
                                parsableByteArray.setPosition(position2 + 12);
                                byte unsignedByte = (byte) parsableByteArray.readUnsignedByte();
                                byte unsignedByte2 = (byte) parsableByteArray.readUnsignedByte();
                                int unsignedByte3 = parsableByteArray.readUnsignedByte();
                                i18 = unsignedByte3 >> 4;
                                i9 = iIntValue;
                                byte b = (byte) ((unsignedByte3 >> 1) & 7);
                                if (str10.equals(MimeTypes.VIDEO_VP9)) {
                                    listBuildVp9CodecPrivateInitializationData = CodecSpecificDataUtil.buildVp9CodecPrivateInitializationData(unsignedByte, unsignedByte2, (byte) i18, b);
                                }
                                boolean z2 = (unsignedByte3 & 1) != 0;
                                int unsignedByte4 = parsableByteArray.readUnsignedByte();
                                int unsignedByte5 = parsableByteArray.readUnsignedByte();
                                iIsoColorPrimariesToColorSpace2 = ColorInfo.isoColorPrimariesToColorSpace(unsignedByte4);
                                int i48 = z2 ? 1 : 2;
                                iIsoTransferCharacteristicsToColorTransfer2 = ColorInfo.isoTransferCharacteristicsToColorTransfer(unsignedByte5);
                                str4 = str10;
                                drmInitData2 = drmInitDataCopyWithSchemeType;
                                i19 = i18;
                                i8 = i48;
                                h265VpsData = h265VpsData4;
                                listOf = listBuildVp9CodecPrivateInitializationData;
                                i20 = i47;
                                i17 = i3;
                                stsdData2 = stsdData;
                                position = i7 + i24;
                                iIntValue = i9;
                                drmInitDataCopyWithSchemeType = drmInitData2;
                                str3 = str2;
                                i23 = i8;
                                h265VpsData2 = h265VpsData;
                                i16 = i2;
                            } else {
                                i9 = iIntValue;
                                if (i25 == 1635135811) {
                                    int i49 = i24 - 8;
                                    byte[] bArr = new byte[i49];
                                    parsableByteArray.readBytes(bArr, 0, i49);
                                    listOf = ImmutableList.of(bArr);
                                    parsableByteArray.setPosition(position2 + 8);
                                    ColorInfo av1c = parseAv1c(parsableByteArray);
                                    int i50 = av1c.lumaBitdepth;
                                    int i51 = av1c.chromaBitdepth;
                                    int i52 = av1c.colorSpace;
                                    int i53 = av1c.colorRange;
                                    iIsoTransferCharacteristicsToColorTransfer2 = av1c.colorTransfer;
                                    i18 = i50;
                                    drmInitData2 = drmInitDataCopyWithSchemeType;
                                    i19 = i51;
                                    iIsoColorPrimariesToColorSpace2 = i52;
                                    i8 = i53;
                                    str4 = MimeTypes.VIDEO_AV1;
                                    h265VpsData = h265VpsData4;
                                } else if (i25 == 1668050025) {
                                    if (byteBufferAllocateHdrStaticInfo == null) {
                                        byteBufferAllocateHdrStaticInfo = allocateHdrStaticInfo();
                                    }
                                    ByteBuffer byteBuffer = byteBufferAllocateHdrStaticInfo;
                                    byteBuffer.position(21);
                                    byteBuffer.putShort(parsableByteArray.readShort());
                                    byteBuffer.putShort(parsableByteArray.readShort());
                                    byteBufferAllocateHdrStaticInfo = byteBuffer;
                                    drmInitData2 = drmInitDataCopyWithSchemeType;
                                    listOf = listBuildVp9CodecPrivateInitializationData;
                                    h265VpsData = h265VpsData4;
                                    iIsoColorPrimariesToColorSpace2 = i45;
                                    iIsoTransferCharacteristicsToColorTransfer2 = i46;
                                } else if (i25 == 1835295606) {
                                    if (byteBufferAllocateHdrStaticInfo == null) {
                                        byteBufferAllocateHdrStaticInfo = allocateHdrStaticInfo();
                                    }
                                    ByteBuffer byteBuffer2 = byteBufferAllocateHdrStaticInfo;
                                    short s = parsableByteArray.readShort();
                                    short s2 = parsableByteArray.readShort();
                                    short s3 = parsableByteArray.readShort();
                                    short s4 = parsableByteArray.readShort();
                                    int i54 = i19;
                                    short s5 = parsableByteArray.readShort();
                                    int i55 = i18;
                                    short s6 = parsableByteArray.readShort();
                                    drmInitData2 = drmInitDataCopyWithSchemeType;
                                    short s7 = parsableByteArray.readShort();
                                    short s8 = parsableByteArray.readShort();
                                    long unsignedInt = parsableByteArray.readUnsignedInt();
                                    long unsignedInt2 = parsableByteArray.readUnsignedInt();
                                    byteBuffer2.position(1);
                                    byteBuffer2.putShort(s5);
                                    byteBuffer2.putShort(s6);
                                    byteBuffer2.putShort(s);
                                    byteBuffer2.putShort(s2);
                                    byteBuffer2.putShort(s3);
                                    byteBuffer2.putShort(s4);
                                    byteBuffer2.putShort(s7);
                                    byteBuffer2.putShort(s8);
                                    byteBuffer2.putShort((short) (unsignedInt / 10000));
                                    byteBuffer2.putShort((short) (unsignedInt2 / 10000));
                                    byteBufferAllocateHdrStaticInfo = byteBuffer2;
                                    h265VpsData = h265VpsData4;
                                    i19 = i54;
                                    i18 = i55;
                                    iIsoColorPrimariesToColorSpace2 = i45;
                                    iIsoTransferCharacteristicsToColorTransfer2 = i46;
                                    listOf = listBuildVp9CodecPrivateInitializationData;
                                    i20 = i47;
                                } else {
                                    drmInitData2 = drmInitDataCopyWithSchemeType;
                                    list = listBuildVp9CodecPrivateInitializationData;
                                    i10 = i47;
                                    i11 = i19;
                                    i12 = i18;
                                    if (i25 == 1681012275) {
                                        ExtractorUtil.checkContainerInput(str4 == null, null);
                                        h265VpsData = h265VpsData4;
                                        i19 = i11;
                                        i18 = i12;
                                        str4 = str2;
                                    } else if (i25 == 1702061171) {
                                        ExtractorUtil.checkContainerInput(str4 == null, null);
                                        esdsFromParent = parseEsdsFromParent(parsableByteArray, position2);
                                        String str11 = esdsFromParent.mimeType;
                                        byte[] bArr2 = esdsFromParent.initializationData;
                                        listOf = bArr2 != null ? ImmutableList.of(bArr2) : list;
                                        str4 = str11;
                                        h265VpsData = h265VpsData4;
                                        i19 = i11;
                                        i18 = i12;
                                        iIsoColorPrimariesToColorSpace2 = i45;
                                        iIsoTransferCharacteristicsToColorTransfer2 = i46;
                                        i20 = i10;
                                    } else {
                                        if (i25 == 1651798644) {
                                            btrtFromParent = parseBtrtFromParent(parsableByteArray, position2);
                                        } else if (i25 == 1885434736) {
                                            paspFromParent = parsePaspFromParent(parsableByteArray, position2);
                                            h265VpsData = h265VpsData4;
                                            i19 = i11;
                                            i18 = i12;
                                            iIsoColorPrimariesToColorSpace2 = i45;
                                            iIsoTransferCharacteristicsToColorTransfer2 = i46;
                                            listOf = list;
                                            i20 = i10;
                                            z = true;
                                            i17 = i3;
                                            stsdData2 = stsdData;
                                            position = i7 + i24;
                                            iIntValue = i9;
                                            drmInitDataCopyWithSchemeType = drmInitData2;
                                            str3 = str2;
                                            i23 = i8;
                                            h265VpsData2 = h265VpsData;
                                            i16 = i2;
                                        } else if (i25 == 1937126244) {
                                            projFromParent = parseProjFromParent(parsableByteArray, position2, i24);
                                        } else if (i25 == 1936995172) {
                                            int unsignedByte6 = parsableByteArray.readUnsignedByte();
                                            parsableByteArray.skipBytes(3);
                                            if (unsignedByte6 == 0) {
                                                int unsignedByte7 = parsableByteArray.readUnsignedByte();
                                                if (unsignedByte7 == 0) {
                                                    i10 = 0;
                                                } else if (unsignedByte7 == 1) {
                                                    i10 = 1;
                                                } else if (unsignedByte7 == 2) {
                                                    i10 = 2;
                                                } else if (unsignedByte7 == 3) {
                                                    i10 = 3;
                                                }
                                            }
                                        } else {
                                            if (i25 == 1634760259) {
                                                int i56 = i24 - 12;
                                                byte[] bArr3 = new byte[i56];
                                                parsableByteArray.setPosition(position2 + 12);
                                                parsableByteArray.readBytes(bArr3, 0, i56);
                                                listOf = ImmutableList.of(bArr3);
                                                ColorInfo apvc = parseApvc(new ParsableByteArray(bArr3));
                                                int i57 = apvc.lumaBitdepth;
                                                int i58 = apvc.chromaBitdepth;
                                                int i59 = apvc.colorSpace;
                                                int i60 = apvc.colorRange;
                                                iIsoTransferCharacteristicsToColorTransfer2 = apvc.colorTransfer;
                                                i18 = i57;
                                                i19 = i58;
                                                iIsoColorPrimariesToColorSpace2 = i59;
                                                i8 = i60;
                                                str4 = MimeTypes.VIDEO_APV;
                                                h265VpsData = h265VpsData4;
                                                i20 = i10;
                                            } else if (i25 == 1668246642) {
                                                iIsoColorPrimariesToColorSpace = i45;
                                                iIsoTransferCharacteristicsToColorTransfer = i46;
                                                if (iIsoColorPrimariesToColorSpace == -1 && iIsoTransferCharacteristicsToColorTransfer == -1) {
                                                    int i61 = parsableByteArray.readInt();
                                                    if (i61 == TYPE_nclx || i61 == TYPE_nclc) {
                                                        int unsignedShort3 = parsableByteArray.readUnsignedShort();
                                                        int unsignedShort4 = parsableByteArray.readUnsignedShort();
                                                        parsableByteArray.skipBytes(2);
                                                        boolean z3 = i24 == 19 && (parsableByteArray.readUnsignedByte() & 128) != 0;
                                                        iIsoColorPrimariesToColorSpace = ColorInfo.isoColorPrimariesToColorSpace(unsignedShort3);
                                                        int i62 = z3 ? 1 : 2;
                                                        iIsoTransferCharacteristicsToColorTransfer = ColorInfo.isoTransferCharacteristicsToColorTransfer(unsignedShort4);
                                                        i8 = i62;
                                                    } else {
                                                        Log.w(TAG, "Unsupported color type: " + Mp4Box.getBoxTypeString(i61));
                                                    }
                                                }
                                            } else {
                                                iIsoColorPrimariesToColorSpace = i45;
                                                iIsoTransferCharacteristicsToColorTransfer = i46;
                                            }
                                        }
                                        h265VpsData = h265VpsData4;
                                        i19 = i11;
                                        i18 = i12;
                                    }
                                    iIsoColorPrimariesToColorSpace2 = i45;
                                    iIsoTransferCharacteristicsToColorTransfer2 = i46;
                                    listOf = list;
                                    i20 = i10;
                                }
                                i20 = i47;
                                i17 = i3;
                                stsdData2 = stsdData;
                                position = i7 + i24;
                                iIntValue = i9;
                                drmInitDataCopyWithSchemeType = drmInitData2;
                                str3 = str2;
                                i23 = i8;
                                h265VpsData2 = h265VpsData;
                                i16 = i2;
                            }
                            i19 = i11;
                            i18 = i12;
                            listOf = list;
                            iIsoColorPrimariesToColorSpace2 = iIsoColorPrimariesToColorSpace;
                            iIsoTransferCharacteristicsToColorTransfer2 = iIsoTransferCharacteristicsToColorTransfer;
                            h265VpsData = h265VpsData4;
                            i20 = i10;
                            i17 = i3;
                            stsdData2 = stsdData;
                            position = i7 + i24;
                            iIntValue = i9;
                            drmInitDataCopyWithSchemeType = drmInitData2;
                            str3 = str2;
                            i23 = i8;
                            h265VpsData2 = h265VpsData;
                            i16 = i2;
                        }
                    }
                }
                i17 = i3;
                stsdData2 = stsdData;
                position = i7 + i24;
                iIntValue = i9;
                drmInitDataCopyWithSchemeType = drmInitData2;
                str3 = str2;
                i23 = i8;
                h265VpsData2 = h265VpsData;
                i16 = i2;
            }
            i17 = i3;
            stsdData2 = stsdData;
            position = i7 + i24;
            iIntValue = i9;
            drmInitDataCopyWithSchemeType = drmInitData2;
            str3 = str2;
            i23 = i8;
            h265VpsData2 = h265VpsData;
            i16 = i2;
        }
        DrmInitData drmInitData3 = drmInitDataCopyWithSchemeType;
        List<byte[]> list4 = listOf;
        int i63 = i20;
        int i64 = iIsoColorPrimariesToColorSpace2;
        int i65 = i23;
        int i66 = iIsoTransferCharacteristicsToColorTransfer2;
        int i67 = i19;
        int i68 = i18;
        if (str4 == null) {
            return;
        }
        Format.Builder colorInfo = new Format.Builder().setId(i4).setSampleMimeType(str4).setCodecs(str5).setWidth(unsignedShort).setHeight(unsignedShort2).setPixelWidthHeightRatio(paspFromParent).setRotationDegrees(i5).setProjectionData(projFromParent).setStereoMode(i63).setInitializationData(list4).setMaxNumReorderSamples(i21).setMaxSubLayers(i22).setDrmInitData(drmInitData3).setLanguage(str).setColorInfo(new ColorInfo.Builder().setColorSpace(i64).setColorRange(i65).setColorTransfer(i66).setHdrStaticInfo(byteBufferAllocateHdrStaticInfo != null ? byteBufferAllocateHdrStaticInfo.array() : null).setLumaBitdepth(i68).setChromaBitdepth(i67).build());
        if (btrtFromParent != null) {
            colorInfo.setAverageBitrate(Ints.m(btrtFromParent.avgBitrate)).setPeakBitrate(Ints.m(btrtFromParent.maxBitrate));
        } else if (esdsFromParent != null) {
            colorInfo.setAverageBitrate(Ints.m(esdsFromParent.bitrate)).setPeakBitrate(Ints.m(esdsFromParent.peakBitrate));
        }
        stsdData.format = colorInfo.build();
    }

    @Nullable
    private static Metadata parseXyz(ParsableByteArray parsableByteArray) {
        short s = parsableByteArray.readShort();
        parsableByteArray.skipBytes(2);
        String string = parsableByteArray.readString(s);
        int iMax = Math.max(string.lastIndexOf(43), string.lastIndexOf(45));
        try {
            return new Metadata(new Mp4LocationData(Float.parseFloat(string.substring(0, iMax)), Float.parseFloat(string.substring(iMax, string.length() - 1))));
        } catch (IndexOutOfBoundsException | NumberFormatException unused) {
            return null;
        }
    }
}
