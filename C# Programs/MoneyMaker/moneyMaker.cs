using System;

namespace MoneyMaker
{
  class MainClass
  {
    public static void Main(string[] args)
    {
      Console.WriteLine("Welcome to Money Maker!");
      Console.WriteLine("Please enter the amount to convert: ");
      string res = Console.ReadLine();
      double balance = Convert.ToDouble(res);
      Console.WriteLine($"{balance} cents is equal to...");

      double gold = 10;
      double silver = 5;

      double goldCoins = Math.Floor(balance / gold);
      double remainder = balance % gold;
      double silverCoins = Math.Floor(remainder / silver);
      remainder = remainder % silver;

      Console.WriteLine($"Gold coins: {goldCoins}");
      Console.WriteLine($"Silver coins: {silverCoins}");
      Console.WriteLine($"Bronze coins: {remainder}");
    }
  }
}
