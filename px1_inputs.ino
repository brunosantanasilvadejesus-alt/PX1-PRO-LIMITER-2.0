// EX – PX1 PRO LIMITED. Somente usar após adaptar os sinais para 0–3,3 V!
const int buttonPins[8] = {13, 14, 16, 17, 18, 19, 21, 22};
int previous[8];
void setup() {
  Serial.begin(115200);
  for (int i=0; i<8; i++) {
    pinMode(buttonPins[i], INPUT_PULLUP);
    previous[i] = digitalRead(buttonPins[i]);
  }
  Serial.println("EX_PX1_READY");
}
void loop() {
  for (int i=0; i<8; i++) {
    int now = digitalRead(buttonPins[i]);
    if (now != previous[i]) {
      delay(20);
      now = digitalRead(buttonPins[i]);
      if (now != previous[i]) {
        previous[i] = now;
        Serial.print("BTN,"); Serial.print(i+1); Serial.print(",");
        Serial.println(now == LOW ? "PRESSED" : "RELEASED");
      }
    }
  }
}
