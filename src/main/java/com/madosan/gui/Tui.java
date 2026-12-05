package com.madosan.gui;

import java.io.IOException;
import java.util.List;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.Terminal;

public class Tui {
    public void start(Terminal terminal, List<String> lines, String fileName) throws IOException {
        Screen screen = new TerminalScreen(terminal);
        screen.startScreen();

        TextGraphics tg = screen.newTextGraphics();
        int cursorRow = 1;
        boolean running = true;

        while (running) {
            screen.clear();

            for (int i = 0; i < lines.size(); i++) {
                // 1. Desenha o número da linha em cinza
                tg.setForegroundColor(TextColor.ANSI.BLACK_BRIGHT);
                tg.setBackgroundColor(TextColor.ANSI.DEFAULT);
                tg.putString(0, i, String.format("%3d | ", i + 1));

                // 2. Define a cor ANTES de desenhar o texto da linha
                if (i == cursorRow) {
                    tg.setBackgroundColor(TextColor.ANSI.BLUE);
                    tg.setForegroundColor(TextColor.ANSI.WHITE);
                } else {
                    tg.setBackgroundColor(TextColor.ANSI.DEFAULT);
                    tg.setForegroundColor(TextColor.ANSI.DEFAULT);
                }

                tg.putString(6, i, lines.get(i));
            }

            // Posiciona o cursor do terminal no início do texto da linha atual
            screen.setCursorPosition(new TerminalPosition(6, cursorRow));
            screen.refresh();

            // Espera uma tecla
            KeyStroke key = screen.readInput();
            if (key.getKeyType() == KeyType.Escape ||
                    (key.isCtrlDown() && Character.valueOf('x').equals(key.getCharacter()))) {
                running = false;
            } else if (key.getKeyType() == KeyType.ArrowDown && cursorRow < lines.size() - 1) {
                cursorRow++;
            } else if (key.getKeyType() == KeyType.ArrowUp && cursorRow > 0) {
                cursorRow--;
            }
        }
    }
}
