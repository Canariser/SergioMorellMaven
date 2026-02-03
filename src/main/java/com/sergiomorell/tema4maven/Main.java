package com.sergiomorell.tema4maven;

import com.github.lalyos.jfiglet.FigletFont;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() throws IOException {
        String texto = "Sergio Morell";
        String banner = FigletFont.convertOneLine(texto);
        System.out.println(banner);
        List<String> lineas = new ArrayList<>();
        int yOffset = 20;
        int delay = 100;

        lineas.add(banner);
        lineas.add("Sergio Morell Costanzo");
        lineas.add("Mi Currículum Vitae");
        lineas.add("Nombre: Sergio Morell");
        lineas.add("Naciemiento: SC de Tenerife");
        lineas.add("Estudios: IT de Teleco");
        lineas.add("Trabajo: SopraSteria, 10 años");
        lineas.add("Trabajo: Profesor de FP");
        lineas.add("Idiomas: B2 inglés, B2 francés");
        lineas.add("Cursos: SQL, cobol, java");
        lineas.add("Carnet de conducir");
        lineas.add("Vehículo propio");

        Screen screen = new DefaultTerminalFactory().createScreen();
        screen.startScreen();
        screen.setCursorPosition(null);

        // LLAMADA AL METODO
        do{
            drawFrame(screen, lineas, yOffset);
            try {
                Thread.sleep(delay);
            } catch (InterruptedException ignored) {}
            yOffset--;
        }while(yOffset>-lineas.size());
    }

    private static void drawFrame(Screen screen, List<String> lines, int yOffset) throws IOException {
        TerminalSize size = screen.getTerminalSize();
        int width = size.getColumns();
        int height = size.getRows();

        screen.clear();
        TextGraphics tg = screen.newTextGraphics();

        for (int i = 0; i < lines.size(); i++) {
            int y = yOffset + i;
            if (y < 0 || y >= height) continue;

            String line = lines.get(i);

// Centrado horizontal (opcional, pero queda mejor)
            int x = Math.max(0, (width - line.length()) / 2);
            if (x >= width) continue;

// Recorte simple si se sale por la derecha
            String visible = (line.length() > width) ? line.substring(0, width) : line;
            tg.putString(x, y, visible);
        }
        screen.refresh();
    }
}
