package kr.dogfoot.hwp2hwpx.error;

import kr.dogfoot.hwp2hwpx.Hwp2Hwpx;
import kr.dogfoot.hwplib.object.HWPFile;
import kr.dogfoot.hwplib.reader.HWPReader;
import kr.dogfoot.hwpxlib.object.HWPXFile;
import kr.dogfoot.hwpxlib.writer.HWPXWriter;
import org.junit.Test;

public class Test_20260609 {
    @Test
    public void testV0() throws Exception {
        convertIfExists("input/format_error_v0.hwp", "output/format_error_v0.hwpx");
    }

    @Test
    public void testV1() throws Exception {
        convertIfExists("input/format_error_v1.hwp", "output/format_error_v1.hwpx");
    }

    private void convertIfExists(String inputPath, String outputPath) throws Exception {
        java.io.File file = new java.io.File(inputPath);
        if (!file.exists()) {
            return;
        }

        HWPFile fromFile = HWPReader.fromFile(file.getPath());
        HWPXFile toFile = Hwp2Hwpx.toHWPX(fromFile);
        HWPXWriter.toFilepath(toFile, outputPath);
    }
}
