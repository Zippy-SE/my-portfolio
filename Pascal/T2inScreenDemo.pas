program T2PinScreenDemo;

uses
  Crt;

var
  I, LineCount, DigitCount, DecreaseBy: Integer;
  DelayAmount: Integer;

begin
  Randomize;
  DelayAmount := 25;

  ClrScr;

  Writeln('PPPPP IIIIIII N N');
  Delay(DelayAmount);
  Writeln('P   PP    I   NN N   IDENTIFICATION');
  Delay(DelayAmount);
  Writeln('P   PP    I   N NN');
  Delay(DelayAmount);
  Writeln('PPPPP     I   N  N   PROGRAM');
  Delay(DelayAmount);
  Writeln('P         I   N  NN');
  Delay(DelayAmount);
  Writeln('P      IIIIIII N   N');

  Writeln;
  Write('Strike a key when ready ...');
  ReadKey;

  Writeln;
  Writeln;
  Writeln('12345678901234567890123457890123456780');

  LineCount := 0;
  DigitCount := 38;
  DecreaseBy := 1;

  while DigitCount > 4 do
  begin
    for I := 1 to DigitCount do
      Write(Random(10));

    Writeln;
    Delay(DelayAmount);

    LineCount := LineCount + 1;

    if LineCount = 5 then
    begin
      LineCount := 0;
      DigitCount := DigitCount - DecreaseBy;

      if DecreaseBy = 1 then
        DecreaseBy := 2
      else
        DecreaseBy := 1;
    end;
  end;

  for I := 1 to 10 do
  begin
    Writeln('9003');
    Delay(DelayAmount);
  end;

  Writeln;
  Writeln('PIN IDENTIFICATION NUMBER: 9003');
  Writeln;
  Write('A>');
  ReadKey;
end.