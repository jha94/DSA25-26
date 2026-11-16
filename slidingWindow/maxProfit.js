const maxProfit = (prices) => {
  if (prices.length < 2) return 0;
  let minPrice = prices[0];
  let maxProfilt = 0;
  for (let index = 0; index < prices.length; index++) {
    minPrice = Math.min(minPrice, prices[index]);
    maxProfilt = Math.max(maxProfilt, prices[index] - minPrice);
  }
  return maxProfilt;
};
console.log(maxProfit([10, 8, 7, 5, 2]));
