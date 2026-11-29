# EX – PX1 PRO LIMITED
Projeto inicial Android + ESP32.

Inclui:
- App Android Kotlin com interface escura e detalhes laranja.
- Quatro canais com controles independentes de liga/desliga, crossover, frequência, ganho, delay e limitador.
- Equalizador global de 15 bandas.
- Estrutura inicial de firmware ESP32 para leitura de oito entradas.

IMPORTANTE: este pacote ainda não é um controlador validado do Expert PX1 Pro Limited. O protocolo/comandos internos do processador ainda precisam ser descobertos. A interface e os exemplos são uma base de desenvolvimento.

SEGURANÇA: não ligue os fios do processador diretamente às GPIOs. A ESP32 aceita no máximo 3,3 V. Confirme tensão e GND e use adaptação/proteção apropriada. O encoder que apresentou cerca de 11 V não pode ir direto à ESP32.

Para abrir: extraia o ZIP e abra a pasta EX_PX1_PRO_LIMITED no Android Studio (File > Open).
Para gerar APK: Build > Build Bundle(s) / APK(s) > Build APK(s).
