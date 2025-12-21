import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;

public class PDFManager {
    public final static int LOWER_BOUND_LINES = 5;
    public final static int UPPER_BOUND_LINES = 44;
    public final static PDType1Font FONT = new PDType1Font(Standard14Fonts.FontName.HELVETICA);
    public final static int MAX_LENGTH = 200;
    public final static int FONT_SIZE = 11;
    public final static int MARGIN_CALC_NUM = 1000;
    public final static float MIN_LEFT_OFFSET = 0;
    public final static float MIN_BOTTOM_OFFSET = 800;
    public final static float MAX_LEFT_OFFSET = 300;
    public final static float MAX_BOTTOM_OFFSET = 200;
    public final static double MIN_LINE_HEIGHT = 3;
    public final static double MAX_LINE_HEIGHT = 20;



    public PDFManager(String content, String path) throws IOException {
        PDDocument document = new PDDocument();
        int counter = 0;
        Random r = new Random();
        int maxNumLines = r.nextInt(LOWER_BOUND_LINES, UPPER_BOUND_LINES);
        PDPageContentStream contentStream = newPage(document);
        contentStream.setLeading((float) r.nextDouble(MIN_LINE_HEIGHT, MAX_LINE_HEIGHT));
        for (String line : wrappingText(content)) {
            contentStream.showText(line);
            contentStream.newLine();
            counter++;
            if (counter > maxNumLines) {
                counter = 0;
                contentStream = newPage(document);
            }
        }
        contentStream.endText();
        contentStream.close();
        if (!Objects.equals(path, "")) {
            try {
                document.save(path);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        document.close();
    }

    private PDPageContentStream newPage(PDDocument document) throws IOException {
        Random r = new Random();
        int maxNumLines = r.nextInt(LOWER_BOUND_LINES, UPPER_BOUND_LINES);
        PDPage page = new PDPage();
        document.addPage(page);
        PDPageContentStream contentStream = new PDPageContentStream(document, page);
        contentStream.beginText();
        contentStream.newLineAtOffset(r.nextFloat(MIN_LEFT_OFFSET, MAX_LEFT_OFFSET), r.nextFloat(MIN_BOTTOM_OFFSET, MAX_BOTTOM_OFFSET));
        contentStream.setFont(FONT, FONT_SIZE);
        contentStream.setLeading((float) r.nextDouble(MIN_LINE_HEIGHT, MAX_LINE_HEIGHT));
        return contentStream;
    }

    private List<String> wrappingText(String content) throws IOException {
        List<String> listLines = new ArrayList<>();
        String[] divideNewLine = content.split("\n");
        for (String newLine : divideNewLine) {
            String[] individualWords = newLine.split(" ");
            StringBuilder line = new StringBuilder();
            for (String word : individualWords) {
                if ((FONT.getStringWidth(line + word) / MARGIN_CALC_NUM * FONT_SIZE) > MAX_LENGTH) {
                    listLines.add(String.valueOf(line));
                    line = new StringBuilder(word);
                } else {
                    if (line.isEmpty()) {
                        line.append(word);
                    } else {
                        line.append(" ").append(word);
                    }
                }
            }
            listLines.add(String.valueOf(line));
        }
        return listLines;
    }


}
