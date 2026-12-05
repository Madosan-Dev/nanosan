package com.madosan;

import java.io.IOException;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.terminal.*;

public class Main {
    public static void main(String[] args) {
        try (Terminal terminal = new DefaultTerminalFactory().createTerminal()) {
            terminal.putCharacter('H');
            terminal.putCharacter('e');
            terminal.putCharacter('l');
            terminal.putCharacter('l');
            terminal.putCharacter('o');
            terminal.putCharacter('W');
            terminal.putCharacter('o');
            terminal.putCharacter('r');
            terminal.putCharacter('l');
            terminal.putCharacter('d');
            terminal.flush();

            boolean running = true;
            while (running) {
                KeyStroke key = terminal.readInput(); // trava aqui esperando uma tecla

                if (key.getKeyType() == KeyType.Escape ||
                        (key.isCtrlDown() && Character.valueOf('x').equals(key.getCharacter()))) {
                    running = false;
                }
            }

            terminal.exitPrivateMode();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
