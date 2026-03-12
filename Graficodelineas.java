String[] dias = {
"11Feb","12Feb","13Feb","14Feb","15Feb","16Feb","17Feb","18Feb","19Feb","20Feb",
"21Feb","22Feb","23Feb","24Feb","25Feb","26Feb","27Feb","28Feb",
"1Mar","2Mar","3Mar","4Mar","5Mar","6Mar","7Mar","8Mar","9Mar","10Mar","11Mar"
};

float[] precios = {
64.6, 62.8, 62.9, 63.1, 63.4, 63.7, 62.8, 63.5, 63.9, 64.2,
64.6, 65.1, 65.8, 66.1, 66.7, 67.2, 67.8, 68.4,
70.5, 72.1, 74.3, 76.9, 78.4, 82.3, 90.2, 100.1, 98.7, 95.4, 92.8
};

void setup() {
  size(1200, 500);
}

void draw() {
  background(255);

  stroke(0);
  line(80, 420, 1140, 420);
  line(80, 60, 80, 420);

  float maxP = max(precios);
  float minP = min(precios);

  stroke(0, 0, 255);
  strokeWeight(2);
  noFill();

  beginShape();
  for (int i = 0; i < precios.length; i++) {
    float x = map(i, 0, precios.length-1, 80, 1140);
    float y = map(precios[i], minP, maxP, 420, 60);
    vertex(x, y);
  }
  endShape();

  fill(255, 0, 0);
  noStroke();
  textSize(10);

  for (int i = 0; i < precios.length; i++) {
    float x = map(i, 0, precios.length-1, 80, 1140);
    float y = map(precios[i], minP, maxP, 420, 60);

    ellipse(x, y, 6, 6);
    fill(0);
    text(precios[i], x, y-12);
    fill(255, 0, 0);
  }

  fill(0);
  textSize(8);
  textAlign(CENTER);

  for (int i = 0; i < dias.length; i++) {
    float x = map(i, 0, dias.length-1, 80, 1140);
    text(dias[i], x, 435);
  }

  textAlign(RIGHT);
  for (int i = 0; i <= 5; i++) {
    float val = lerp(minP, maxP, i/5.0);
    float y = map(val, minP, maxP, 420, 60);

    stroke(0);
    line(75, y, 80, y);

    fill(0);
    text(nf(val, 0, 0), 70, y+4);
  }
}
