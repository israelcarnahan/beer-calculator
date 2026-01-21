import assert from 'node:assert/strict'; import { DEFAULT_CONSTANTS, convert } from '../src/beerConverter.mjs';
function close(a,b,eps=1e-6){assert.ok(Math.abs(a-b)<=eps,`Expected ${b}, got ${a}`)}
close(convert(1,"Brewers Barrel (BB)","Hectolitre (hL)"),163.659157/100);
close(convert(3,"Brewers Barrel (BB)","Pint (imp)"),3*288);
const v=convert(5,"50L Keg","Brewers Barrel (BB)",{period:"Per Week -> Year"}); close(v,(5*50*52)/DEFAULT_CONSTANTS["Brewers Barrel (BB)"]);
close(convert(100,"Litre (L)","Hectolitre (hL)",{period:"Per Month -> Year"}),12); console.log("All tests passed ✔");