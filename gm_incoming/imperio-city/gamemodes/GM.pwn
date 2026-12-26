//~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
//
//                             CREDITOS AO
//                              DEVSCRIPT
//
//~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~



//~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
#include <a_samp>
#include <DOF2>
#include <zcmd>
#include <Dini>
#include <sscanf2>
#include <streamer>
#include <float>

// Pontos permanentes fornecidos para lojas; nao alteram scriptfiles de portas existentes.
#define MUNDO_LOJAS_FIXAS_IC (20050)
enum TipoPontoFixoIC { FixNome[24], FixInterior, Float:FixX, Float:FixY, Float:FixZ, Float:FixR }
new const TipoFixoIC[][TipoPontoFixoIC] = {
    {"24/7", 1, 893.5413, 19.5340, 1012.0000, 348.3888},
    {"Loja de roupas", 13, 284.4792, 743.5560, 1012.0000, 358.5301},
    {"Lanchonete", 20, 1593.4608, -898.0567, 2067.1372, 1.8263},
    {"Loja de armas", 17, -1543.0578, -369.0581, 1835.8964, 353.8605},
    {"Hospital", 1, 22.7696, 887.8915, 1012.0000, 1.8340},
    {"Hospital", 1, 62.6692, 903.9817, 1012.0000, 87.7894},
    {"Delegacia", 16, 1369.2572, -1121.7667, 1395.0388, 2.2490},
    {"Loja de motos", 3, 1028.7460, 91.7794, 1012.0000, 355.8312},
    {"Banco", 7, 13.0534, 1998.5714, 1012.0000, 352.7652},
    {"Autoescola", 19, -1105.5194, 739.5156, 1926.7508, 354.8240},
    {"Concessionaria baixa", 34, -1072.3255, -1604.3505, 2012.5439, 358.8082},
    {"Igreja", 11, 1069.9016, 159.7323, 996.4529, 89.9315},
    {"Mina", 9, 837.2532, 7.8550, 1012.0000, 357.1980},
    {"Mafia da mina", 12, -1162.8400, 870.1801, 1007.0000, 349.9721},
    {"Mafia do litoral", 10, -1275.7398, -167.5226, 1007.0000, 352.1889},
    {"Leilao de carros", 13, 734.0267, 283.4544, 1012.0000, 359.1343},
    {"Posto", 42, 1491.4648, 985.3939, 1862.0014, 351.8979},
    {"Exercito", 3, 92.2175, 1027.0716, 1012.0000, 2.2314},
    {"Refeitorio", 5, 829.9033, 466.2355, 1012.0000, 0.1780},
    {"Concessionaria Premium", 51, 1706.7579, -298.2106, 1885.0800, 185.3608},
    {"Leilao", 14, -1162.3619, -1098.1226, 1007.0000, 89.6501},
    {"Midia Massa", 24, 1011.6654, -1599.2395, 1930.8668, 352.6405},
    {"Concessionaria media", 7, 2001.4909, 3.0641, 1012.0000, 350.7461},
    {"Cassino", 53, -153.7192, 1802.8424, 2015.1640, 0.9159},
    {"Presidio", 9, 1732.1435, 1109.6451, 2159.9201, 358.1699}
};
enum PortaFixaIC { FTipo, Float:FX, Float:FY, Float:FZ, Float:FR }
new const FixaIC[][PortaFixaIC] = {
    {1, -1015.3524, -2613.4470, 32.8513, 8.3843}, // loja de roupa prf
    {2, -968.3939, -2603.5642, 32.8513, 12.7396}, // loja de comida prf
    {0, -1056.4730, -2622.5549, 32.8513, 10.4701}, // 24.7 prf
    {2, -1117.8918, -2613.0288, 32.9072, 80.5974}, // loja de comida prf
    {0, -858.7107, -1944.4566, 54.3329, 87.3506}, // 24.7 prf
    {3, -907.1688, -1852.7945, 54.3391, 265.9808}, // loja de arma prf
    {2, -907.0825, -1886.7044, 54.3329, 220.1601}, // loja de comida prf
    {1, -935.9217, -1808.8066, 54.3391, 357.9798}, // loja de roupa prf
    {0, -973.1528, -1808.7628, 54.3391, 354.4569}, // 24.7 prf
    {3, -1439.7536, -1614.1347, 54.3393, 345.9914}, // loja de arma  prf
    {2, -1363.4492, -1532.5882, 54.3393, 43.9165}, // loja de comida prf
    {0, -1382.6444, -1533.3284, 54.3393, 5.1944}, // 24.7 prf
    {0, -1510.6524, -1492.3255, 54.3378, 0.0000}, // 24.7 prf
    {2, -1650.4641, -1243.8063, 68.3899, 263.7429}, // loja de comida prf
    {1, 172.3174, -152.4005, 1.5781, 133.9910}, // loja de roupas prf
    {2, 212.6438, -202.4647, 1.5781, 354.8839}, // loja de comidas prf
    {3, 242.7425, -178.3392, 1.5781, 269.3259}, // loja de arma prf
    {0, 254.4724, -62.4704, 1.5781, 355.5175}, // 24.7 prf
    {0, 1256.7233, 275.4529, 19.5546, 337.1534}, // 24.7 prf
    {0, 1354.0421, 207.7432, 19.7578, 154.0208}, // 24.7 prf
    {2, 1367.1591, 248.5575, 19.5546, 242.7197}, // loja de comida prf
    {3, 1356.8214, 307.6759, 19.7500, 335.0453}, // loja de arma prf
    {1, 1294.9947, 288.2013, 19.5546, 61.7158}, // loja de roupa prf
    {0, 1399.0201, 417.3150, 20.1266, 152.1217}, // 24.7  prf
    {6, 626.1948, -1406.1955, 6.6357, 91.6039}, // departamento policia prf
    {0, 789.5988, -1402.0173, 2.7941, 206.1964}, // 24.7 prf
    {4, 871.4406, -1918.4929, 2.5686, 179.6672}, // hospital porta 1 prf
    {5, 849.8148, -1935.0778, 2.5686, 0.0197}, // hospital porta 2 prf
    {2, 892.8709, -1816.4355, 2.4438, 357.2674}, // pizzaria prf
    {3, 915.5285, -1792.5059, 2.2807, 83.9043}, // loja de arma  prf
    {7, 1074.1088, -1909.8175, 1.9025, 232.5072}, // loja de moto  prf
    {8, -1205.4206, -2551.7895, 33.3407, 4.6698}, // bank nossa senhora prf
    {9, -1281.2036, -2562.3679, 33.5491, 8.7094}, // auto escola prf
    {10, -1325.4552, -2728.5854, 32.6755, 231.7052}, // concessionaria baixa prf
    {11, -1385.9669, -2782.1862, 33.2250, 147.6079}, // igreja prf
    {12, -93.8319, -1586.2398, 68.6778, 111.2740}, // mina prf
    {13, 140.6740, -1778.2413, 111.9675, 272.1666}, // mafia mina prf
    {15, -1496.8082, -1322.0465, 54.3331, 171.8811}, // leilao de cardo prf
    {8, -1651.4700, -1198.5506, 68.6726, 262.6898}, // bank meir prf
    {14, -2157.7570, -1749.0151, 76.2826, 88.3571}, // mafia litoral prf
    {16, -311.4583, -205.1511, 1.5913, 111.2443}, // posto 1 prf
    {17, -901.3732, -1154.1849, 30.4008, 159.2470}, // exercito brasileiro prf
    {18, -857.9146, -1118.0292, 29.9005, 249.1362}, // refeitorio prf
    {16, -272.5555, -1082.7098, 29.6600, 88.3168}, // posto 2 prf
    {19, 552.4797, -1965.9963, 1.9443, 4.0380}, // concessionaria premium prf
    {20, 708.0557, -1460.1022, 3.0373, 4.8054}, // leilao prf
    {21, 926.8195, -1486.1042, 1.9933, 227.4342}, // midia massa prf
    {8, 697.8092, -1844.1771, 3.2879, 170.9946}, // bank prefeitura prf
    {22, 739.1829, -1053.0025, 2.4383, 262.0030}, // concessionaria media prf
    {23, 1295.0773, -1181.0938, 8.8886, 164.8942}, // cassino prf
    {16, -1462.0001, -2148.2033, 48.0412, 214.5800}, // posto prf
    {24, -1310.7729, -407.4425, 37.4143, 7.2730} // presidio prf
};
enum IconeFixoIC { Float:IX, Float:IY, Float:IZ, ITipo }
new const IconesFixosIC[][IconeFixoIC] = {
    {-1015.3524, -2613.4470, 32.8513, 45}, // loja de roupa prf
    {-968.3939, -2603.5642, 32.8513, 10}, // loja de comida prf
    {-1056.4730, -2622.5549, 32.8513, 17}, // 24.7 prf
    {-1117.8918, -2613.0288, 32.9072, 10}, // loja de comida prf
    {-858.7107, -1944.4566, 54.3329, 17}, // 24.7 prf
    {-907.1688, -1852.7945, 54.3391, 6}, // loja de arma prf
    {-907.0825, -1886.7044, 54.3329, 10}, // loja de comida prf
    {-935.9217, -1808.8066, 54.3391, 45}, // loja de roupa prf
    {-973.1528, -1808.7628, 54.3391, 17}, // 24.7 prf
    {-1439.7536, -1614.1347, 54.3393, 6}, // loja de arma  prf
    {-1363.4492, -1532.5882, 54.3393, 10}, // loja de comida prf
    {-1382.6444, -1533.3284, 54.3393, 17}, // 24.7 prf
    {-1510.6524, -1492.3255, 54.3378, 17}, // 24.7 prf
    {-1650.4641, -1243.8063, 68.3899, 10}, // loja de comida prf
    {172.3174, -152.4005, 1.5781, 45}, // loja de roupas prf
    {212.6438, -202.4647, 1.5781, 10}, // loja de comidas prf
    {242.7425, -178.3392, 1.5781, 6}, // loja de arma prf
    {254.4724, -62.4704, 1.5781, 17}, // 24.7 prf
    {1256.7233, 275.4529, 19.5546, 17}, // 24.7 prf
    {1354.0421, 207.7432, 19.7578, 17}, // 24.7 prf
    {1367.1591, 248.5575, 19.5546, 10}, // loja de comida prf
    {1356.8214, 307.6759, 19.7500, 6}, // loja de arma prf
    {1294.9947, 288.2013, 19.5546, 45}, // loja de roupa prf
    {1399.0201, 417.3150, 20.1266, 17}, // 24.7  prf
    {171.9292, -200.9751, 1.5781, 49}, // bar prf
    {626.1948, -1406.1955, 6.6357, 30}, // departamento policia prf
    {789.5988, -1402.0173, 2.7941, 17}, // 24.7 prf
    {800.9369, -1492.6890, 3.0130, 49}, // bar prf
    {871.4406, -1918.4929, 2.5686, 22}, // hospital porta 1 prf
    {849.8148, -1935.0778, 2.5686, 22}, // hospital porta 2 prf
    {892.8709, -1816.4355, 2.4438, 10}, // pizzaria prf
    {915.5285, -1792.5059, 2.2807, 6} // loja de arma  prf
};
new bool:FixaAtivaIC[sizeof FixaIC];
new FixaJogadorIC[MAX_PLAYERS];
// Proprietarios legados opcionais dos pontos fixos; novas compras ficam no banco.
new FixaDonoNegocioIC[sizeof FixaIC][25];
#define PRECO_NEGOCIO_IC (1500000)
#define D_COMPRAR_NEGOCIO_IC (9513)
new DB:NegocioDBIC;
new bool:NegocioDBOkIC;
new NegocioTipoPendenteIC[MAX_PLAYERS], NegocioIndicePendenteIC[MAX_PLAYERS];
new Text3D:FixaTextoNegocioIC[sizeof FixaIC];


#pragma disablerecursion

// ===== catalogo de acessorios (gerado) =====
// GERADO do catalogo do APK (imperio_acessorios.js). Catalogo nativo do servidor,
// usado quando o APK nao abre a tela HTML (index.html antigo / pasta bcui velha).
#define MAX_ACE_CAT_IC (433)
new const AceCodIC[MAX_ACE_CAT_IC] = {
	3214,3143,13882,13887,14172,13881,13750,14164,3180,3199,14079,3221,14145,14116,13793,14184,13928,14150,14090,3235,3179,14127,14185,14082,3262,13896,13895,3185,14107,3209,
	13800,14182,14143,14181,14147,3140,13753,3141,3142,14124,14110,14094,3137,13740,13756,14169,3188,14166,14168,14180,14171,14167,14170,14161,3195,14179,14159,3231,3201,14131,
	14154,14122,3261,13910,14101,14144,13922,3208,3194,14160,13741,14113,13927,3203,3190,13764,13906,14175,3183,3219,14177,14087,14093,8415,14128,14137,14183,14112,13749,13920,
	3198,13755,3223,3191,14173,3225,3187,13751,3189,14089,14115,3186,14136,14081,14103,13796,14100,14174,13970,13917,13760,13894,13973,13758,13911,13761,13919,14088,13916,13974,
	13968,13752,13883,13757,13762,13971,14084,13967,14097,3241,14148,3176,13969,13975,3215,13972,13909,3207,3213,3157,3155,14178,3197,3232,14118,3234,14149,14121,3205,3220,
	9571,9572,3202,13794,14151,3144,3147,3145,3146,3193,3177,3237,3229,3222,3139,14165,14078,18923,18925,18924,18921,18922,14114,3233,18926,3200,14155,3227,19160,19093,
	18931,3182,18930,3226,18933,18927,18929,19162,19161,18928,18959,18956,18955,18957,18932,3192,13735,13976,14133,8416,18967,18968,18969,3163,19098,19095,19097,19096,3162,13904,
	14132,9562,9561,14140,13902,3164,3168,18973,18970,18972,18971,3167,3166,3165,3169,18948,8427,18951,18947,18949,18950,14098,13879,3154,3153,13886,9563,9574,9575,3172,
	13908,3206,3212,14139,14138,14157,14141,19067,9573,18953,14152,19069,18954,19068,18891,18908,18893,18895,18905,18904,18894,18910,18903,18901,18897,18896,18899,18898,18900,18902,
	18907,18892,18906,18909,13731,14108,14095,9560,3181,9564,13884,9559,8418,18914,18911,18917,18916,18919,18918,18912,18915,18913,18920,9557,9556,9558,13918,14135,3216,13720,
	8423,8424,3161,3156,8419,8420,13724,8421,13889,14117,14123,14120,13977,8425,13722,14099,8426,13730,14156,14105,8422,13721,9570,3211,9566,3210,19027,19015,19024,19007,
	19009,19010,19006,19008,13900,13892,13901,13769,13978,13905,19012,19033,19017,9565,19011,14176,19013,13926,19022,14126,13891,19035,19016,13925,14158,9568,9569,8417,14125,19031,
	19032,19014,19801,3230,13897,14106,13754,13734,14162,13737,14163,14086,13725,13738,13759,13727,3228,13885,13898,18977,13726,14129,14096,14134,3224,13914,3184,13921,13893,3218,
	3138,13729,14142,14092,14119,3150,3151,3148,3152,3149,19038,13880,3239,13739,14130,14085,13888,13890,14080,14083,13795,13728,13907,3236,14102,3174,3204,3217,14091,3196,
	14189,14188,14190,14187,14111,14153,3240,3178,14109,14104,14146,13913,13899,
};
new const AceVagaIC[MAX_ACE_CAT_IC] = {
	1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,
	1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,
	1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,
	1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,
	1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,
	1,1,1,1,1,1,1,1,1,1,1,1,1,1,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,
	2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,
	2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,
	2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,
	2,2,2,2,2,2,2,2,2,2,2,2,2,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,
	5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,
	5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,
	5,5,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,
	4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,3,3,3,3,3,3,
	3,3,3,3,3,3,3,3,3,3,3,3,3,
};
new const AceRarIC[MAX_ACE_CAT_IC] = {
	4,4,3,3,4,3,3,4,4,4,3,1,1,0,1,2,1,1,2,1,3,2,1,1,2,2,2,2,2,1,
	1,3,3,2,0,2,3,2,2,1,1,1,1,1,3,2,2,2,2,2,2,2,2,2,1,2,2,3,3,2,
	2,1,4,2,2,3,3,4,1,3,3,1,0,2,3,2,2,2,3,1,2,1,2,2,2,1,2,1,3,1,
	3,2,2,3,2,3,1,3,2,2,1,2,1,2,2,2,2,2,2,2,2,3,2,3,3,2,3,2,2,2,
	3,2,2,2,2,2,2,2,3,2,2,2,2,2,2,1,2,2,1,3,3,2,4,2,0,0,3,2,3,3,
	1,1,2,1,1,2,2,2,2,2,1,2,3,4,3,2,0,0,1,1,0,0,0,2,0,2,2,2,0,0,
	1,2,0,2,0,0,0,1,1,0,0,0,0,0,0,1,1,3,2,2,0,0,0,2,1,1,1,1,2,2,
	2,0,0,2,1,2,2,1,1,1,1,2,2,2,2,0,1,1,0,0,0,2,3,3,3,2,0,0,0,4,
	2,2,2,1,1,1,1,0,1,0,0,0,0,0,0,0,0,0,0,1,0,1,0,0,0,0,0,0,0,0,
	0,0,0,0,1,1,1,1,2,0,1,1,1,0,0,1,0,0,0,0,0,0,0,0,0,0,1,0,1,2,
	2,2,3,3,3,1,2,1,3,2,2,3,2,2,2,2,2,3,2,2,2,2,1,3,0,1,0,0,0,0,
	0,0,0,0,2,1,1,3,2,2,0,0,0,0,1,2,1,1,0,1,2,1,1,1,0,0,0,2,2,0,
	0,1,0,2,0,0,2,2,3,2,2,2,2,2,2,3,3,3,2,1,2,2,1,2,2,2,3,3,3,3,
	3,4,2,2,3,3,3,2,3,3,1,4,4,3,3,2,3,3,2,2,3,3,0,2,2,3,3,3,3,3,
	3,4,3,4,3,2,4,3,2,2,2,3,4,
};
new const AceRarNomeIC[][] = {"comum","incomum","raro","epico","lendario"};
new AceNomesIC[12000];
new const AceChunk00[] = "Asas Coracao de Dragao|Asas de Anjo|Asas de borboleta|Asas de Demonio|Asas de Diamante|Asas de Dragao|Asas de Folhas Douradas|Asas de Heroi|Asas do Abismo|Asas do Vazio|Asas Negras|Balde de Pipoca|Bengala de Doce Gigante|Bengala Listrada|Bengalas de Doce|Bolsa Arco-Iris|Bolsa Carteiro|Bolsa Carteiro Preta|Bolsa Cosmica|Bolsa de Camo Oculta|Bolsa de Dinheiro|Bolsa de Grife|Bolsa";
new const AceChunk01[] = " Estampada|Bolsa Natalina|Bolsa Oncinha|Bolsa Rosa Estilo|Bolsa Sunrise|Bolsa Tatica|Boneco Vodu|Bubble Tea|Caixa de Presente|Cajado de Bruxa|Cajado de Gelo|Caldeirao de Bruxa|Carteira de Couro|Casco com Bastao|Casco com Katana|Casco com Nunchaku|Casco com Sais|Case de Guitarra|Cesto de Primavera|Cinto de Cacador|Cinturao de Balas|Cinturao de Balas Duplo|Cofre nas Costas|Colete";
new const AceChunk02[] = " Amarelao|Colete Branco IMPÉRIO CITY|Colete Cavalo|Colete Dragao|Colete Esqueleto|Colete Estampado|Colete Horda|Colete Nuvens Vermelhas|Colete Preto Neon|Colete Salva-Vidas|Colete Superior|Colete Vermelho Grife|Colete Volt|Coluna Mecanica|Corrente com Medalha|Corrente de Caveira|Corrente Fina|Corrente R$|Escafandro|Espada de Ferro|Espada de Gelo|Espada Dourada|Espada Lendaria|Esp";
new const AceChunk03[] = "etos de Marshmallow|Estandarte de Guerra|Exoesqueleto|Faixa Cristal|Frigideira|Guarda-Chuva Urbano|Guitarra Caveira|Guitarra Cientista|Guitarra Rock|Katana Rubi|Katanas nas Costas|Lata de Energia|Lenco de Piloto|Luva de Boxe|Machado de Cacador|Machado Sangrento|Mala de Grife|Mala de Viagem|Maleta Lobo|Maleta Preta|Mochila Anjo|Mochila Azul Escolar|Mochila Bichinho Virtual|Mochi";
new const AceChunk04[] = "la Bichinhos|Mochila Bichinhos II|Mochila Bola de Ouro|Mochila Bola Sombria|Mochila Caixa de Som|Mochila Camuflada|Mochila Coelho Colorido|Mochila de Batalha|Mochila de Combate|Mochila de Couro|Mochila de Grife|Mochila de Tangerinas|Mochila de Trico|Mochila de Trilha|Mochila Dino Natalino|Mochila do Soldado|Mochila Energia Roxa|Mochila Escudo Laranja|Mochila Espacial Laranja|Mo";
new const AceChunk05[] = "chila Espadachim|Mochila Fantasminha|Mochila Foguete|Mochila Gata Samurai|Mochila Javali|Mochila Lanchonete|Mochila Legado|Mochila Lobisomem|Mochila Metro|Mochila Miojo|Mochila Monstrinho|Mochila Ninja|Mochila Off-Road|Mochila Passarinho|Mochila Pinguim Rapper|Mochila Pixel|Mochila Presente|Mochila Preto e Branco|Mochila Pug|Mochila Por do Sol|Mochila Racer|Mochila Skatista|Moc";
new const AceChunk06[] = "hila Sorvete|Mochila TV|Mochila Urbana|Mochila Vermelha|Mochila Verao|Mochila Viajante|Mao de Torcedor|Penas de Carnaval Verdes|Penas de Carnaval Vermelhas|Pergaminho Antigo|Pistola de Ouro no Coldre|Placa de Pare|Pulseira de Couro|Refri Fizz|Relogio de Luxo|Revolver no Coldre|Rifle Ceifador|Radio Retro|Saco de Presentes Azul|Saco de Presentes Vermelho|Seringa Bio|Sinos de Nata";
new const AceChunk07[] = "l|Skate Classico|Skate Favela|Skate Freak|Skate Grafite|Skate Praia|Sombrinha Melancia|Taco Pregado|Tacos Rosa|Tanque de Energia Cryo|Taca de Campeao|Aureola de Coracoes|Aureola de Donuts|Bandana Azul Paisley|Boina Azul|Boina Francesa|Boina Militar|Boina Preta|Boina Vermelha|Bone Bandana Azul|Bone Bloco Vermelho|Bone Camuflado|Bone com Lenco|Bone de Grife|Bone Drift Noturno|Bon";
new const AceChunk08[] = "e Dude Amarelo|Bone Dude Cinza|Bone Eletrico|Bone Helice|Bone Lava|Bone Lenda|Bone Manchado|Bone Ondas|Bone Paisley|Bone Policia Azul|Bone Policia Preto|Bone Psicodelico|Bone Virado Camuflado|Bone Virado Eletrico|Bone Virado Laranja|Bone Virado Ondas|Bone Zigue-Zague|Bucket Listrado|Bucket Tropical|Caracol na Cabeca|Cartola de Magico|Cartola Sombria|Chapeu Bucket Preto|Chapeu B";
new const AceChunk09[] = "ucket Xadrez|Chapeu Bucket Zigue-Zague|Chapeu Capivara|Chapeu Cauboi Cafe|Chapeu Cauboi Marrom|Chapeu Cauboi Vermelho|Chapeu Cauboi Vinho|Chapeu Coala|Chapeu de Cacador|Chapeu de Explorador|Chapeu de Festa Dourado|Chapeu de Festa Prata|Chapeu de Mago Natalino|Chapeu de Pescador|Chapeu Gatinho|Chapeu Joaninha|Chapeu Malandro Oncinha|Chapeu Malandro Selvagem|Chapeu Malandro Tigre";
new const AceChunk10[] = "|Chapeu Malandro Zebra|Chapeu Ornitorrinco|Chapeu Panda|Chapeu Sapo|Chapeu Tubarao|Chapeu-Coco Azul|Chapeu-Coco Classico|Chapeu-Coco Dourado|Chapeu-Coco Preto|Chapeu-Coco Verde|Chapeu-Coco Vermelho|Chifres de Cervo|Chifres de Rena|Cocar de Carnaval Verde|Cocar de Carnaval Vermelho|Coroa de Bronze|Coroa de Papel Branca|Coroa de Papel Dourada|Coroa de Papel Preta|Coroa Real|Fone ";
new const AceChunk11[] = "Azul Mix|Fone Ceifador|Fone Cyber|Fone de Pelucia|Gorro de Duende|Gorro de Papai Noel|Gorro Felpudo Vermelho|Gorro Gamer|Gorro Natalino|Gorro Preto|Gorro Preto de La|Gorro Preto Liso|Gorro Verde|Gorro Zebra|Lenco Azul|Lenco Bolhas Azuis|Lenco Bolinhas|Lenco Caveiras|Lenco Dourado|Lenco Eletrico|Lenco Folhas|Lenco Lava|Lenco Lilas|Lenco Oncinha|Lenco Paisley Azul|Lenco Paisley P";
new const AceChunk12[] = "reto|Lenco Paisley Roxo|Lenco Paisley Verde|Lenco Psicodelico|Lenco Queijo|Lenco Tie-Dye|Lenco Vermelho|Lenco Zigue-Zague|Lenco Agua|Orelhas de Coelho|Orelhas de Elfo|Panama Camuflado|Pena Dourada|Quepe de Policia|Tiara 2026|Tiara Chifrinhos|Tiara de Rena|Tiara de Rosas|Bandana Camuflada|Bandana Caveiras|Bandana Eletrica|Bandana Mosaico|Bandana Paisley Branca|Bandana Paisley Pr";
new const AceChunk13[] = "eta|Bandana Preta|Bandana Tribal Rosa|Bandana Verde|Bandana Xadrez Dourada|Barba de Noel|Barba de Noel Curta|Barba de Noel Longa|Cachecol Natalino|Cigarro na Boca|Lenco de Rua|Mascara Abobora Sombria|Mascara Calavera|Mascara Calavera Rosas|Mascara Carnaval Verde|Mascara Carnaval Vermelha|Mascara Catrina|Mascara Caveira|Mascara Caveira Mexicana|Mascara Caveira Rachada|Mascara Ca";
new const AceChunk14[] = "cador|Mascara de Espinhos|Mascara de Fogo|Mascara Demonio Rubro|Mascara do Professor|Mascara Mimico|Mascara Neon Turquesa|Mascara Ovo Sorridente|Mascara Palhaco Bravo|Mascara Robo Azul|Mascara Tatica|Mascara Vampiro|Mascara XX|Mascara Zumbi Verde|Protetor de Orelha|Visor Cyber|Oculos 2026|Oculos 3D|Oculos Aviador Laranja|Oculos Aviador Preto|Oculos Aviador Roxo|Oculos Classico ";
new const AceChunk15[] = "Azul|Oculos Classico Marinho|Oculos Classico Pink|Oculos Classico Preto|Oculos Classico Verde|Oculos Cobra Negra|Oculos Corrida Rosa|Oculos de Mergulho|Oculos de Neve LED|Oculos do Professor|Oculos Dourado|Oculos Escuro|Oculos Escuro Grande|Oculos Esporte Amarelo|Oculos Feliz Ano Novo|Oculos Hipnose|Oculos Lider|Oculos Olhao|Oculos Poder Rosa|Oculos Policial|Oculos Preto Fino|O";
new const AceChunk16[] = "culos Rainha Rosa|Oculos Raio Azul|Oculos Raio-X|Oculos Roxo Neon|Oculos Reveillon Prata|Oculos Reveillon Preto|Oculos Reveillon Rosa|Oculos Steampunk|Oculos Steampunk Bronze|Oculos Verde Musgo|Oculos Vinho|Oculos Xadrez|Balaclava Preta|Balaclava Volt|Balde na Cabeca|Barril na Cabeca|Cabeca Coelho Azul|Cabeca de Galo|Cabeca de Ogro|Cabeca de Panda|Cabeca de Sapo Meme|Cabeca de ";
new const AceChunk17[] = "Tubarao|Cabeca Marshmallow|Cabeca Monstro Verde|Cabeca Rato Rabiscado|Cabeca Robo Roxo|Capacete Campeao|Capacete Caveira Azul|Capacete de Boxe|Capacete de Moto|Capacete de Rena|Capacete de Soldado|Capacete Militar|Capacete Monumento|Capacete Piloto Lilas|Capacete Piloto Rosa|Capacete Rei da Pista|Capacete Speedster|Capuz Coelhinho|Capuz Vermelho|Caveira Coroada|Caveira Coroada ";
new const AceChunk18[] = "de Ouro|Mascara Boneco de Neve|Mascara Careca Sinistro|Mascara Cranio de Bode|Mascara de Gas Coelho|Mascara de Gas Dragao|Mascara de Gas Punk|Mascara de Gas Rato|Mascara de Gas Urso|Mascara de Hoquei|Mascara Dragao|Mascara Fada Sombria|Mascara Folhagem|Mascara Galo de Briga|Mascara Gato Triste|Mascara Lebre|Mascara Monstro|Mascara Noel Sombrio|Mascara Sapo Noel|Palhaco Noel|Pol";
new const AceChunk19[] = "vo na Cabeca|Saco de Papel|Wrap de Camuflagem Oculta|Aranha Toxica|Arara Vermelha|Chihuahua de Rua|Companheiro Panda|Corvo Maldito|Corvo Preto|Dragao de Ombro Azul|Dragao de Ombro Roxo|Dragao de Ombro Verde|Dragao de Ombro Vermelho|Drone Ovo|Esqueletinho|Falcao|Gatinho Fofo|Gatinho Natalino|Morcego Vampiro|Periquito|Pombo|Aguia";

stock MontarNomesAceIC()
{
    static bool:feito = false;
    if(feito) return 1;
    feito = true;
    strcat(AceNomesIC, AceChunk00, sizeof(AceNomesIC));
    strcat(AceNomesIC, AceChunk01, sizeof(AceNomesIC));
    strcat(AceNomesIC, AceChunk02, sizeof(AceNomesIC));
    strcat(AceNomesIC, AceChunk03, sizeof(AceNomesIC));
    strcat(AceNomesIC, AceChunk04, sizeof(AceNomesIC));
    strcat(AceNomesIC, AceChunk05, sizeof(AceNomesIC));
    strcat(AceNomesIC, AceChunk06, sizeof(AceNomesIC));
    strcat(AceNomesIC, AceChunk07, sizeof(AceNomesIC));
    strcat(AceNomesIC, AceChunk08, sizeof(AceNomesIC));
    strcat(AceNomesIC, AceChunk09, sizeof(AceNomesIC));
    strcat(AceNomesIC, AceChunk10, sizeof(AceNomesIC));
    strcat(AceNomesIC, AceChunk11, sizeof(AceNomesIC));
    strcat(AceNomesIC, AceChunk12, sizeof(AceNomesIC));
    strcat(AceNomesIC, AceChunk13, sizeof(AceNomesIC));
    strcat(AceNomesIC, AceChunk14, sizeof(AceNomesIC));
    strcat(AceNomesIC, AceChunk15, sizeof(AceNomesIC));
    strcat(AceNomesIC, AceChunk16, sizeof(AceNomesIC));
    strcat(AceNomesIC, AceChunk17, sizeof(AceNomesIC));
    strcat(AceNomesIC, AceChunk18, sizeof(AceNomesIC));
    strcat(AceNomesIC, AceChunk19, sizeof(AceNomesIC));
    return 1;
}

stock AceNomeIC(indice, destino[], tam)
{
    MontarNomesAceIC();
    new pos = 0, atual = 0;
    while(AceNomesIC[pos] != EOS)
    {
        new fim = pos;
        while(AceNomesIC[fim] != EOS && AceNomesIC[fim] != '|') fim++;
        if(atual == indice) { strmid(destino, AceNomesIC, pos, fim, tam); return 1; }
        atual++;
        pos = fim + 1;
    }
    destino[0] = EOS;
    return 0;
}

//~~~~~~~~~~~~~~~~~~~~~~~~~~~~~



//~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
// Chat da propria GM: preserva pacotes internos, remove cores fragmentadas
// e usa uma cor por mensagem. Outras filterscripts nao passam por esta funcao.
stock bool:HexChatIC(c) { return (('0'<=c<='9') || ('a'<=c<='f') || ('A'<=c<='F')); }
stock MontarChatUnicoIC(const original[], corOriginal, destino[], tam, &corSaida)
{
    new limpo[1024], i=0, j=0;
    while(original[i] && j<sizeof(limpo)-1) {
        if(original[i]=='{' && original[i+1] && original[i+2] && original[i+3] && original[i+4] && original[i+5] && original[i+6] && original[i+7]=='}' && HexChatIC(original[i+1]) && HexChatIC(original[i+2]) && HexChatIC(original[i+3]) && HexChatIC(original[i+4]) && HexChatIC(original[i+5]) && HexChatIC(original[i+6])) { i+=8; continue; }
        limpo[j++]=original[i++];
    }
    limpo[j]=EOS;
    new bool:erro=(strfind(limpo,"erro",true)!=-1 || strfind(limpo,"invalido",true)!=-1 || strfind(limpo,"incorreta",true)!=-1 || strfind(limpo,"negado",true)!=-1 || strfind(limpo,"nao foi possivel",true)!=-1 || strfind(limpo,"nao pode",true)!=-1 || strfind(limpo,"insuficiente",true)!=-1);
    new bool:aviso=(strfind(limpo,"aviso",true)!=-1 || strfind(limpo,"atencao",true)!=-1 || strfind(limpo,"fome",true)!=-1 || strfind(limpo,"oferta",true)!=-1 || strfind(limpo,"aguarde",true)!=-1);
    if(erro || (!strcmp(original,"{FF3333}",true,8)) || corOriginal==0xFF0000FF || corOriginal==0xFF3333FF || corOriginal==0xFF5555FF) corSaida=0xFF5555FF;
    else if(aviso || corOriginal==0xFFAA00FF || corOriginal==0xFFFF00FF || corOriginal==0xFFD700FF) corSaida=0xFFD33DFF;
    else corSaida=0x4ED887FF;
    format(destino,tam,"{%06x}%s",(corSaida >>> 8) & 0xFFFFFF,limpo);
    return 1;
}
stock ChatUnicoEnviarIC(playerid, cor, const texto[])
{
    if(texto[0]==167 || texto[0]==0) return SendClientMessage(playerid,cor,texto);
    new linha[1050], nova; MontarChatUnicoIC(texto,cor,linha,sizeof(linha),nova); return SendClientMessage(playerid,nova,linha);
}
stock ChatUnicoTodosIC(cor, const texto[])
{
    if(texto[0]==167 || texto[0]==0) return SendClientMessageToAll(cor,texto);
    new linha[1050], nova; MontarChatUnicoIC(texto,cor,linha,sizeof(linha),nova); return SendClientMessageToAll(nova,linha);
}
stock ChatFalaTodosIC(cor,const texto[]) { return SendClientMessageToAll(cor,texto); }
stock ChatFalaUmIC(playerid,cor,const texto[]) { return SendClientMessage(playerid,cor,texto); }
#define SendClientMessage ChatUnicoEnviarIC
#define SendClientMessageToAll ChatUnicoTodosIC

#define PASTA_CONTAS                                                            "Contas/%s.ini"
#define SCM                                                                     SendClientMessage
#define ISP                                                                     IsPlayerInRangeOfPoint
#define IPC                                                                     IsPlayerConnected
#define D_SENHA                                                                 0
#define D_GENERO                                                                1
#define D_ADMINISTRADOR                                                         2
#define D_COMANDOS                                                                3
#define D_CONFIG                                                                  9402

// Interiores: dialogs da lista completa (75 modelos) e paginacao.
#define D_IRINT_IC       (9471)
#define D_CRIARINT_IC    (9472)
#define D_INTINFO_IC     (9473)
#define D_CRIARINT_NOME_IC (9511)
#define D_CRIARINT_PRECO_IC (9512)
new CriarIntModeloIC[MAX_PLAYERS], CriarIntNomeIC[MAX_PLAYERS][33];
#define ITENS_PAGINA_IC  (15)
new PaginaIr[MAX_PLAYERS];
new PaginaCriarInt[MAX_PLAYERS];

// Spawn principal das novas contas e do comando /spawn.
#define SPAWN_PRINCIPAL_X                                                         -1003.8707
#define SPAWN_PRINCIPAL_Y                                                         -2685.2941
#define SPAWN_PRINCIPAL_Z                                                         32.8122
#define SPAWN_PRINCIPAL_R                                                         14.1560

#define varGet(%0)      getproperty(0,%0)
#define varSet(%0,%1)   setproperty(0, %0, %1)
#define new_strcmp(%0,%1) \
                (varSet(%0, 1), varGet(%1) == varSet(%0, 0))
//~~~~~~~~~~~~~~~~~~~~~~~~~~~~~



//~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
enum pInfo
{
    Senha[20],
    Dinheiro,
    Level,
    Skin,
    Genero,
    Admin,

    Interior,
	VirtualW,

	Float:VidaHP,
	Float:ColeteHP,

	Float:PosX,
	Float:PosY,
	Float:PosZ,
	Float:PosR

};
new info[MAX_PLAYERS][pInfo];

// Payday por hora cheia, apenas depois de 10 minutos de login continuo.
// XP necessario: 7 * nivel. Mude XP_POR_NIVEL_IC para ajustar a progressao.
#define XP_POR_NIVEL_IC (7)
#define XP_NIVEL_MAX_IC (10000)
#define PAYDAY_MINIMO_SEG_IC (600)
new XPImperioIC[MAX_PLAYERS];
new LoginPaydayIC[MAX_PLAYERS];
new UltimaHoraPaydayIC;
forward PaydayImperioIC();

//
new arquivo[128];
new VSenha[MAX_PLAYERS][20];
new VGenero[MAX_PLAYERS];
new TentativasSenha[MAX_PLAYERS];
//
new Trabalhando[MAX_PLAYERS];
new Gasolina[MAX_PLAYERS];
new skinadm[MAX_PLAYERS];
new EstaTv[MAX_PLAYERS];
new TeleporteMapaTimer[MAX_PLAYERS];
// Botao de acao do APK Imperio City: o cliente le a linha de chat com o marcador
// (167 = 0xA7 = '§') e troca a mensagem por um botao na tela.
#define RAIO_ACAO_IC    4.0
new bool:AcaoVisivel[MAX_PLAYERS];
// ===== 2.61: voz (bloco do editor de voz) =====
#define VOZ_NIVEL_TOKEN (3)
new VozTokenIC[MAX_PLAYERS][48];
new bool:VozPediuIC[MAX_PLAYERS];
// ===== 2.61: editor de mapa (bloco do editor) =====
forward MapaCarregarIC();
forward MapaOffCarregarIC();
forward MapaAplicarOffIC(playerid);
forward MapaResetPlayerIC(playerid);
forward VozGerarTokenIC(playerid);
forward VozExtraHUD_IC(playerid, destino[], tam);
new AcaoSlot[MAX_PLAYERS];
new AcaoTipo[MAX_PLAYERS]; // 0 entrada, 1 saida
forward ChecarBotaoAcaoIC();
new JogadorCongelado[MAX_PLAYERS];
// Telemetria apenas para APKs que pedirem /ichud; nenhum sistema de fome foi inventado.
// Fome: 100 = saciado; cai um ponto por minuto conectado.
new Fome[MAX_PLAYERS];
new HUD_UltimaFome[MAX_PLAYERS];
new HUD_UltimaArma[MAX_PLAYERS];
new HUD_UltimaMunicao[MAX_PLAYERS];
new UltimaRefeicao[MAX_PLAYERS];
new bool:HUD_Ativo[MAX_PLAYERS];
new HUD_UltimoCheck[MAX_PLAYERS];
new HUD_TimerRapidoIC;
forward HUDAtualizacaoRapidaIC();
new HUD_UltimoEnvio[MAX_PLAYERS];
new HUD_UltimaVida[MAX_PLAYERS];
new HUD_UltimoColete[MAX_PLAYERS];
new HUD_UltimoDinheiro[MAX_PLAYERS];
new HUD_UltimoNivel[MAX_PLAYERS];
#define MAX_LOJAS_IC (50)
#define D_LOJA_IC (9468)
#define D_MAPA_IC (9467)
new bool:LojaExiste[MAX_LOJAS_IC];
new Float:LojaX[MAX_LOJAS_IC], Float:LojaY[MAX_LOJAS_IC], Float:LojaZ[MAX_LOJAS_IC];
new LojaInterior[MAX_LOJAS_IC], LojaMundo[MAX_LOJAS_IC], LojaPickup[MAX_LOJAS_IC];
new LojaEscolhida[MAX_PLAYERS];


// ===== LOJA DE ROUPAS IC =====================================================
// IDs isolados dos sistemas de negocios, acessorios e interiores existentes.
#define D_ROUPAS_MENU_IC       (9497)
#define D_ROUPAS_ITENS_IC      (9498)
#define D_ROUPAS_ACAO_IC       (9499)
#define ROUPAS_CAT_SKIN_ITENS  (4)
#define ROUPAS_CAT_ACE_ITENS   (8)
#define ROUPAS_CATEGORIAS      (6)
#define ROUPAS_PRECO_MIN       (100)
new RoupaCategoriaIC[MAX_PLAYERS];
new RoupaItemIC[MAX_PLAYERS];
new RoupaModeloIC[MAX_PLAYERS];
new bool:RoupaPreviewIC[MAX_PLAYERS];
new RoupaSkinEquipadaIC[MAX_PLAYERS];
new RoupaPreviewAceVagaIC[MAX_PLAYERS], RoupaPreviewAceModeloIC[MAX_PLAYERS], RoupaPreviewAceOssoIC[MAX_PLAYERS];
new RoupaNomeItemIC[MAX_PLAYERS][64];
new const RoupaCategoriaNomeIC[][] = {
    "Camisetas Rio Rise",
    "Calcas Rio Rise",
    "Tenis Rio Rise",
    "Jaquetas Rio Rise",
    "Bones Rio Rise",
    "Acessorios Rio Rise"
};
// Catalogo real do APK: app/src/main/assets/bcui/img/roupas/skin_*.webp.
// No SA-MP cada visual e uma skin completa; as categorias sao a organizacao
// da loja, enquanto o servidor aplica o ID oficial da skin Rio Rise.
new const RoupaSkinIC[6][3] = {
    {15, 18, 21},
    {23, 24, 28},
    {43, 44, 46},
    {47, 79, 101},
    {116, 156, 168},
    {248, 253, 259}
};
new const RoupaPrecoSkinIC[6][3] = {
    {350, 450, 550},
    {400, 500, 600},
    {450, 550, 650},
    {600, 750, 900},
    {850, 1000, 1200},
    {1300, 1500, 1800}
};
new const RoupaNomeSkinIC[6][3][32] = {
    {"Denim Daredevil", "Gangster Brutal", "Hip-Hop Icon"},
    {"Musculoso Brasileiro", "Latino Perigoso", "Afro-latino"},
    {"Sporty King", "Minnesota Wild", "Sporty"},
    {"Urban Legend", "Casual", "Jogger Jock"},
    {"Relaxed Rebel", "Street Style Savior", "Daily Dude"},
    {"Everyday Edge", "Street Style", "Tattooed Rebel"}
};
forward AbrirLojaRoupasIC(playerid);
forward MostrarCategoriasRoupasIC(playerid);
forward MostrarItensRoupasIC(playerid,categoria);
forward ProcessarRoupasDialogIC(playerid,dialogid,response,listitem);
forward RoupaModeloCategoriaIC(categoria,item);
forward RoupaPrecoCategoriaIC(categoria,item);
forward RoupaItemCompradoIC(playerid,modelo,ehskin);
forward SalvarRoupaIC(playerid);
forward CarregarRoupaIC(playerid);
forward bool:RoupaPertoIC(playerid);
// ===== ACESSORIOS_BCUI ======================================================
// O catalogo (433 itens) vive dentro do APK. O servidor so manda o estado e
// recebe de volta o codigo do modelo GTA que o jogador tocou.
#define D_ACESSORIOS_IC   (9480)
#define D_CELULAR_IC      (9481)
#define ACESSORIO_VAGAS   (13)     // 13 vagas genericas (qualquer modelo em qualquer uma)
#define D_ACE_EDITOR_IC   (9485)   // editor em dialogo (plano B)
#define D_ACE_EDITOR_HTML_IC (9486)  // editor bonito com botoes, dentro do APK   // editor de encaixe (posicao/rotacao/escala/osso)
#define ACE_PASSO_POS     (0.01)
#define ACE_PASSO_ROT     (4.0)
#define ACE_PASSO_ESC     (0.05)
new AceModeloIC[MAX_PLAYERS][ACESSORIO_VAGAS + 1];
new AceOssoIC[MAX_PLAYERS][ACESSORIO_VAGAS + 1];
new AceAjusteIC[MAX_PLAYERS];
new AceDiagIC[MAX_PLAYERS][80];
#define D_ACE_LISTA_IC   (9482)
#define ACE_POR_PAGINA   (24)
new PaginaAceIC[MAX_PLAYERS];
new AceEditVagaIC[MAX_PLAYERS];
new bool:AceEditCamIC[MAX_PLAYERS];
new Float:AceCamAngIC[MAX_PLAYERS];      // angulo (GTA) da camera em volta do personagem
new AceUltAnimIC[MAX_PLAYERS];           // ultima animacao vista (pra ressincronizar o encaixe)
new Float:AceEditOffIC[MAX_PLAYERS][9];

// ===== DANCA (HUD + catalogo do brl.ifp) =====
#define D_DANCA_TELA_IC    (9484)
#define D_DANCA_LISTA_IC   (9483)
#define DANCA_POR_PAGINA   (24)
#define DANCA_PADRAO       "dance1"
new DancaAtualIC[MAX_PLAYERS];
new bool:DancaLoopIC[MAX_PLAYERS];
new PaginaDancaIC[MAX_PLAYERS];
forward ProcessarBCUIIC(playerid, response, inputtext[]);
forward AbrirAjusteIC(playerid, vaga);
forward EnviarTelaDancaIC(playerid, fresco);
forward EnviarListaDancaIC(playerid, pagina);
forward ProcessarDancaDialogIC(playerid, dialogid, response, listitem, inputtext[]);
forward PrepararDancaIC(playerid);
forward DancaTesteIC(playerid);
forward ProcessarDancaAcaoIC(playerid, const acao[], const valor[]);
forward AplicarDancaNomeIC(playerid, const anim[]);
forward PararDancaIC(playerid);
forward DancaIniciarIC(playerid);
forward CarregarAcessoriosIC(playerid);
forward SalvarAcessoriosIC(playerid);
forward AplicarAcessoriosSalvosIC(playerid);
forward EnviarListaAcessoriosIC(playerid, pagina);
forward ProcessarListaAcessoriosIC(playerid, response, listitem);
forward ProcessarEditorIC(playerid, response, listitem);
forward ProcessarEditorHTMLIC(playerid, response, inputtext[]);
forward EnviarEditorHTMLIC(playerid, fresco);
forward FocarCameraEditorIC(playerid);
forward SoltarCameraEditorIC(playerid);
forward AtualizarOffsetTodosIC(modelo);
forward ReaplicarAcessorioIC(playerid, vaga);
forward PosicionarCameraEditorIC(playerid);
forward SyncAcessoriosIC();
forward AceVagaCategoriaIC(modelo);
forward AceOffsetPadraoIC(modelo, &Float:x, &Float:y, &Float:z);
forward RemoverVagaIC(playerid, vaga);
forward AnexarAcessorioIC(playerid, vaga, modelo, osso, Float:x, Float:y, Float:z, Float:rx, Float:ry, Float:rz, Float:sx, Float:sy, Float:sz);
forward EquiparAcessorioIC(playerid, modelo);
forward ContarAcessoriosIC(playerid);
forward AceOssoPadraoIC(modelo);
forward AceProxOssoIC(osso);
forward LimparTodosAcessoriosIC(playerid);
forward VagaDoModeloIC(playerid, modelo);
forward PrimeiraVagaLivreIC(playerid);
forward AceOssoNomeIC(osso, dest[], tam);
forward AceNomeModeloIC(modelo, dest[], tam);
forward MostrarEditorIC(playerid);
forward AbrirEditorAcessorioIC(playerid, vaga);
forward CarregarOffsetsEditorIC(playerid, modelo);
forward AplicarEditorAoCessorioIC(playerid);


//
new bool:VerificarLogin[MAX_PLAYERS];
new bool:EstaRegistrado[MAX_PLAYERS];
//
new PlayerText:TextdrawRegistro[10][MAX_PLAYERS];
//~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

//~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
//                          SISTEMA DE FACCOES
//  Dados (nomes, skins masculinas/femininas) fornecidos pelo dono do servidor.
//  Faccoes: 0 Verde | 1 Mafia Mina | 2 Roxo | 3 Mafia Litoral
//           4 Policia Federal | 5 Exercito Brasileiro
//~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
#define MAX_FACCOES         (6)
#define MAX_CARGOS_FACCAO   (6)
#define SEM_FACCAO          (-1)
#define SKIN_MENDIGO        (136)
#define SKIN_MENDIGA        (131)
#define D_LISTA_FACCOES     (9469)
#define D_DETALHE_FACCAO    (9470)
#define D_CONVITE_FACCAO    (9474)

new FaccJogador[MAX_PLAYERS];
new FaccCargoJogador[MAX_PLAYERS];
new ConviteDe[MAX_PLAYERS];
new ConviteFaccao[MAX_PLAYERS];

new const FaccaoNome[MAX_FACCOES][24] = {
    "Verde",
    "Mafia Mina",
    "Roxo",
    "Mafia Litoral",
    "Policia Federal",
    "Exercito Brasileiro"
};

// Cor usada no chat ({RRGGBB}) e cor do nametag (0xRRGGBBAA)
new const FaccaoCorTxt[MAX_FACCOES][12] = {
    "{2E8B57}",
    "{FFFFFF}",
    "{8A2BE2}",
    "{FFFFFF}",
    "{174A9C}",
    "{8B5A2B}"
};
new const FaccaoCorInt[MAX_FACCOES] = {
    0x2E8B57FF,
    0xFFFFFFFF,
    0x8A2BE2FF,
    0xFFFFFFFF,
    0x174A9CFF,
    0x8B5A2BFF
};

new const CargoNome[MAX_FACCOES][MAX_CARGOS_FACCAO][20] = {
    {"Zumbi", "Guardian", "Soldado", "Gerente", "Subchefe", "Lider"},
    {"Novato", "Soldado", "Capitao", "Conselheiro", "Subchefe", "Lider"},
    {"Atividade", "Vapor", "Seguranca", "Gerente", "Frente", "Lider"},
    {"Novato", "Soldado", "Capitao", "Conselheiro", "Subchefe", "Lider"},
    {"Guarda Municipal", "Agente", "Tatico", "Escrivao", "Delegado", "Chefe"},
    {"Privado", "Sargento", "Tenente", "Major", "Coronel", "General"}
};

// Skins masculinas por cargo
new const CargoSkinM[MAX_FACCOES][MAX_CARGOS_FACCAO] = {
    {102, 107, 269, 105, 270, 86},
    {102, 103, 104, 108, 109, 110},
    {19, 260, 166, 51, 161, 121},
    {33, 123, 268, 122, 133, 128},
    {284, 284, 285, 280, 281, 288},
    {289, 291, 286, 287, 267, 255}
};

// Skins femininas por cargo
new const CargoSkinF[MAX_FACCOES][MAX_CARGOS_FACCAO] = {
    {56, 56, 56, 256, 256, 256},
    {75, 75, 75, 226, 226, 226},
    {69, 69, 69, 219, 219, 219},
    {195, 195, 195, 169, 169, 169},
    {298, 298, 298, 298, 298, 298},
    {263, 263, 263, 263, 263, 263}
};

forward AtualizarCorFaccao(playerid);

stock bool:FaccaoValida(faccao)
{
    return (faccao >= 0 && faccao < MAX_FACCOES);
}

stock CargoValido(cargo)
{
    if(cargo < 0) return 0;
    if(cargo > MAX_CARGOS_FACCAO - 1) return MAX_CARGOS_FACCAO - 1;
    return cargo;
}

stock SkinDaFaccao(faccao, cargo, genero)
{
    if(!FaccaoValida(faccao)) return (genero == 2) ? SKIN_MENDIGA : SKIN_MENDIGO;
    cargo = CargoValido(cargo);
    return (genero == 2) ? CargoSkinF[faccao][cargo] : CargoSkinM[faccao][cargo];
}

// Skin que o jogador deveria usar agora (respeita genero e faccao)
stock SkinAtual(playerid)
{
    if(!FaccaoValida(FaccJogador[playerid]))
    {
        if(RoupaSkinEquipadaIC[playerid] > 0) return RoupaSkinEquipadaIC[playerid];
        return (info[playerid][Genero] == 2) ? SKIN_MENDIGA : SKIN_MENDIGO;
    }
    return SkinDaFaccao(FaccJogador[playerid], FaccCargoJogador[playerid], info[playerid][Genero]);
}

stock AplicarSkinFaccao(playerid)
{
    if(!IsPlayerConnected(playerid)) return 0;
    new skin = SkinAtual(playerid);
    SetPlayerSkin(playerid, skin);
    format(arquivo, sizeof(arquivo), PASTA_CONTAS, PlayerName(playerid));
    if(DOF2_FileExists(arquivo))
    {
        DOF2_SetInt(arquivo, "Skin", skin);
        DOF2_SetInt(arquivo, "Faccao", FaccJogador[playerid]);
        DOF2_SetInt(arquivo, "Cargo", FaccCargoJogador[playerid]);
        DOF2_SaveFile();
    }
    AtualizarCorFaccao(playerid);
    return skin;
}

public AtualizarCorFaccao(playerid)
{
    if(!IsPlayerConnected(playerid)) return 0;
    if(!FaccaoValida(FaccJogador[playerid]))
    {
        SetPlayerColor(playerid, 0xFFFFFFFF);
        return 1;
    }
    SetPlayerColor(playerid, FaccaoCorInt[FaccJogador[playerid]]);
    return 1;
}

stock CarregarFaccao(playerid)
{
    FaccJogador[playerid] = SEM_FACCAO;
    FaccCargoJogador[playerid] = 0;
    format(arquivo, sizeof(arquivo), PASTA_CONTAS, PlayerName(playerid));
    if(!DOF2_FileExists(arquivo)) return 0;
    if(DOF2_IsSet(arquivo, "Faccao"))
    {
        new f = DOF2_GetInt(arquivo, "Faccao");
        if(FaccaoValida(f)) FaccJogador[playerid] = f;
    }
    if(DOF2_IsSet(arquivo, "Cargo")) FaccCargoJogador[playerid] = CargoValido(DOF2_GetInt(arquivo, "Cargo"));
    return 1;
}

stock SalvarFaccaoJogador(playerid)
{
    format(arquivo, sizeof(arquivo), PASTA_CONTAS, PlayerName(playerid));
    if(!DOF2_FileExists(arquivo)) return 0;
    DOF2_SetInt(arquivo, "Faccao", FaccJogador[playerid]);
    DOF2_SetInt(arquivo, "Cargo", FaccCargoJogador[playerid]);
    DOF2_SaveFile();
    return 1;
}

// Copia o nome para um buffer proprio (PlayerName() usa buffer estatico:
// duas chamadas na mesma format mostrariam o mesmo nome duas vezes).
stock NomeJogador(playerid, dest[], size)
{
    GetPlayerName(playerid, dest, size);
    return 1;
}

stock ContarMembrosOnline(faccao)
{
    new total;
    for(new i = 0; i < MAX_PLAYERS; i++)
    {
        if(!IsPlayerConnected(i) || !VerificarLogin[i]) continue;
        if(FaccJogador[i] == faccao) total++;
    }
    return total;
}

stock bool:EhLiderFaccao(playerid)
{
    return (FaccaoValida(FaccJogador[playerid]) && FaccCargoJogador[playerid] == (MAX_CARGOS_FACCAO - 1));
}

stock TagDoJogador(playerid, dest[], size)
{
    if(!FaccaoValida(FaccJogador[playerid]))
    {
        format(dest, size, "Sem faccao");
        return 1;
    }
    format(dest, size, "%s%s {FFFFFF}%s", FaccaoCorTxt[FaccJogador[playerid]], FaccaoNome[FaccJogador[playerid]], CargoNome[FaccJogador[playerid]][FaccCargoJogador[playerid]]);
    return 1;
}

// Aplica faccao+cargo e salva. faccao = -1 remove da faccao.
stock DefinirFaccao(playerid, faccao, cargo)
{
    if(FaccaoValida(faccao))
    {
        FaccJogador[playerid] = faccao;
        FaccCargoJogador[playerid] = CargoValido(cargo);
    }
    else
    {
        FaccJogador[playerid] = SEM_FACCAO;
        FaccCargoJogador[playerid] = 0;
    }
    AplicarSkinFaccao(playerid);
    SalvarFaccaoJogador(playerid);
    return 1;
}

stock MostrarFaccoes(playerid)
{
    new texto[900], linha[150];
    texto[0] = 0;
    for(new f = 0; f < MAX_FACCOES; f++)
    {
        format(linha, sizeof(linha), "%s%-18s {808080}(%d online)\n", FaccaoCorTxt[f], FaccaoNome[f], ContarMembrosOnline(f));
        strcat(texto, linha, sizeof(texto));
    }
    strcat(texto, "{808080}Sem faccao\n", sizeof(texto));
    strcat(texto, "{FFFFFF}\nSelecione uma faccao para ver cargos e skins.", sizeof(texto));
    ShowPlayerDialog(playerid, D_LISTA_FACCOES, DIALOG_STYLE_LIST, "{2E8B57}FACCOES", texto, "Ver", "Fechar");
    return 1;
}

stock MostrarDetalheFaccao(playerid, faccao)
{
    new texto[1600], linha[160];
    texto[0] = 0;
    format(linha, sizeof(linha), "%s%s{FFFFFF} - %d membro(s) online\n\n", FaccaoCorTxt[faccao], FaccaoNome[faccao], ContarMembrosOnline(faccao));
    strcat(texto, linha, sizeof(texto));
    for(new c = 0; c < MAX_CARGOS_FACCAO; c++)
    {
        format(linha, sizeof(linha), "{2E8B57}%d{FFFFFF} - %s {808080}(skin H %d | M %d)\n", c, CargoNome[faccao][c], CargoSkinM[faccao][c], CargoSkinF[faccao][c]);
        strcat(texto, linha, sizeof(texto));
    }
    strcat(texto, "\n{808080}Skins iniciais disponiveis para quem esta sem faccao.\n", sizeof(texto));
    format(linha, sizeof(linha), "{808080}Entrar: /setfaccao [id] %d [cargo] {808080}(admin)", faccao);
    strcat(texto, linha, sizeof(texto));
    ShowPlayerDialog(playerid, D_DETALHE_FACCAO, DIALOG_STYLE_MSGBOX, "{2E8B57}Detalhes da faccao", texto, "Voltar", "Fechar");
    return 1;
}

CMD:faccoes(playerid, params[])
{
    #pragma unused params
    if(!VerificarLogin[playerid]) return 1;
    return MostrarFaccoes(playerid);
}

CMD:faccao(playerid, params[])
{
    new faccao;
    if(!VerificarLogin[playerid]) return 1;
    if(sscanf(params, "d", faccao)) return MostrarFaccoes(playerid);
    if(!FaccaoValida(faccao)) return SCM(playerid, -1, "{FF3333}[FACCAO]{FFFFFF} Faccao invalida. Use /faccoes.");
    return MostrarDetalheFaccao(playerid, faccao);
}

CMD:minhafaccao(playerid, params[])
{
    new linha[200], tag[80];
    #pragma unused params
    if(!VerificarLogin[playerid]) return 1;
    TagDoJogador(playerid, tag, sizeof(tag));
    if(!FaccaoValida(FaccJogador[playerid]))
    {
        format(linha, sizeof(linha), "{FF3333}[FACCAO]{FFFFFF} Voce nao esta em nenhuma faccao. %s{FFFFFF}. Skin atual: %d", tag, GetPlayerSkin(playerid));
        return SCM(playerid, -1, linha);
    }
    format(linha, sizeof(linha), "[FACCAO] %s{FFFFFF} | Skin atual: %d | Membros online: %d", tag, GetPlayerSkin(playerid), ContarMembrosOnline(FaccJogador[playerid]));
    return SCM(playerid, FaccaoCorInt[FaccJogador[playerid]], linha);
}

CMD:skinfaccao(playerid, params[])
{
    #pragma unused params
    if(!VerificarLogin[playerid]) return 1;
    new skin = AplicarSkinFaccao(playerid);
    new linha[120];
    format(linha, sizeof(linha), "{2E8B57}[FACCAO]{FFFFFF} Skin do seu cargo aplicada: %d", skin);
    return SCM(playerid, -1, linha);
}

CMD:setfaccao(playerid, params[])
{
    new id, faccao, cargo = 0, linha[200];
    if(!VerificarLogin[playerid]) return 1;
    if(info[playerid][Admin] < 5) return SCM(playerid, -1, "{FF3333}[ERRO]{FFFFFF} Precisa ser admin nivel 5 ou superior.");
    if(sscanf(params, "ddd", id, faccao, cargo))
    {
        if(sscanf(params, "dd", id, faccao))
            return SCM(playerid, -1, "{FF3333}[ERRO]{FFFFFF} Use: /setfaccao [id] [faccao -1..5] [cargo 0..5]");
    }
    if(!IsPlayerConnected(id) || !VerificarLogin[id]) return SCM(playerid, -1, "{FF3333}[ERRO]{FFFFFF} Jogador nao encontrado ou nao logado.");
    if(faccao < SEM_FACCAO || !FaccaoValida(faccao))
        return SCM(playerid, -1, "{FF3333}[ERRO]{FFFFFF} Faccao invalida. Use -1 para remover ou 0..5. Veja /faccoes.");
    if(FaccaoValida(faccao) && cargo > (MAX_CARGOS_FACCAO - 1))
        return SCM(playerid, -1, "{FF3333}[ERRO]{FFFFFF} Cargo invalido (0..5).");
    DefinirFaccao(id, faccao, cargo);
    if(!FaccaoValida(faccao))
    {
        format(linha, sizeof(linha), "{2E8B57}[FACCAO]{FFFFFF} %s foi removido da faccao.", PlayerName(id));
        SCM(playerid, -1, linha);
        format(linha, sizeof(linha), "{FF3333}[FACCAO]{FFFFFF} Voce foi removido da sua faccao. Skin: %d", GetPlayerSkin(id));
        return SCM(id, -1, linha);
    }
    format(linha, sizeof(linha), "{2E8B57}[FACCAO]{FFFFFF} %s agora e: %s%s {FFFFFF}- %s", PlayerName(id), FaccaoCorTxt[faccao], FaccaoNome[faccao], CargoNome[faccao][CargoValido(cargo)]);
    SCM(playerid, -1, linha);
    SCM(id, FaccaoCorInt[faccao], linha);
    return 1;
}

CMD:promover(playerid, params[])
{
    new id, linha[200], nomeA[MAX_PLAYER_NAME], nomeB[MAX_PLAYER_NAME];
    if(!VerificarLogin[playerid]) return 1;
    if(sscanf(params, "d", id)) return SCM(playerid, -1, "{FF3333}[ERRO]{FFFFFF} Use: /promover [id]");
    if(!IsPlayerConnected(id) || !VerificarLogin[id]) return SCM(playerid, -1, "{FF3333}[ERRO]{FFFFFF} Jogador nao encontrado.");
    if(id == playerid) return SCM(playerid, -1, "{FF3333}[ERRO]{FFFFFF} Voce nao pode se promover.");
    if(!FaccaoValida(FaccJogador[id])) return SCM(playerid, -1, "{FF3333}[ERRO]{FFFFFF} O jogador nao esta em uma faccao.");

    new bool:podeAdmin = (info[playerid][Admin] >= 5);
    new bool:podeLider = (EhLiderFaccao(playerid) && FaccJogador[playerid] == FaccJogador[id]);
    if(!podeAdmin && !podeLider) return SCM(playerid, -1, "{FF3333}[ERRO]{FFFFFF} Apenas o lider da faccao (ou admin 5+) pode promover.");
    if(FaccCargoJogador[id] >= (MAX_CARGOS_FACCAO - 1)) return SCM(playerid, -1, "{FF3333}[ERRO]{FFFFFF} Ele ja esta no cargo maximo.");
    if(podeLider && !podeAdmin && FaccCargoJogador[id] >= FaccCargoJogador[playerid])
        return SCM(playerid, -1, "{FF3333}[ERRO]{FFFFFF} Voce nao pode promover acima do seu proprio cargo.");

    FaccCargoJogador[id]++;
    AplicarSkinFaccao(id);
    SalvarFaccaoJogador(id);
    NomeJogador(playerid, nomeA, sizeof(nomeA)); NomeJogador(id, nomeB, sizeof(nomeB));
    format(linha, sizeof(linha), "%s[FACCAO]{FFFFFF} %s promoveu %s para {FFFFFF}%s {808080}(skin %d)", FaccaoCorTxt[FaccJogador[id]], nomeA, nomeB, CargoNome[FaccJogador[id]][FaccCargoJogador[id]], GetPlayerSkin(id));
    SCM(playerid, -1, linha);
    format(linha, sizeof(linha), "%s[FACCAO]{FFFFFF} Voce foi promovido para {FFFFFF}%s{808080} (skin %d)", FaccaoCorTxt[FaccJogador[id]], CargoNome[FaccJogador[id]][FaccCargoJogador[id]], GetPlayerSkin(id));
    SCM(id, -1, linha);
    return 1;
}

CMD:rebaixar(playerid, params[])
{
    new id, linha[200], nomeA[MAX_PLAYER_NAME], nomeB[MAX_PLAYER_NAME];
    if(!VerificarLogin[playerid]) return 1;
    if(sscanf(params, "d", id)) return SCM(playerid, -1, "{FF3333}[ERRO]{FFFFFF} Use: /rebaixar [id]");
    if(!IsPlayerConnected(id) || !VerificarLogin[id]) return SCM(playerid, -1, "{FF3333}[ERRO]{FFFFFF} Jogador nao encontrado.");
    if(id == playerid) return SCM(playerid, -1, "{FF3333}[ERRO]{FFFFFF} Voce nao pode se rebaixar.");
    if(!FaccaoValida(FaccJogador[id])) return SCM(playerid, -1, "{FF3333}[ERRO]{FFFFFF} O jogador nao esta em uma faccao.");

    new bool:podeAdmin = (info[playerid][Admin] >= 5);
    new bool:podeLider = (EhLiderFaccao(playerid) && FaccJogador[playerid] == FaccJogador[id]);
    if(!podeAdmin && !podeLider) return SCM(playerid, -1, "{FF3333}[ERRO]{FFFFFF} Apenas o lider da faccao (ou admin 5+) pode rebaixar.");
    if(FaccCargoJogador[id] <= 0) return SCM(playerid, -1, "{FF3333}[ERRO]{FFFFFF} Ele ja esta no cargo minimo. Use /expulsar.");

    FaccCargoJogador[id]--;
    AplicarSkinFaccao(id);
    SalvarFaccaoJogador(id);
    NomeJogador(playerid, nomeA, sizeof(nomeA)); NomeJogador(id, nomeB, sizeof(nomeB));
    format(linha, sizeof(linha), "%s[FACCAO]{FFFFFF} %s rebaixou %s para {FFFFFF}%s {808080}(skin %d)", FaccaoCorTxt[FaccJogador[id]], nomeA, nomeB, CargoNome[FaccJogador[id]][FaccCargoJogador[id]], GetPlayerSkin(id));
    SCM(playerid, -1, linha);
    format(linha, sizeof(linha), "%s[FACCAO]{FFFFFF} Voce foi rebaixado para {FFFFFF}%s{808080} (skin %d)", FaccaoCorTxt[FaccJogador[id]], CargoNome[FaccJogador[id]][FaccCargoJogador[id]], GetPlayerSkin(id));
    SCM(id, -1, linha);
    return 1;
}

CMD:expulsar(playerid, params[])
{
    new id, linha[200], nomeA[MAX_PLAYER_NAME], nomeB[MAX_PLAYER_NAME];
    if(!VerificarLogin[playerid]) return 1;
    if(sscanf(params, "d", id)) return SCM(playerid, -1, "{FF3333}[ERRO]{FFFFFF} Use: /expulsar [id]");
    if(!IsPlayerConnected(id) || !VerificarLogin[id]) return SCM(playerid, -1, "{FF3333}[ERRO]{FFFFFF} Jogador nao encontrado.");
    if(id == playerid) return SCM(playerid, -1, "{FF3333}[ERRO]{FFFFFF} Use /sairfaccao para sair.");
    if(!FaccaoValida(FaccJogador[id])) return SCM(playerid, -1, "{FF3333}[ERRO]{FFFFFF} O jogador nao esta em uma faccao.");

    new bool:podeAdmin = (info[playerid][Admin] >= 5);
    new bool:podeLider = (EhLiderFaccao(playerid) && FaccJogador[playerid] == FaccJogador[id]);
    if(!podeAdmin && !podeLider) return SCM(playerid, -1, "{FF3333}[ERRO]{FFFFFF} Apenas o lider da faccao (ou admin 5+) pode expulsar.");

    new faccaoAntiga = FaccJogador[id];
    DefinirFaccao(id, SEM_FACCAO, 0);
    NomeJogador(playerid, nomeA, sizeof(nomeA)); NomeJogador(id, nomeB, sizeof(nomeB));
    format(linha, sizeof(linha), "%s[FACCAO]{FFFFFF} %s expulsou %s da faccao.", FaccaoCorTxt[faccaoAntiga], nomeA, nomeB);
    SCM(playerid, -1, linha);
    SCM(id, -1, "{FF3333}[FACCAO]{FFFFFF} Voce foi expulso da sua faccao.");
    return 1;
}

CMD:sairfaccao(playerid, params[])
{
    new linha[160];
    #pragma unused params
    if(!VerificarLogin[playerid]) return 1;
    if(!FaccaoValida(FaccJogador[playerid])) return SCM(playerid, -1, "{FF3333}[FACCAO]{FFFFFF} Voce nao esta em nenhuma faccao.");
    new faccaoAntiga = FaccJogador[playerid];
    if(EhLiderFaccao(playerid)) SCM(playerid, -1, "{FF3333}[FACCAO]{FFFFFF} Atencao: voce era o lider. Passe o cargo com /setfaccao (admin) para outro membro.");
    DefinirFaccao(playerid, SEM_FACCAO, 0);
    format(linha, sizeof(linha), "%s[FACCAO]{FFFFFF} Voce saiu da faccao. Skin: %d", FaccaoCorTxt[faccaoAntiga], GetPlayerSkin(playerid));
    return SCM(playerid, -1, linha);
}

CMD:membros(playerid, params[])
{
    new linha[160], total = 0, cabeca[120];
    #pragma unused params
    if(!VerificarLogin[playerid]) return 1;
    if(!FaccaoValida(FaccJogador[playerid])) return SCM(playerid, -1, "{FF3333}[FACCAO]{FFFFFF} Voce nao esta em nenhuma faccao.");
    format(cabeca, sizeof(cabeca), "%s[FACCAO]{FFFFFF} Membros online de %s%s{FFFFFF}:", FaccaoCorTxt[FaccJogador[playerid]], FaccaoCorTxt[FaccJogador[playerid]], FaccaoNome[FaccJogador[playerid]]);
    SCM(playerid, -1, cabeca);
    for(new i = 0; i < MAX_PLAYERS; i++)
    {
        if(!IsPlayerConnected(i) || !VerificarLogin[i]) continue;
        if(FaccJogador[i] != FaccJogador[playerid]) continue;
        format(linha, sizeof(linha), "{FFFFFF}%s{808080} (%d) - {FFFFFF}%s", PlayerName(i), i, CargoNome[FaccJogador[i]][FaccCargoJogador[i]]);
        SCM(playerid, -1, linha);
        total++;
    }
    format(linha, sizeof(linha), "{808080}Total: %d online", total);
    SCM(playerid, -1, linha);
    return 1;
}

CMD:convidar(playerid, params[])
{
    new id, linha[200], texto[260];
    if(!VerificarLogin[playerid]) return 1;
    if(sscanf(params, "d", id)) return SCM(playerid, -1, "{FF3333}[ERRO]{FFFFFF} Use: /convidar [id]");
    if(!IsPlayerConnected(id) || !VerificarLogin[id]) return SCM(playerid, -1, "{FF3333}[ERRO]{FFFFFF} Jogador nao encontrado ou nao logado.");
    if(id == playerid) return SCM(playerid, -1, "{FF3333}[ERRO]{FFFFFF} Voce nao pode convidar a si mesmo.");
    if(!FaccaoValida(FaccJogador[playerid])) return SCM(playerid, -1, "{FF3333}[ERRO]{FFFFFF} Voce nao esta em uma faccao.");
    if(!EhLiderFaccao(playerid) && info[playerid][Admin] < 5) return SCM(playerid, -1, "{FF3333}[ERRO]{FFFFFF} Apenas o lider da faccao (ou admin 5+) pode convidar.");
    if(FaccaoValida(FaccJogador[id])) return SCM(playerid, -1, "{FF3333}[ERRO]{FFFFFF} Esse jogador ja esta em uma faccao.");
    if(ConviteDe[id] != -1) return SCM(playerid, -1, "{FF3333}[ERRO]{FFFFFF} Ele ja tem um convite pendente.");
    ConviteDe[id] = playerid;
    ConviteFaccao[id] = FaccJogador[playerid];
    format(texto, sizeof(texto), "%s%s{FFFFFF}\n\nVoce foi convidado por {FFFFFF}%s{FFFFFF}.\nAceitar entra como {FFFFFF}%s{FFFFFF} (skin %d).", FaccaoCorTxt[FaccJogador[playerid]], FaccaoNome[FaccJogador[playerid]], PlayerName(playerid), CargoNome[FaccJogador[playerid]][0], SkinDaFaccao(FaccJogador[playerid], 0, info[id][Genero]));
    ShowPlayerDialog(id, D_CONVITE_FACCAO, DIALOG_STYLE_MSGBOX, "{2E8B57}CONVITE DE FACCAO", texto, "Aceitar", "Recusar");
    format(linha, sizeof(linha), "{2E8B57}[FACCAO]{FFFFFF} Convite enviado para %s.", PlayerName(id));
    SCM(playerid, -1, linha);
    return 1;
}

CMD:recusarconvite(playerid, params[])
{
    #pragma unused params
    if(ConviteDe[playerid] == -1) return SCM(playerid, -1, "{FF3333}[FACCAO]{FFFFFF} Voce nao tem convite pendente.");
    ConviteDe[playerid] = -1;
    ConviteFaccao[playerid] = SEM_FACCAO;
    return SCM(playerid, -1, "{808080}[FACCAO]{FFFFFF} Convite recusado.");
}

CMD:f(playerid, params[])
{
    new linha[300], tag[80], texto[128];
    if(!VerificarLogin[playerid]) return 1;
    if(!FaccaoValida(FaccJogador[playerid])) return SCM(playerid, -1, "{FF3333}[FACCAO]{FFFFFF} Voce nao esta em nenhuma faccao.");
    if(isnull(params)) return SCM(playerid, -1, "{FF3333}[FACCAO]{FFFFFF} Use: /f [mensagem]");
    format(texto, sizeof(texto), "%s", params);
    for(new j=0; texto[j]!=EOS; j++) { if(texto[j]=='{') texto[j]='('; else if(texto[j]=='}') texto[j]=')'; }
    format(tag, sizeof(tag), "%s", PlayerName(playerid));
    format(linha, sizeof(linha), "%s(radio) %s: %s", FaccaoCorTxt[FaccJogador[playerid]], tag, texto);
    for(new i = 0; i < MAX_PLAYERS; i++)
    {
        if(!IsPlayerConnected(i) || !VerificarLogin[i]) continue;
        if(FaccJogador[i] == FaccJogador[playerid]) ChatFalaUmIC(i, FaccaoCorInt[FaccJogador[playerid]], linha);
    }
    return 1;
}
//~~~~~~~~~~~~~~~~~~~~~~~~ fim do sistema de faccoes ~~~~~~~~~~~~~~~~~~~~~~~~~~~

#include "sistema.inc"
#include "emprego_obra.inc"

main()
{
	print("\n----------------------------------");
	print(" Gamemode iniciado com sucesso");
	print("----------------------------------\n");
}

public OnGameModeInit()
{
    ManualVehicleEngineAndLights();
    if(!EditorMapaIniciarBancoIC()) { print("[EDITOR] Banco indisponivel ou invalido: servidor encerrado para proteger o mapa."); SendRconCommand("exit"); return 0; }
    ShowPlayerMarkers(0);
	ShowNameTags(1);
    SetNameTagDrawDistance(35.0);
	UsePlayerPedAnims();
	DisableInteriorEnterExits();
 	EnableStuntBonusForAll(0);
    UltimaHoraPaydayIC = HoraPaydayIC();
    SetTimer("PaydayImperioIC", 1000, true);
    SetTimer("AtualizarFome", 60000, true);
    HUD_TimerRapidoIC = SetTimer("HUDAtualizacaoRapidaIC", 200, true);
    SetTimer("SyncAcessoriosIC", 1200, true);
    ObraIniciarMapaIC();
    CarregarLojas();
    CarregarAjustesIC();
    if(!NegocioIniciarDBIC() || !CarregarPortasIC() || !IniciarPontosFixosIC() || !NegocioValidarCatalogoIC())
    { print("[NEGOCIO] Banco ou dados invalidos; servidor encerrado para proteger contas."); SendRconCommand("exit"); return 0; }
    BancoIniciarIC();
    printf("[BANCO-20261107] dois caixas ativos; cmd_interagir indice=%d.",funcidx("cmd_interagir"));
    LogInterioresIC();
    printf("[LOJAS-20261107] GM_LOJAS ativa; banco OK; cmd_comprarloja indice=%d.",funcidx("cmd_comprarloja"));
    for(new i = 0; i < MAX_PLAYERS; i++) { AcaoSlot[i] = -1; }
    SetTimer("ChecarBotaoAcaoIC", 400, true);
    MapaOffCarregarIC();
    ObjetosParciaisAplicarIC();
    MapaCarregarIC();
    SetGameModeText("Roleplay");
    return 1;
}

public OnGameModeExit()
{
    if(HUD_TimerRapidoIC) KillTimer(HUD_TimerRapidoIC);
    EditorMapaFecharBancoIC();
    NegocioFecharDBIC();
    DOF2_Exit();
    return 1;
}

public OnPlayerRequestClass(playerid, classid)
{
    #pragma unused classid
    if(VerificarLogin[playerid] || AutenticacaoPedidaIC[playerid]) return 1;
    AutenticacaoPedidaIC[playerid] = true;
    VSenha[playerid] = "-1"; VGenero[playerid] = -1; TentativasSenha[playerid] = 0;
    LimparChat(playerid, 30); TogglePlayerSpectating(playerid, 1);
    InterpolateCameraPos(playerid, 828.892395, -1470.234985, 159.147048, 1855.578247, -1356.315795, 106.570388, 90000);
    InterpolateCameraLookAt(playerid, 833.859008, -1469.715087, 158.897155, 1860.529296, -1355.671020, 106.302513, 90000);
    SetPlayerColor(playerid, 0xFFFF00AA); AuthPedirIC(playerid,true);
    return 1;
}

// Remove somente as cinco pecas do Pier Celeste do cache em uso.
// Jardim e praia (15520/15521), Cristo e demais estruturas nao sao alterados.
stock RemoverPierCelesteIC(playerid)
{
    RemoveBuildingForPlayer(playerid, 17716, -910.862, -2820.841, 1.500, 2.0); // pier
    RemoveBuildingForPlayer(playerid, 17718, -879.647, -2875.125, 1.500, 2.0); // pavilhao no mar
    RemoveBuildingForPlayer(playerid, 17720, -935.477, -2778.033, 1.500, 2.0); // portico inferior
    RemoveBuildingForPlayer(playerid, 17718, -960.899, -2739.062, 31.650, 2.0); // mirante superior
    RemoveBuildingForPlayer(playerid, 17720, -962.052, -2725.611, 31.650, 2.0); // portico superior
    return 1;
}

// Retira todas as pecas e LODs do Mercadao (rpgx_area.IPL).
stock RemoverMercadaoIC(playerid)
{
    static const modelos[] = {
        17237, 17238, 17239, 17240, 17200, 17201, 17202, 17203, 17204, 17205, 17206, 17241, 17208, 17209, 17242, 17243, 17244, 17245, 17246, 17247, 17248, 17216, 17249, 17250, 17251, 17252, 17253, 17254, 17255, 17256, 17257, 17258, 17259, 17224, 17260, 17261, 17262, 17263, 17264, 17265, 17266, 17267, 17268, 17269, 17270, 17234, 17271, 17272, 17273, 17274, 17275, 17276, 17277, 17278, 17279, 17280, 17281, 17282, 17283, 17284, 17285
    };
    for(new i=0; i<sizeof(modelos); i++)
        RemoveBuildingForPlayer(playerid, modelos[i], -1028.0, -2516.0, 36.097, 2.0);
    return 1;
}

new ArmaTrocaUltimoIC[MAX_PLAYERS];
#include "remover_praca.inc"

public OnPlayerConnect(playerid)
{
    BancoLimparIC(playerid);
    FixaJogadorIC[playerid]=-1;
    ObraResetIC(playerid);
    RemoverPracaPrefeituraIC(playerid);
    CVResetIC(playerid);
    VeloResetPlayerIC(playerid);
    CriarIntModeloIC[playerid]=-1; CriarIntNomeIC[playerid][0]=EOS;
    AutenticacaoPedidaIC[playerid]=false;EstadoNascimentoIC[playerid]=0;
    FeridoAtivoIC[playerid]=false;FeridoFimIC[playerid]=0;UltimaValidaIC[playerid]=false;
    TelaNascerProntaIC[playerid]=false;DestinoUltimaIC[playerid]=false;VidaGuardadaIC[playerid]=100.0;ColeteGuardadoIC[playerid]=0.0;
    SpawnSeqIC[playerid]++;
    ArmaTrocaUltimoIC[playerid]=0;
    EditorMapaLimparPendenteIC(playerid);
    EditorMapaAplicarPlayerIC(playerid);
    RemoverPierCelesteIC(playerid);
    RemoverMercadaoIC(playerid);
    AcaoVisivel[playerid] = false;
    AcaoSlot[playerid] = -1;
    AcaoTipo[playerid] = 0;
    info[playerid][Admin] = 0;
    VozGerarTokenIC(playerid);
    Trabalhando[playerid] = 0;
    CarregarTextdrawPlayer(playerid);
    TeleporteMapaTimer[playerid] = 0;
    JogadorCongelado[playerid] = 0;
    VerificarLogin[playerid] = false;
    XPImperioIC[playerid] = 0;
    LoginPaydayIC[playerid] = 0;
    HUD_Ativo[playerid] = false;
    MapaResetPlayerIC(playerid);
    Fome[playerid] = 100;
    UltimaRefeicao[playerid] = 0;
    LojaEscolhida[playerid] = -1;
    RoupaCategoriaIC[playerid] = -1; RoupaItemIC[playerid] = -1; RoupaModeloIC[playerid] = 0;
    RoupaPreviewIC[playerid] = false; RoupaSkinEquipadaIC[playerid] = -1; RoupaPreviewAceVagaIC[playerid] = 0; RoupaPreviewAceModeloIC[playerid] = 0; RoupaPreviewAceOssoIC[playerid] = 0;
    NegocioIndicePendenteIC[playerid] = -1;
    HUD_UltimoCheck[playerid] = 0;
    HUD_UltimoEnvio[playerid] = 0;
    FaccJogador[playerid] = SEM_FACCAO;
    FaccCargoJogador[playerid] = 0;
    ConviteDe[playerid] = -1;
    ConviteFaccao[playerid] = SEM_FACCAO;
	return 1;
}

public OnPlayerDisconnect(playerid, reason)
{
    BancoLimparIC(playerid);
    ObraFinalizarIC(playerid,false);
    CVSairIC(playerid);
    SpawnSeqIC[playerid]++; AutenticacaoPedidaIC[playerid]=false; VSenha[playerid]="-1";
    EditorSetaLimparIC(playerid);
    EditorMapaLimparPendenteIC(playerid);
    AcaoVisivel[playerid] = false;
    AcaoSlot[playerid] = -1;
    AcaoTipo[playerid] = 0;
    if(TeleporteMapaTimer[playerid] != 0)
    {
        KillTimer(TeleporteMapaTimer[playerid]);
        TeleporteMapaTimer[playerid] = 0;
    }
    if(VerificarLogin[playerid] == true)
    {
        SalvarDados(playerid);
    }
	return 1;
}

public OnPlayerSpawn(playerid)
{
    ObraFinalizarIC(playerid,false);
    if(!VerificarLogin[playerid]) { Kick(playerid); return 1; }
    if(FeridoAtivoIC[playerid])
    {
        EstadoNascimentoIC[playerid]=N_JOGANDO;SpawnSeqIC[playerid]++;
        FeridoAplicarPoseIC(playerid);
        SetTimerEx("FeridoPrepararIC",1200,false,"ii",playerid,SpawnSeqIC[playerid]);
        SetTimerEx("FeridoFallbackIC",75000,false,"ii",playerid,SpawnSeqIC[playerid]);
    }
    else if(EstadoNascimentoIC[playerid]==N_APARECENDO)
    {
        EstadoNascimentoIC[playerid]=N_JOGANDO;
        if(DestinoUltimaIC[playerid]) {
            SetPlayerInterior(playerid,UltimoInteriorIC[playerid]);SetPlayerVirtualWorld(playerid,UltimoMundoIC[playerid]);
            SetPlayerPos(playerid,info[playerid][PosX],info[playerid][PosY],info[playerid][PosZ]);SetPlayerFacingAngle(playerid,info[playerid][PosR]);
            RestaurarSaidaFixaIC(playerid);
        } else {
            SetPlayerInterior(playerid,0);SetPlayerVirtualWorld(playerid,0);
            SetPlayerPos(playerid,SPAWN_PRINCIPAL_X,SPAWN_PRINCIPAL_Y,SPAWN_PRINCIPAL_Z);SetPlayerFacingAngle(playerid,SPAWN_PRINCIPAL_R);
        }
        SetPlayerHealth(playerid,VidaGuardadaIC[playerid]);SetPlayerArmour(playerid,ColeteGuardadoIC[playerid]);
        SetCameraBehindPlayer(playerid);TogglePlayerControllable(playerid,1);
    }
    if(JogadorCongelado[playerid]==1) TogglePlayerControllable(playerid,0);
    DancaIniciarIC(playerid);SetPlayerSkin(playerid,SkinAtual(playerid));AtualizarCorFaccao(playerid);
    AplicarAcessoriosSalvosIC(playerid);MapaAplicarOffIC(playerid);
    cmd_ichud(playerid, "");
    return 1;
}

public OnPlayerTakeDamage(playerid, issuerid, Float:amount, weaponid, bodypart)
{
    #pragma unused issuerid,weaponid,bodypart
    if(!VerificarLogin[playerid] || EstadoNascimentoIC[playerid]!=N_JOGANDO) return 1;
    if(FeridoAtivoIC[playerid]) { SetPlayerHealth(playerid,100.0);return 1; }
    new Float:hp,Float:colete;GetPlayerHealth(playerid,hp);GetPlayerArmour(playerid,colete);
    // Melhor esforco: o cliente pode aplicar a morte antes desta resposta. OnPlayerDeath preserva o local como fallback.
    if(amount>0.0 && hp>0.0 && hp+colete<=amount+0.01) FeridoIniciarIC(playerid);
    return 1;
}

public OnPlayerDeath(playerid, killerid, reason)
{
    ObraFinalizarIC(playerid,false);
    PararDancaIC(playerid);
    if(VerificarLogin[playerid] && EstadoNascimentoIC[playerid]==N_JOGANDO)
    {
        if(!FeridoAtivoIC[playerid]) {
            FeridoCapturarIC(playerid);FeridoAtivoIC[playerid]=true;FeridoFimIC[playerid]=gettime()+60;
        }
        EstadoNascimentoIC[playerid]=N_JOGANDO;FeridoSpawnInfoIC(playerid);FeridoSalvarIC(playerid);
    }
    return 1;
}

public OnVehicleSpawn(vehicleid)
{
    VeloLimparVeiculoIC(vehicleid);
	return 1;
}

public OnVehicleDeath(vehicleid, killerid)
{
	return 1;
}

public OnPlayerText(playerid, text[])
{
    if(VerificarLogin[playerid] == false)
	{
		MensagemText(playerid, "~r~ERRO: ~w~Voce nao pode falar no chat.");
		return 0;
	}
    new fac = FaccJogador[playerid], cor = 0xFFFFFFFF, linhaChat[200], textoSeguro[145], codigo[12] = "{FFFFFF}";
    if(FaccaoValida(fac)) { cor = FaccaoCorInt[fac]; format(codigo, sizeof(codigo), "%s", FaccaoCorTxt[fac]); }
    // Nao permite que jogadores coloquem codigos de cor na fala.
    format(textoSeguro, sizeof(textoSeguro), "%s", text);
    for(new i=0; textoSeguro[i] != EOS; i++) { if(textoSeguro[i] == '{') textoSeguro[i] = '('; else if(textoSeguro[i] == '}') textoSeguro[i] = ')'; }
    SetPlayerChatBubble(playerid, textoSeguro, cor, 35.0, 6000);
    format(linhaChat, sizeof(linhaChat), "%s%s: %s", codigo, PlayerName(playerid), textoSeguro);
    ChatFalaTodosIC(cor, linhaChat);
    return 0;
}

public OnPlayerCommandReceived(playerid, cmdtext[])
{
    if(!strcmp(cmdtext,"/ichud",true) && VerificarLogin[playerid]) return 1;
    if(!VerificarLogin[playerid] || FeridoAtivoIC[playerid] || EstadoNascimentoIC[playerid]!=N_JOGANDO) return 0;
    return 1;
}

public OnPlayerCommandPerformed(playerid, cmdtext[], success)
{
    if(success) return 1;
    new cmd[64], i=0, j=0;
    while(cmdtext[i] != EOS && cmdtext[i] <= ' ') i++;
    new bool:temBarra = cmdtext[i] == '/';
    while(cmdtext[i] == '/') i++;
    while(cmdtext[i] > ' ' && j < sizeof(cmd)-1) cmd[j++]=tolower(cmdtext[i++]);
    cmd[j]=EOS;
    // Alguns clientes transmitem o botao sem barra. Preserva as pontes existentes.
    if(!temBarra)
    {
        if(!strcmp(cmd,"entrar",true)) return CallLocalFunction("cmd_entrar","is",playerid,"");
        if(!strcmp(cmd,"sair",true)) return CallLocalFunction("cmd_sair","is",playerid,"");
        if(!strcmp(cmd,"obraacao",true)) return CallLocalFunction("cmd_obraacao","is",playerid,"");
        return 1;
    }
    // success tambem pode ser zero em um comando valido; nao o chame de inexistente.
    new funcao[70]; format(funcao,sizeof funcao,"cmd_%s",cmd);
    if(funcidx(funcao) != -1) return 1;
    // Protocolos internos nao implementados pelo servidor nao devem poluir o chat.
    if(!strcmp(cmd,"sec",true) || !strcmp(cmd,"pvp",true)) return 1;
    if(cmd[0]) SCM(playerid,-1,"{FF3333}[ERRO]{FFFFFF} Esse Comando Que Você digitou não existe!");
    return 1;
}

public OnPlayerCommandText(playerid, cmdtext[])
{
	return 0;
}

public OnPlayerEnterVehicle(playerid, vehicleid, ispassenger)
{
	return 1;
}

public OnPlayerExitVehicle(playerid, vehicleid)
{
	return 1;
}

public OnPlayerStateChange(playerid, newstate, oldstate)
{
    CVEstadoIC(playerid,newstate,oldstate);

	return 1;
}

public OnPlayerEnterCheckpoint(playerid)
{
    if(ObraEtapaIC[playerid]!=OBRA_ETAPA_FORA_IC) return ObraCheckpointIC(playerid); // coleta/entrega automaticas
    DisablePlayerCheckpoint(playerid);
	return 1;
}

public OnPlayerLeaveCheckpoint(playerid)
{
	return 1;
}

public OnPlayerEnterRaceCheckpoint(playerid)
{
	return 1;
}

public OnPlayerLeaveRaceCheckpoint(playerid)
{
	return 1;
}

public OnRconCommand(cmd[])
{
	return 1;
}

public OnPlayerRequestSpawn(playerid)
{
    return (VerificarLogin[playerid] && EstadoNascimentoIC[playerid]!=N_SCOLHENDO);
}

public OnObjectMoved(objectid)
{
	return 1;
}

public OnPlayerObjectMoved(playerid, objectid)
{
	return 1;
}

public OnPlayerPickUpPickup(playerid, pickupid)
{
	return 1;
}

public OnVehicleMod(playerid, vehicleid, componentid)
{
	return 1;
}

public OnVehiclePaintjob(playerid, vehicleid, paintjobid)
{
	return 1;
}

public OnVehicleRespray(playerid, vehicleid, color1, color2)
{
	return 1;
}

forward QuebrarText(playerid);
forward UmSegundo();

public OnPlayerSelectedMenuRow(playerid, row)
{
	return 1;
}

public OnPlayerExitedMenu(playerid)
{
	return 1;
}

public OnPlayerInteriorChange(playerid, newinteriorid, oldinteriorid)
{
	return 1;
}

public OnPlayerKeyStateChange(playerid, newkeys, oldkeys)
{
    // danca para sozinha quando o jogador anda/pula
    if(DancaAtualIC[playerid] >= 0 && (newkeys & (KEY_SPRINT | KEY_JUMP)) && !(oldkeys & (KEY_SPRINT | KEY_JUMP)))
    {
        PararDancaIC(playerid);
    }
    if(newkeys & KEY_YES)
    {

    }
	return 1;
}

public OnRconLoginAttempt(ip[], password[], success)
{
	return 1;
}

public OnPlayerUpdate(playerid)
{
    VeloAmostraJogadorIC(playerid);
    return 1;
}

// Verifica mesmo quando o jogador esta parado; EnviarHUDImperio so transmite
// quando algo mudou (ou no heartbeat ja existente), sem enviar 5x por segundo a toa.
public HUDAtualizacaoRapidaIC()
{
    new agora = GetTickCount();
    for(new playerid = 0; playerid < MAX_PLAYERS; playerid++)
    {
        if(!IsPlayerConnected(playerid) || !HUD_Ativo[playerid] || !VerificarLogin[playerid]) continue;
        HUD_UltimoCheck[playerid] = agora;
        EnviarHUDImperio(playerid, false);
    }
    return 1;
}

public OnPlayerStreamIn(playerid, forplayerid)
{
	return 1;
}

public OnPlayerStreamOut(playerid, forplayerid)
{
	return 1;
}

public OnVehicleStreamIn(vehicleid, forplayerid)
{
	return 1;
}

public OnVehicleStreamOut(vehicleid, forplayerid)
{
	return 1;
}

public OnDialogResponse(playerid, dialogid, response, listitem, inputtext[])
{
    if(dialogid>=9520 && dialogid<=9524) return BancoRespostaIC(playerid,dialogid,response,listitem,inputtext);
    if(dialogid==D_LOGIN_IC || dialogid==D_CADASTRO_IC) return AuthRespostaIC(playerid,dialogid,response,inputtext);
    if(dialogid==D_NASCER_IC || dialogid==D_NASCER_NATIVE_IC || dialogid==D_FERIDO_IC || dialogid==D_FERIDO_NATIVE_IC || dialogid==D_INV_IC)
        return RespostaInterfaceIC(playerid,dialogid,response,listitem,inputtext);
    if(dialogid == 9494) return EditorMapaRespostaIC(playerid,response);
    if(dialogid == D_DANCA_TELA_IC || dialogid == D_DANCA_LISTA_IC)
    {
        return ProcessarDancaDialogIC(playerid, dialogid, response, listitem, inputtext);
    }
    if(dialogid == D_ACE_EDITOR_HTML_IC)
    {
        return ProcessarEditorHTMLIC(playerid, response, inputtext);
    }
    if(dialogid == D_ACE_EDITOR_IC)
    {
        return ProcessarEditorIC(playerid, response, listitem);
    }
    if(dialogid == D_ACE_LISTA_IC)
    {
        return ProcessarListaAcessoriosIC(playerid, response, listitem);
    }
    if(dialogid == D_ACESSORIOS_IC || dialogid == D_CELULAR_IC)
    {
        return ProcessarBCUIIC(playerid, response, inputtext);
    }
    if(dialogid == D_COMPRAR_NEGOCIO_IC) return NegocioConfirmarCompraIC(playerid,response);
    if(dialogid == D_CRIARINT_NOME_IC || dialogid == D_CRIARINT_PRECO_IC) return ProcessarDadosPortaIC(playerid,dialogid,response,inputtext);
    if(dialogid == D_IRINT_IC || dialogid == D_CRIARINT_IC)
    {
        return ProcessarListaInteriorIC(playerid, dialogid, response, listitem);
    }
    if(dialogid == D_LISTA_FACCOES)
    {
        if(!response) return 1;
        if(listitem >= MAX_FACCOES) return 1;
        return MostrarDetalheFaccao(playerid, listitem);
    }
    if(dialogid == D_DETALHE_FACCAO)
    {
        if(!response) return 1;
        return MostrarFaccoes(playerid);
    }
    if(dialogid == D_CONVITE_FACCAO)
    {
        new quem = ConviteDe[playerid];
        new faccao = ConviteFaccao[playerid];
        ConviteDe[playerid] = -1;
        ConviteFaccao[playerid] = SEM_FACCAO;
        if(!response) return SCM(playerid, -1, "{808080}[FACCAO]{FFFFFF} Convite recusado.");
        if(!FaccaoValida(faccao)) return SCM(playerid, -1, "{FF3333}[FACCAO]{FFFFFF} Esse convite nao e mais valido.");
        if(FaccaoValida(FaccJogador[playerid])) return SCM(playerid, -1, "{FF3333}[FACCAO]{FFFFFF} Voce ja esta em uma faccao.");
        DefinirFaccao(playerid, faccao, 0);
        new linhaC[200];
        TagDoJogador(playerid, linhaC, 80);
        format(linhaC, sizeof(linhaC), "%s[FACCAO]{FFFFFF} Voce entrou na faccao {FFFFFF}%s {808080}(skin %d)", FaccaoCorTxt[faccao], FaccaoNome[faccao], GetPlayerSkin(playerid));
        SCM(playerid, -1, linhaC);
        if(IsPlayerConnected(quem) && VerificarLogin[quem])
        {
            format(linhaC, sizeof(linhaC), "%s[FACCAO]{FFFFFF} %s aceitou o convite e entrou na faccao.", FaccaoCorTxt[faccao], PlayerName(playerid));
            SCM(quem, -1, linhaC);
        }
        return 1;
    }
    if(dialogid == D_ROUPAS_MENU_IC || dialogid == D_ROUPAS_ITENS_IC || dialogid == D_ROUPAS_ACAO_IC)
        return ProcessarRoupasDialogIC(playerid, dialogid, response, listitem);
    if(dialogid == D_LOJA_IC)
    {
        if(response) ComprarLojaIC(playerid, listitem);
        return 1;
    }
    if(dialogid == D_MAPA_IC)
    {
        // A interface ja desenha o ponto localmente. Nao teleporta jogador pelo mapa.
        return 1;
    }
    if(dialogid == 9465)
    {
        if(!response || !VerificarLogin[playerid]) return 1;
        new vazio[1];
        switch(listitem)
        {
            case 0: cmd_fome(playerid, vazio);
            case 1: cmd_comer(playerid, vazio);
            case 2: cmd_dancar(playerid, vazio);
            case 3: cmd_parardanca(playerid, vazio);
            case 4: cmd_comandos(playerid);
        }
        return 1;
    }

    if(dialogid == D_SENHA)
    {
        if(response)
        {
            if(strlen(inputtext) < 5 || strlen(inputtext) > 20)
            {
                MensagemText(playerid, "~r~ERRO: ~w~Voce informou uma senha muito pequena ou muito grande, informe senha maior que 5 e menor que 20");
            }
            else
            {
                format(VSenha[playerid], 20, inputtext);
				for(new i; i < strlen(inputtext); i++)
				{
					inputtext[i] = ']';
				}
                PlayerTextDrawSetString(playerid, TextdrawRegistro[7][playerid], inputtext);
				PlayerTextDrawShow(playerid, TextdrawRegistro[7][playerid]);
            	SelectTextDraw(playerid, 0xFF0000AA);
            }
        }
        else
        {
            SelectTextDraw(playerid, 0xFF0000AA);
        }
    }
    if(dialogid == D_GENERO)
    {
        if(VerificarLogin[playerid] || !strcmp(VSenha[playerid],"-1")) return 1;
        format(arquivo,sizeof(arquivo),PASTA_CONTAS,PlayerName(playerid));
        if(DOF2_FileExists(arquivo)) { VSenha[playerid]="-1";return AuthPedirIC(playerid,false); }
        if(response)
        {
            if(listitem < 0 || listitem > 1) return ShowPlayerDialog(playerid, D_GENERO, DIALOG_STYLE_LIST, "Genero", "1. Masculino\n2. Feminino", "Proximo", "");
            if(listitem == 0)
            {
                VGenero[playerid] = 1;
                CriarDadosPlayer(playerid);
            }
            if(listitem == 1)
            {
                VGenero[playerid] = 2;
                CriarDadosPlayer(playerid);
            }
        }
        else
        {
            return ShowPlayerDialog(playerid, D_GENERO, DIALOG_STYLE_LIST, "Genero", "1. Masculino\n2. Feminino", "Proximo", "");
        }
    }
	return 1;
}

public OnPlayerClickPlayerTextDraw(playerid, PlayerText:playertextid)
{
    if(playertextid != INVALID_PLAYER_TEXT_DRAW)
	{
        if(playertextid == TextdrawRegistro[7][playerid]) // Botao Senha
		{
            if(EstaRegistrado[playerid] == false)
			{
				CancelSelectTextDraw(playerid);
				ShowPlayerDialog(playerid, D_SENHA, DIALOG_STYLE_PASSWORD, "Senha", "Informe abaixo uma senha para registrar-se.", "Pronto", "Voltar");
			}
            if(EstaRegistrado[playerid] == true)
			{
				CancelSelectTextDraw(playerid);
				ShowPlayerDialog(playerid, D_SENHA, DIALOG_STYLE_PASSWORD, "Senha", "Informe abaixo sua senha para logar no servidor.", "Pronto", "Voltar");
			}
        }
        if(playertextid == TextdrawRegistro[8][playerid])
		{
            if(EstaRegistrado[playerid] == false)
            {
                if(new_strcmp(VSenha[playerid], "-1"))
				{
					return MensagemText(playerid, "~r~ERRO: ~w~Voce nao digitou a senha na textdraw de senha.");
				}
                else
                {
                    ShowPlayerDialog(playerid, D_GENERO, DIALOG_STYLE_LIST, "Genero", "1. Masculino\n2. Feminino", "Proximo", "");

					for(new i; i < 10; i++)
					{
						PlayerTextDrawHide(playerid, TextdrawRegistro[i][playerid]);
					}
					CancelSelectTextDraw(playerid);
                }
            }
            else if(EstaRegistrado[playerid] == true)
			{
                if(new_strcmp(VSenha[playerid], "-1"))
				{
					return MensagemText(playerid, "~r~ERRO: ~w~Voce nao digitou a senha na textdraw de senha.");
				}
                format(arquivo, sizeof(arquivo), PASTA_CONTAS, PlayerName(playerid));
				if(!new_strcmp(VSenha[playerid], DOF2_GetString(arquivo, "Senha")))
				{
                    if(TentativasSenha[playerid] < 3)
					{
						new string[120];
						TentativasSenha[playerid] ++;
						format(string, sizeof(string), "~r~ERRO: ~w~Voce informou sua senha incorretamente, informe sua senha corretamente (%02d/03).", TentativasSenha[playerid]);
						MensagemText(playerid, string);
					}
                    else
                    {
                        Kick(playerid);
                    }
                }
                else
                {
                    for(new i; i < 10; i++)
					{
						PlayerTextDrawHide(playerid, TextdrawRegistro[i][playerid]);
					}
					CancelSelectTextDraw(playerid);
					CarregarDadosPlayer(playerid);
                }
            }
        }
    }
    return 1;
}

public OnPlayerClickMap(playerid, Float:fX, Float:fY, Float:fZ)
{
    if(!VerificarLogin[playerid] || FeridoAtivoIC[playerid] || EstadoNascimentoIC[playerid]!=N_JOGANDO) return 1;

    if(TeleporteMapaTimer[playerid] != 0)
    {
        KillTimer(TeleporteMapaTimer[playerid]);
        TeleporteMapaTimer[playerid] = 0;
    }

    // O mapa principal representa o mundo exterior.
    SetPlayerInterior(playerid, 0);
    SetPlayerVirtualWorld(playerid, 0);

    new vehicleid = GetPlayerVehicleID(playerid);
    new playerstate = GetPlayerState(playerid);
    if(vehicleid > 0 && (playerstate == PLAYER_STATE_DRIVER || playerstate == PLAYER_STATE_PASSENGER))
    {
        SetVehicleVirtualWorld(vehicleid, 0);
        LinkVehicleToInterior(vehicleid, 0);
        SetVehiclePos(vehicleid, fX, fY, fZ + 100.0);
        SCM(playerid, 0x2E8B57FF, "| MAPA | Veiculo teleportado para o ponto marcado.");
        return 1;
    }

    // Primeiro carrega a area. O timer ajusta o Z ao chao logo em seguida.
    SetPlayerPos(playerid, fX, fY, fZ + 1000.0);
    TeleporteMapaTimer[playerid] = SetTimerEx("FinalizarTeleporteMapa", 1000, false, "dfff", playerid, fX, fY, fZ);
    SCM(playerid, 0x2E8B57FF, "| MAPA | Teleportando para o ponto marcado...");
    return 1;
}

forward FinalizarTeleporteMapa(playerid, Float:fX, Float:fY, Float:fZ);
public FinalizarTeleporteMapa(playerid, Float:fX, Float:fY, Float:fZ)
{
    TeleporteMapaTimer[playerid] = 0;
    if(!IsPlayerConnected(playerid)) return 1;

    // Como o jogador ja esta no local, o FindZ nao precisa buscar longe.
    SetPlayerPosFindZ(playerid, fX, fY, fZ + 1000.0);
    SCM(playerid, 0x2E8B57FF, "| MAPA | Teleporte concluido.");
    return 1;
}

public OnPlayerClickPlayer(playerid, clickedplayerid, source)
{
	return 1;
}

public QuebrarText(playerid)
{
	return PlayerTextDrawHide(playerid, TextdrawRegistro[9][playerid]);
}

//~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
// Canal legado consumido pelo APK; dados reais, sem valores de fome artificiais.
CMD:ichud(playerid, params[])
{
    #pragma unused params
    if(!VerificarLogin[playerid]) return 1;
    HUD_Ativo[playerid] = true;
    HUD_UltimaVida[playerid] = -1;
    HUD_UltimaFome[playerid] = -1;
    HUD_UltimaArma[playerid] = -1;
    HUD_UltimaMunicao[playerid] = -1;
    HUD_UltimoColete[playerid] = -1;
    HUD_UltimoDinheiro[playerid] = cellmin;
    HUD_UltimoNivel[playerid] = cellmin;
    HUD_UltimoEnvio[playerid] = GetTickCount();
    EnviarHUDImperio(playerid, true);
    EnviarIconesMinimapaIC(playerid);
    return 1;
}


// Envio em blocos para ficar abaixo do limite de mensagens SA-MP.
// Os dados mt usam categorias da interface Android; o radar GTA fica oculto.
stock EnviarIconesMinimapaIC(playerid)
{
    new const codigos[]="0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz-_";
    new msg[130], bloco[90], tipo, gx, gy, qtd=0;
    format(msg,sizeof msg,"%cHUD%c{\"mtc\":1}",167,167);
    SendClientMessage(playerid,-1,msg);
    for(new i=0;i<sizeof IconesFixosIC;i++)
    {
        switch(IconesFixosIC[i][ITipo])
        {
            case 6: tipo=16; // armas
            case 10: tipo=17; // comida
            case 17: tipo=14; // mercado
            case 22: tipo=0; // hospital
            case 30: tipo=1; // policia
            case 45: tipo=15; // roupas
            case 49: tipo=18; // bar
            default: continue;
        }
        if(IconesFixosIC[i][IX] < -3000.0 || IconesFixosIC[i][IX] > 3000.0 || IconesFixosIC[i][IY] < -3000.0 || IconesFixosIC[i][IY] > 3000.0) continue;
        gx=floatround((IconesFixosIC[i][IX]+3000.0)*4095.0/6000.0);
        gy=floatround((IconesFixosIC[i][IY]+3000.0)*4095.0/6000.0);
        bloco[qtd++]=codigos[tipo];bloco[qtd++]=codigos[gx/64];bloco[qtd++]=codigos[gx%64];bloco[qtd++]=codigos[gy/64];bloco[qtd++]=codigos[gy%64];
        if(qtd>=75 || i==sizeof IconesFixosIC-1)
        {
            bloco[qtd]=EOS;
            format(msg,sizeof msg,"%cHUD%c{\"mt\":\"%s\"}",167,167,bloco);
            SendClientMessage(playerid,-1,msg);qtd=0;
        }
    }
    if(qtd>0) { bloco[qtd]=EOS; format(msg,sizeof msg,"%cHUD%c{\"mt\":\"%s\"}",167,167,bloco); SendClientMessage(playerid,-1,msg); }
    return 1;
}

stock EnviarHUDImperio(playerid, bool:forcar)
{
    new Float:vida, Float:colete;
    GetPlayerHealth(playerid, vida);
    GetPlayerArmour(playerid, colete);
    new hp = FeridoAtivoIC[playerid] ? 0 : floatround(vida), ar = floatround(colete);
    new dinheiro = GetPlayerMoney(playerid), nivel = GetPlayerScore(playerid);
    new arma = GetPlayerWeapon(playerid), municao = GetPlayerAmmo(playerid);
    new tick = GetTickCount();
    if(!forcar && hp == HUD_UltimaVida[playerid] && ar == HUD_UltimoColete[playerid] &&
       dinheiro == HUD_UltimoDinheiro[playerid] && nivel == HUD_UltimoNivel[playerid] && Fome[playerid] == HUD_UltimaFome[playerid] && arma == HUD_UltimaArma[playerid] && municao == HUD_UltimaMunicao[playerid] &&
       tick - HUD_UltimoEnvio[playerid] < 10000) return 1;
    HUD_UltimaVida[playerid] = hp;
    HUD_UltimaFome[playerid] = Fome[playerid];
    HUD_UltimaArma[playerid] = arma;
    HUD_UltimaMunicao[playerid] = municao;
    HUD_UltimoColete[playerid] = ar;
    HUD_UltimoDinheiro[playerid] = dinheiro;
    HUD_UltimoNivel[playerid] = nivel;
    HUD_UltimoEnvio[playerid] = tick;
    new packet[260], vozextra[64];
    VozExtraHUD_IC(playerid, vozextra, sizeof(vozextra));
    format(packet, sizeof(packet), "%cHUD%c{\"hp\":%d,\"ar\":%d,\"d\":%d,\"nv\":%d,\"fo\":%d,\"nk\":\"%s\",\"wid\":%d,\"wam\":%d%s}", 167, 167, hp, ar, dinheiro, nivel, Fome[playerid], PlayerName(playerid), arma, municao, vozextra);
    SendClientMessage(playerid, -1, packet);
    // Pacote separado evita ultrapassar o limite de texto da mensagem SA-MP.
    format(packet, sizeof(packet), "%cHUD%c{\"xp\":%d,\"xm\":%d,\"id\":%d}", 167, 167, XPImperioIC[playerid], MetaXPImperioIC(playerid), playerid);
    SendClientMessage(playerid, -1, packet);
    return 1;
}

// Fome persistente: aplica 5 pontos de dano por minuto somente quando zerada.
forward AtualizarFome();
public AtualizarFome()
{
    for(new i = 0; i < MAX_PLAYERS; i++)
    {
        if(!IsPlayerConnected(i) || !VerificarLogin[i] || FeridoAtivoIC[i] || EstadoNascimentoIC[i]!=N_JOGANDO) continue;
        if(Fome[i] > 0) Fome[i]--;
        else
        {
            new Float:vida;
            GetPlayerHealth(i, vida);
            if(vida > 0.0) { if(vida <= 5.0) FeridoIniciarIC(i); else SetPlayerHealth(i,vida-5.0); }
            SCM(i, 0xFFAA00FF, "| FOME | Voce perdeu 5 de vida. Use /comer.");
        }
    }
    return 1;
}

CMD:comer(playerid, params[])
{
    #pragma unused params
    if(!VerificarLogin[playerid]) return 1;
    if(Fome[playerid] >= 100) return SCM(playerid, -1, "| FOME | Voce ja esta alimentado.");
    new agora = gettime();
    if(UltimaRefeicao[playerid] != 0 && agora - UltimaRefeicao[playerid] < 60)
        return SCM(playerid, -1, "| FOME | Aguarde 60 segundos para comer novamente.");
    UltimaRefeicao[playerid] = agora;
    Fome[playerid] += 25;
    if(Fome[playerid] > 100) Fome[playerid] = 100;
    SCM(playerid, 0x55FF55FF, "| FOME | Voce comeu e recuperou 25 de fome.");
    return 1;
}
CMD:fome(playerid, params[])
{
    #pragma unused params
    if(!VerificarLogin[playerid]) return 1;
    new msg[80]; format(msg, sizeof(msg), "| FOME | Saciedade: %d%%. Use /comer.", Fome[playerid]);
    return SCM(playerid, -1, msg);
}
// /dancar, /parardanca, /dancahud, /dancalista e /dancadiag ficam no bloco
// do catalogo de danca (fim do arquivo), integrados com o brl.ifp.
CMD:imenu(playerid, params[])
{
    #pragma unused params
    if(!VerificarLogin[playerid]) return 1;
    return ShowPlayerDialog(playerid, 9465, DIALOG_STYLE_LIST, "IMPERIO CITY", "Ver fome\nComer\nDancar\nParar danca\nComandos", "Escolher", "Fechar");
}

// Ponte para comandos dos botoes do cliente. Recursos ainda nao existentes nao sao simulados.
CMD:hud(playerid, params[])
{
    if(!VerificarLogin[playerid]) return 1;
    if(!strcmp(params, "menu", true)) return cmd_imenu(playerid, params);
    if(!strcmp(params, "animacoes", true)) return cmd_dancar(playerid, params);
    if(!strcmp(params, "mapa", true)) return AbrirMapaIC(playerid);
    if(!strcmp(params, "config", true)) return cmd_config(playerid);
    if(!strcmp(params, "pronto", true, 6) || !strcmp(params, "vz", true, 2) || !strcmp(params, "voz", true, 3)) return 1;
    return SCM(playerid, -1, "| HUD | Este recurso ainda nao esta configurado na gamemode.");
}
CMD:dig(playerid, params[])
{
    #pragma unused playerid, params
    return 1;
}

// Mapa usa a ponte de dialogos existente; marcador apenas informativo, nao teleporta.
stock AbrirMapaIC(playerid)
{
    if(!VerificarLogin[playerid]) return 1;
    new Float:x, Float:y, Float:z, Float:a, dados[190];
    GetPlayerPos(playerid, x, y, z); GetPlayerFacingAngle(playerid, a);
    format(dados, sizeof(dados), "mapa|{\"px\":%.2f,\"py\":%.2f,\"pa\":%.2f,\"pois\":[]}", x, y, a);
    return ShowPlayerDialog(playerid, D_MAPA_IC, DIALOG_STYLE_MSGBOX, "fechar", dados, "", "");
}

// Interiores de loja. Os IDs 0..14 sao indices deste catalogo, nao o ID nativo do GTA.
#define MAX_PORTAS_IC (50)
#define MUNDO_PORTAS_IC (20000)
enum ModeloLojaIC { NomeModelo[32], InteriorModelo, Float:ModeloX, Float:ModeloY, Float:ModeloZ }
// Interiores REAIS do mapa cl1. Total: 75.
// Fonte: varredura de TODOS os IPL carregados pelo mapa (interiors.IPL + casas/garagens).
// XYZ = ponto de ancoragem de cada interior no IPL.
// Os interiores padrao do GTA (-25.7/-187.8/1003.5 etc) NAO existem neste mapa.
new const ModeloIC[][ModeloLojaIC] = {
    {"Hospital", 1, 23.0000, 892.0000, 1011.0000}, // rio_int_hosp
    {"Mercado 24/7", 1, 892.0000, 23.0000, 1011.0000}, // rio_int_247
    {"Quartel", 3, 93.0000, 1028.0000, 1011.0000}, // rio_int_kazarma
    {"Salao de beleza", 3, 1028.0000, 93.0000, 1011.0000}, // rio_int_msalon
    {"Palacio", 5, 829.0000, 469.0000, 1011.0000}, // rio_int_palat
    {"Prefeitura / Tribunal", 5, 469.0000, 829.0000, 1011.0000}, // bci_bandeira
    {"Delegacia", 6, 266.2770, 82.0800, 1001.2790}, // door_police
    {"Banco", 7, 12.0000, 2001.0000, 1011.0000}, // rio_int_bank
    {"Banco 2", 7, 2001.0000, 12.0000, 1011.0000}, // rio_int_ank
    {"Caverna / Mina", 9, 832.0000, 13.0000, 1011.0000}, // r_int_cave
    {"Dormitorio", 9, 1731.9650, 1142.2950, 2160.8730}, // int_turma
    {"Mafia 1", 10, -1277.0000, -165.0000, 1006.0000}, // int_maf1
    {"Casa Dom Rio", 11, -689.6270, 75.2190, 1001.3770}, // int_domrio01
    {"Casa Eldom", 11, 90.0000, 1068.0000, 1011.0000}, // int_eldom1
    {"Concessionaria", 11, 1230.1910, 158.5310, 1000.7570}, // avtosalon
    {"Garagem Elite", 11, 1068.0000, 90.0000, 1011.0000}, // garage_elit
    {"Igreja", 11, 1061.7720, 159.7000, 999.3830}, // int_cerkov
    {"Loja (portas)", 11, 892.9620, 159.2900, 1001.3300}, // Gen_doorINT01
    {"Mercado 24/7 (Rio)", 11, 675.9840, 122.3380, 1002.9040}, // int_247_rio100
    {"Mafia 2", 12, -1167.0000, 883.0000, 1006.0000}, // int_maf2
    {"Garagem Elh", 13, 970.0000, -1020.0000, 1006.0000}, // int_elhgrg
    {"Loja de roupas", 13, 285.0000, 745.0000, 1011.0000}, // clothshp
    {"Mercado de carros", 13, 745.0000, 285.0000, 1011.0000}, // int_carmrkt
    {"Leilao", 14, -1169.0000, -1097.0000, 1006.0000}, // int_auk
    {"Policia", 16, 1368.0570, -1120.3020, 1394.0390}, // rio_police
    {"Loja de armas", 17, -1543.7620, -362.6340, 1834.8960}, // int_gunmar
    {"Casa NK1", 18, 1395.6480, -1340.8780, 1487.0940}, // int_nk1
    {"Autoescola", 19, -1106.7050, 740.4280, 1925.7510}, // int_autosch
    {"Lanchonete", 20, 1593.6430, -897.7100, 2066.1370}, // snackbar
    {"Fonte Auto", 21, 1284.7710, 900.2030, 1054.0860}, // fon_auto
    {"Concessionaria 2", 22, 235.4520, -1821.3160, 2004.6220}, // autosal
    {"Arena Hex", 23, 1610.0000, 1084.0000, 1726.0000}, // hex_alp
    {"Loja SMI", 24, 1011.0370, -1598.6780, 1929.8670}, // int_smi
    {"Porao simples", 25, -303.4120, 1297.3120, 1866.9640}, // podval_low
    {"Porao medio", 26, -225.5060, 663.6420, 2025.2110}, // pdvl_medium
    {"Porao grande", 27, -820.7910, -884.5610, 1967.4290}, // pdvl_high
    {"Sala de espera", 28, 71.3200, -1971.4970, 1975.4230}, // int_wait
    {"Favela", 29, -1505.0070, -26.8690, 1646.6430}, // int_favela
    {"Casa SRLK", 30, -1114.7130, 872.9570, 2007.9900}, // srkl_dom
    {"Casa NizKV", 31, 1198.4900, 1974.5520, 2048.1860}, // rio_nizkv
    {"Comercio de carros", 32, -647.6230, -2129.1640, 1958.1140}, // autocom
    {"Zona comercial", 33, 1628.7780, -1138.9380, 1955.4810}, // comrzone
    {"Niz Auto", 34, -1072.9990, -1601.4850, 2011.5440}, // nizauto
    {"Auto Zona Baixa", 35, 1516.9400, 164.5310, 2147.6000}, // zonlowaut
    {"Duelo", 36, 894.6610, -2390.4640, 2070.8940}, // int_duel
    {"Arena PVP", 37, 2068.5780, -1067.0610, 2034.3110}, // pvp_zone
    {"Bar", 38, 257.2260, -1155.2060, 2000.9710}, // bar_new
    {"Estetica", 39, -1946.4630, -1841.3620, 2072.8850}, // int_styling
    {"Garagem Estetica", 40, -2087.4940, -264.7630, 2008.0790}, // gar_styling
    {"Cassino", 41, 2054.8370, -1082.5930, 1993.1950}, // Casino_int
    {"Posto", 42, 1490.9660, 987.1250, 1861.0010}, // rio_zaprav
    {"Fazenda Kol", 43, 292.2860, -2499.7110, 2102.2370}, // Kr_kol
    {"Casa Prok", 44, -1949.3940, -1528.3080, 1795.0380}, // prok_dom
    {"Casa simples", 45, 1069.7440, -348.7160, 1854.5800}, // poor_hs
    {"Loja de armas 2", 46, -287.1460, -1146.4340, 1864.8930}, // shotroom
    {"Doceria", 47, 800.1460, -1646.4340, 1898.8930}, // int_pryan
    {"Favela 2", 48, -465.9570, -1522.5800, 2019.1950}, // favella_new
    {"Loja New Style", 49, -1751.9540, 322.3630, 1937.6080}, // New_Style
    {"Garagem Shinka", 50, -1016.3660, -1595.4700, 1725.5630}, // gar_shinka
    {"Concessionaria 3", 51, 1710.8190, -307.8480, 1884.0720}, // avsalon_scena
    {"Loja de motos", 52, 1694.8940, -363.2330, 1622.8450}, // new_moto
    {"Cassino 2", 53, -154.4300, 1827.5690, 2014.1640}, // New_casino
    {"Comercial Auto", 54, 1130.7960, 847.8820, 1795.5930}, // komerc_auto
    {"Estacionamento Hospital", 55, -1593.6280, 784.1460, 1788.9390}, // parking_hosp
    {"Estacionamento Policia", 56, -1000.7620, -1959.8600, 2005.8910}, // parking_pol
    {"Estacionamento Exercito", 57, 2104.9930, 123.5710, 1958.8600}, // parking_army
    {"Mercado RPG", 61, -1800.0000, 1800.0000, 1800.0000}, // rpgm
    {"Casa RGS", 62, -1700.0000, 2000.0000, 1800.0000}, // rgcs
    {"Casa RGM", 63, -1550.0000, 2000.0000, 1800.0000}, // rgcm
    {"Casa RGL", 64, -1400.0000, 2000.0000, 1800.0000}, // rgcl
    {"Casa RGP", 65, -1250.0000, 2000.0000, 1800.0000}, // rgmp
    {"Garagem 1", 66, -1700.0000, 2150.0000, 1800.0000}, // rgg1
    {"Garagem 2", 67, -1550.0000, 2150.0000, 1800.0000}, // rgg2
    {"Garagem 3", 68, -1400.0000, 2150.0000, 1800.0000}, // rgg3
    {"Garagem 5", 69, -1250.0000, 2150.0000, 1800.0000} // rgg5
};
new bool:PortaExiste[MAX_PORTAS_IC], PortaModelo[MAX_PORTAS_IC];
new Float:PortaX[MAX_PORTAS_IC], Float:PortaY[MAX_PORTAS_IC], Float:PortaZ[MAX_PORTAS_IC], Float:PortaR[MAX_PORTAS_IC];
new PortaPickupEntrada[MAX_PORTAS_IC], PortaPickupSaida[MAX_PORTAS_IC];
new PortaNomeIC[MAX_PORTAS_IC][33], PortaPrecoIC[MAX_PORTAS_IC], PortaDonoIC[MAX_PORTAS_IC][25];
new Text3D:PortaTextoEntrada[MAX_PORTAS_IC], Text3D:PortaTextoSaida[MAX_PORTAS_IC];



// Formato compartilhado pelas entradas comerciais fixas e pelas portas salvas.
// Esta rotina nao cria sistema de compra nem altera arquivos de propriedade.
stock bool:EhNomeNegocioIC(const nome[])
{
    if(strfind(nome,"loja",true)!=-1 || strfind(nome,"24/7",true)!=-1 || strfind(nome,"lanchonete",true)!=-1 || strfind(nome,"comida",true)!=-1 || strfind(nome,"mercado",true)!=-1 || strfind(nome,"doceria",true)!=-1 || strfind(nome,"posto",true)!=-1 || strfind(nome,"concessionaria",true)!=-1 || strfind(nome,"concessionária",true)!=-1 || strfind(nome,"cassino",true)!=-1 || strfind(nome,"leilao",true)!=-1 || strfind(nome,"leilão",true)!=-1 || strfind(nome,"comercio de carros",true)!=-1 || !strcmp(nome,"Comercial Auto",true) || !strcmp(nome,"Niz Auto",true) || !strcmp(nome,"Auto Zona Baixa",true) || !strcmp(nome,"Estetica",true) || !strcmp(nome,"Estética",true) || !strcmp(nome,"Bar",true)) return true;
    return false;
}
stock bool:TemProprietarioNegocioIC(const dono[])
{
    if(!dono[0] || !strcmp(dono,"Ninguem",true)) return false;
    return true;
}
stock FormatarPrecoNegocioIC(valor, destino[], tamanho)
{
    if(valor<=0) return format(destino,tamanho,"Nao definido");
    if(valor>=1000000000) return format(destino,tamanho,"R$ %d %03d %03d %03d",valor/1000000000,(valor/1000000)%1000,(valor/1000)%1000,valor%1000);
    if(valor>=1000000) return format(destino,tamanho,"R$ %d %03d %03d",valor/1000000,(valor/1000)%1000,valor%1000);
    if(valor>=1000) return format(destino,tamanho,"R$ %d %03d",valor/1000,valor%1000);
    return format(destino,tamanho,"R$ %d",valor);
}
stock FormatarLegendaNegocioIC(destino[], tamanho, const nome[], preco, const dono[])
{
    if(TemProprietarioNegocioIC(dono))
        return format(destino,tamanho,"{FFFFFF}%s\n{FFFFFF}Proprietário: {E34242}%s\n{FFFFFF}Sob influência:",nome,dono);
    new valor[36]; FormatarPrecoNegocioIC(preco,valor,sizeof valor);
    return format(destino,tamanho,"{FFFFFF}%s\n{FFFFFF}Preço: {50D84B}%s\n{FFFFFF}Sob influência:",nome,valor);
}
stock CarregarDadosNegocioFixoIC(indice)
{
    new arquivoFixo[48];
    FixaDonoNegocioIC[indice][0]=EOS;
    format(arquivoFixo,sizeof arquivoFixo,"ic_negocio_fixo_%d.ini",indice);
    if(!DOF2_FileExists(arquivoFixo)) return 1;
    if(DOF2_IsSet(arquivoFixo,"Dono")) format(FixaDonoNegocioIC[indice],sizeof(FixaDonoNegocioIC[]),"%s",DOF2_GetString(arquivoFixo,"Dono"));
    return 1;
}

#include "compra_negocios.inc"

stock IniciarPontosFixosIC()
{
    for(new i=0; i<sizeof IconesFixosIC; i++)
        CreateDynamicMapIcon(IconesFixosIC[i][IX],IconesFixosIC[i][IY],IconesFixosIC[i][IZ],IconesFixosIC[i][ITipo],0,0,0,-1,350.0,MAPICON_LOCAL);
    new bool:saida[sizeof TipoFixoIC];
    for(new i=0; i<sizeof FixaIC; i++)
    {
        FixaAtivaIC[i]=true;
        for(new j=0; j<MAX_PORTAS_IC; j++) if(PortaExiste[j])
        {
            new Float:dx=PortaX[j]-FixaIC[i][FX],Float:dy=PortaY[j]-FixaIC[i][FY],Float:dz=PortaZ[j]-FixaIC[i][FZ];
            if(dx*dx+dy*dy+dz*dz < 16.0) { FixaAtivaIC[i]=false; printf("[LOJAS] Entrada fixa %d ignorada: porta %d existente a menos de 4m.",i,j); break; }
        }
        if(!FixaAtivaIC[i]) continue;
        CreatePickup(1318,1,FixaIC[i][FX],FixaIC[i][FY],FixaIC[i][FZ],0);
        new tipo=FixaIC[i][FTipo], msg[180];
        if(EhNomeNegocioIC(TipoFixoIC[tipo][FixNome]))
        {
            CarregarDadosNegocioFixoIC(i);
            if(NegocioLerDonoDBIC(0,i,FixaDonoNegocioIC[i],sizeof(FixaDonoNegocioIC[]))<0) return 0;
            FormatarLegendaNegocioIC(msg,sizeof msg,TipoFixoIC[tipo][FixNome],PRECO_NEGOCIO_IC,FixaDonoNegocioIC[i]);
        }
        else format(msg,sizeof msg,"%s",TipoFixoIC[tipo][FixNome]);
        FixaTextoNegocioIC[i]=Create3DTextLabel(msg,0xFFFFFFFF,FixaIC[i][FX],FixaIC[i][FY],FixaIC[i][FZ]+0.45,15.0,0,0);
        if(!saida[tipo])
        {
            CreatePickup(1318,1,TipoFixoIC[tipo][FixX],TipoFixoIC[tipo][FixY],TipoFixoIC[tipo][FixZ],MUNDO_LOJAS_FIXAS_IC);
            Create3DTextLabel("SAIDA",0xFFFFFFFF,TipoFixoIC[tipo][FixX],TipoFixoIC[tipo][FixY],TipoFixoIC[tipo][FixZ]+0.45,15.0,MUNDO_LOJAS_FIXAS_IC,0);
            saida[tipo]=true;
        }
    }
    printf("[LOJAS] %d pontos, %d icones; portas existentes tem prioridade.",sizeof FixaIC,sizeof IconesFixosIC);
    return 1;
}
stock PontoFixoProximoIC(playerid)
{
    if(GetPlayerVirtualWorld(playerid)!=0 || GetPlayerInterior(playerid)!=0) return -1;
    for(new i=0; i<sizeof FixaIC; i++) if(FixaAtivaIC[i] && IsPlayerInRangeOfPoint(playerid,4.0,FixaIC[i][FX],FixaIC[i][FY],FixaIC[i][FZ])) return i;
    return -1;
}
stock FixaNoInteriorIC(playerid)
{
    new i=FixaJogadorIC[playerid];
    if(i<0 || i>=sizeof FixaIC) return 0;
    return GetPlayerVirtualWorld(playerid)==MUNDO_LOJAS_FIXAS_IC && GetPlayerInterior(playerid)==TipoFixoIC[FixaIC[i][FTipo]][FixInterior];
}
stock FixaPertoSaidaIC(playerid)
{
    if(!FixaNoInteriorIC(playerid)) return 0;
    new t=FixaIC[FixaJogadorIC[playerid]][FTipo];
    return IsPlayerInRangeOfPoint(playerid,5.0,TipoFixoIC[t][FixX],TipoFixoIC[t][FixY],TipoFixoIC[t][FixZ]);
}
stock MostrarBotaoFixoIC(playerid, indice, tipo)
{
    new texto[180],t=FixaIC[indice][FTipo];
    format(texto,sizeof texto,"%cACAO%c1|%s|%s",167,167,tipo ? ("sair") : ("entrar"),TipoFixoIC[t][FixNome]);
    SendClientMessage(playerid,-1,texto);
    AcaoVisivel[playerid]=true; AcaoSlot[playerid]=MAX_PORTAS_IC+indice; AcaoTipo[playerid]=tipo;
    return 1;
}
stock EntrarPontoFixoIC(playerid, indice)
{
    new t=FixaIC[indice][FTipo]; FixaJogadorIC[playerid]=indice;
    EsconderBotaoAcaoIC(playerid);
    SetPlayerVirtualWorld(playerid,MUNDO_LOJAS_FIXAS_IC);
    SetPlayerInterior(playerid,TipoFixoIC[t][FixInterior]);
    SetPlayerPos(playerid,TipoFixoIC[t][FixX],TipoFixoIC[t][FixY],TipoFixoIC[t][FixZ]);
    SetPlayerFacingAngle(playerid,TipoFixoIC[t][FixR]); SetPlayerVelocity(playerid,0.0,0.0,0.0); SetCameraBehindPlayer(playerid);
    if(!strcmp(TipoFixoIC[t][FixNome],"Loja de roupas",true)) SetTimerEx("AbrirLojaRoupasIC",350,false,"i",playerid);
    return 1;
}
stock SairPontoFixoIC(playerid)
{
    new i=FixaJogadorIC[playerid];
    if(!FixaPertoSaidaIC(playerid)) return SCM(playerid,-1,"| INTERIOR | Va ate a saida.");
    EsconderBotaoAcaoIC(playerid);
    SetPlayerInterior(playerid,0); SetPlayerVirtualWorld(playerid,0);
    SetPlayerPos(playerid,FixaIC[i][FX],FixaIC[i][FY],FixaIC[i][FZ]);
    // O angulo do arquivo foi salvo olhando para a porta; na saida vira 180 graus.
    new Float:anguloSaida=FixaIC[i][FR]+180.0;
    if(anguloSaida>=360.0) anguloSaida-=360.0;
    SetPlayerFacingAngle(playerid,anguloSaida); SetPlayerVelocity(playerid,0.0,0.0,0.0); SetCameraBehindPlayer(playerid);
    FixaJogadorIC[playerid]=-1;
    return 1;
}
stock RestaurarSaidaFixaIC(playerid)
{
    new conta[80]; format(conta,sizeof conta,PASTA_CONTAS,PlayerName(playerid));
    FixaJogadorIC[playerid]=-1;
    if(!DOF2_FileExists(conta) || !DOF2_IsSet(conta,"ICSaidaFixa")) return 1;
    new indice=DOF2_GetInt(conta,"ICSaidaFixa");
    if(indice<0 || indice>=sizeof FixaIC) return 1;
    FixaJogadorIC[playerid]=indice;
    if(!FixaNoInteriorIC(playerid)) FixaJogadorIC[playerid]=-1;
    return 1;
}

stock LogInterioresIC()
{
    new pag = (sizeof(ModeloIC) + ITENS_PAGINA_IC - 1) / ITENS_PAGINA_IC;
    printf("[IMPERIO] Interiores carregados: %d modelos em %d paginas de %d.", sizeof(ModeloIC), pag, ITENS_PAGINA_IC);
    return 1;
}

// Ajuste fino do ponto de chegada de cada modelo (salvo por /setint em scriptfiles/ic_modelo_X.ini).
#define MUNDO_TESTE_IC (MUNDO_PORTAS_IC+MAX_PORTAS_IC)
new bool:ModeloAjustado[sizeof ModeloIC];
new Float:ModeloAX[sizeof ModeloIC], Float:ModeloAY[sizeof ModeloIC], Float:ModeloAZ[sizeof ModeloIC];
new Float:AlvoZ[MAX_PLAYERS];
new AlvoSlot[MAX_PLAYERS];
new Float:VoltarX[MAX_PLAYERS], Float:VoltarY[MAX_PLAYERS], Float:VoltarZ[MAX_PLAYERS];
new VoltarInt[MAX_PLAYERS], VoltarVW[MAX_PLAYERS], bool:TemVoltar[MAX_PLAYERS];
forward AjusteZIC(playerid);

stock MostrarBotaoAcaoIC(playerid, slot, tipo = 0)
{
    new msg[180];
    new m = PortaModelo[slot];
    format(msg, sizeof(msg), "%cACAO%c1|%s|%s", 167, 167, tipo == 1 ? ("sair") : ("entrar"), ModeloIC[m][NomeModelo]);
    SendClientMessage(playerid, -1, msg);
    AcaoVisivel[playerid] = true;
    AcaoSlot[playerid] = slot;
    AcaoTipo[playerid] = tipo;
    return 1;
}

stock EsconderBotaoAcaoIC(playerid)
{
    if(!AcaoVisivel[playerid]) return 1;
    new msg[40];
    if(AcaoSlot[playerid]==-2) format(msg, sizeof(msg), "%cHUD%c{\"it\":\"\"}", 167, 167);
    else format(msg, sizeof(msg), "%cACAO%c0", 167, 167);
    SendClientMessage(playerid, -1, msg);
    AcaoVisivel[playerid] = false;
    AcaoSlot[playerid] = -1;
    return 1;
}

// Varre as portas e liga/desliga o botao quando o jogador entra ou sai do raio.
public ChecarBotaoAcaoIC()
{
    for(new i = 0; i < MAX_PLAYERS; i++)
    {
        if(!IsPlayerConnected(i)) continue;
        if(!VerificarLogin[i] || IsPlayerInAnyVehicle(i))
        {
            if(AcaoVisivel[i]) EsconderBotaoAcaoIC(i);
            continue;
        }
        new achou = -1, tipo = 0;
        new mundo = GetPlayerVirtualWorld(i), interior = GetPlayerInterior(i);
        if(interior == 0 && mundo == 0)
        {
            for(new d = 0; d < MAX_PORTAS_IC; d++)
            {
                if(!PortaExiste[d]) continue;
                if(IsPlayerInRangeOfPoint(i, RAIO_ACAO_IC, PortaX[d], PortaY[d], PortaZ[d])) { achou = d; break; }
            }
        }
        else
        {
            new d = mundo - MUNDO_PORTAS_IC;
            if(d >= 0 && d < MAX_PORTAS_IC && PortaExiste[d])
            {
                new m = PortaModelo[d], Float:ix, Float:iy, Float:iz;
                PosInteriorIC(m, ix, iy, iz);
                if(interior == ModeloIC[m][InteriorModelo] && IsPlayerInRangeOfPoint(i, 5.0, ix, iy, iz))
                {
                    achou = d;
                    tipo = 1;
                }
            }
        }
        if(achou < 0)
        {
            new fixo=PontoFixoProximoIC(i);
            if(fixo>=0) { achou=MAX_PORTAS_IC+fixo; tipo=0; }
            else if(FixaPertoSaidaIC(i)) { achou=MAX_PORTAS_IC+FixaJogadorIC[i]; tipo=1; }
        }
        if(achou >= 0)
        {
            if(!AcaoVisivel[i] || AcaoSlot[i] != achou || AcaoTipo[i] != tipo)
            {
                if(achou>=MAX_PORTAS_IC) MostrarBotaoFixoIC(i,achou-MAX_PORTAS_IC,tipo);
                else MostrarBotaoAcaoIC(i, achou, tipo);
            }
        }
        else
        {
            new alvoObra=ObraAlvoProximoIC(i);
            if(alvoObra>0)
            {
                if(!AcaoVisivel[i] || AcaoSlot[i]!=-2 || AcaoTipo[i]!=alvoObra+1)
                {
                    new msg[96]; format(msg,sizeof(msg),"%cHUD%c{\"it\":\"INTERAGIR\",\"ii\":\"porta\",\"ia\":\"/obraacao\"}",167,167);
                    SendClientMessage(i,-1,msg); AcaoVisivel[i]=true; AcaoSlot[i]=-2; AcaoTipo[i]=alvoObra+1;
                }
            }
            else if(AcaoVisivel[i]) EsconderBotaoAcaoIC(i);
        }
    }
    return 1;
}

stock PosInteriorIC(modelo, &Float:x, &Float:y, &Float:z)
{
    x = 0.0; y = 0.0; z = 0.0;
    if(modelo < 0 || modelo >= sizeof(ModeloIC)) return 0;
    if(ModeloAjustado[modelo]) { x = ModeloAX[modelo]; y = ModeloAY[modelo]; z = ModeloAZ[modelo]; }
    else { x = ModeloIC[modelo][ModeloX]; y = ModeloIC[modelo][ModeloY]; z = ModeloIC[modelo][ModeloZ]; }
    return 1;
}

stock CarregarAjustesIC()
{
    new file[40];
    for(new i = 0; i < sizeof(ModeloIC); i++)
    {
        ModeloAjustado[i] = false;
        format(file, sizeof(file), "ic_modelo_%d.ini", i);
        if(!DOF2_FileExists(file)) continue;
        ModeloAX[i] = DOF2_GetFloat(file, "X");
        ModeloAY[i] = DOF2_GetFloat(file, "Y");
        ModeloAZ[i] = DOF2_GetFloat(file, "Z");
        ModeloAjustado[i] = true;
    }
    return 1;
}

stock PosicionarNoInterior(playerid, modelo, slot)
{
    new Float:x, Float:y, Float:z;
    if(!PosInteriorIC(modelo, x, y, z)) return 0;
    AlvoZ[playerid] = z;
    AlvoSlot[playerid] = slot;
    SetPlayerInterior(playerid, ModeloIC[modelo][InteriorModelo]);
    SetPlayerPos(playerid, x, y, z + 0.2);
    SetPlayerVelocity(playerid, 0.0, 0.0, 0.0);
    SetCameraBehindPlayer(playerid);
    SetTimerEx("AjusteZIC", 1200, false, "i", playerid);
    return 1;
}

// Anti-void: se o player cair abaixo do ponto configurado, devolve para a porta.
public AjusteZIC(playerid)
{
    if(!IsPlayerConnected(playerid)) return 1;
    new Float:px, Float:py, Float:pz;
    GetPlayerPos(playerid, px, py, pz);
    if(pz < AlvoZ[playerid] - 2.5 || pz < 5.0)
    {
        if(AlvoSlot[playerid] >= 0 && AlvoSlot[playerid] < MAX_PORTAS_IC && PortaExiste[AlvoSlot[playerid]])
        {
            SetPlayerInterior(playerid, 0);
            SetPlayerVirtualWorld(playerid, 0);
            SetPlayerPos(playerid, PortaX[AlvoSlot[playerid]], PortaY[AlvoSlot[playerid]], PortaZ[AlvoSlot[playerid]] + 0.5);
            SetCameraBehindPlayer(playerid);
        }
        SCM(playerid, -1, "| INTERIOR | Ponto de chegada errado. Admin: use /irint [modelo] e depois /setint [modelo] no lugar certo.");
    }
    return 1;
}

stock MostrarPortaIC(slot)
{
    new m = PortaModelo[slot];
    PortaPickupEntrada[slot] = CreatePickup(1318, 1, PortaX[slot], PortaY[slot], PortaZ[slot], 0);
    new legenda[180], preco[30];
    if(PortaPrecoIC[slot] > 0) format(preco,sizeof(preco),"%d",PortaPrecoIC[slot]);
    else format(preco,sizeof(preco),"Nao definido");
    new nomeExibido[33];
    if(!strcmp(PortaNomeIC[slot],"Loja de comida",true) || !strcmp(PortaNomeIC[slot],"Loja de comidas",true)) format(nomeExibido,sizeof nomeExibido,"Lanchonete");
    else format(nomeExibido,sizeof nomeExibido,"%s",PortaNomeIC[slot]);
    if(EhNomeNegocioIC(nomeExibido) || EhNomeNegocioIC(ModeloIC[m][NomeModelo]))
        FormatarLegendaNegocioIC(legenda,sizeof legenda,nomeExibido,PRECO_NEGOCIO_IC,PortaDonoIC[slot]);
    else format(legenda,sizeof(legenda),"%s\nPreco: %s\nProprietario: %s",nomeExibido,preco,PortaDonoIC[slot]);
    PortaTextoEntrada[slot] = Create3DTextLabel(legenda, 0xFFFFFFFF, PortaX[slot], PortaY[slot], PortaZ[slot]+0.45, 15.0, 0, 0);
    new Float:ix, Float:iy, Float:iz;
    PosInteriorIC(m, ix, iy, iz);
    PortaPickupSaida[slot] = CreatePickup(1318, 1, ix, iy, iz, MUNDO_PORTAS_IC+slot);
    PortaTextoSaida[slot] = Create3DTextLabel("SAIDA", 0xFFFFFFFF, ix, iy, iz+0.45, 15.0, MUNDO_PORTAS_IC+slot, 0);
    return 1;
}
stock CarregarPortasIC()
{
    new file[40], modelo;
    for(new i = 0; i < MAX_PORTAS_IC; i++) {
        PortaExiste[i] = false; format(file,sizeof(file),"ic_interior_%d.ini",i);
        if(!DOF2_FileExists(file)) continue;
        modelo = DOF2_GetInt(file,"Modelo");
        if(modelo < 0 || modelo >= sizeof(ModeloIC)) { printf("[INTERIOR] Arquivo invalido: %s", file); continue; }
        PortaModelo[i] = modelo;
        PortaX[i] = DOF2_GetFloat(file,"X"); PortaY[i] = DOF2_GetFloat(file,"Y"); PortaZ[i] = DOF2_GetFloat(file,"Z"); PortaR[i] = DOF2_GetFloat(file,"R");
        if(DOF2_IsSet(file,"Nome")) format(PortaNomeIC[i],sizeof(PortaNomeIC[]),"%s",DOF2_GetString(file,"Nome"));
        else format(PortaNomeIC[i],sizeof(PortaNomeIC[]),"%s",ModeloIC[modelo][NomeModelo]);
        PortaPrecoIC[i] = DOF2_IsSet(file,"Preco") ? DOF2_GetInt(file,"Preco") : 0;
        if(DOF2_IsSet(file,"Dono")) format(PortaDonoIC[i],sizeof(PortaDonoIC[]),"%s",DOF2_GetString(file,"Dono"));
        else format(PortaDonoIC[i],sizeof(PortaDonoIC[]),"Ninguem");
        if(!PortaNomeIC[i][0]) format(PortaNomeIC[i],sizeof(PortaNomeIC[]),"Interior");
        if(!PortaDonoIC[i][0]) format(PortaDonoIC[i],sizeof(PortaDonoIC[]),"Ninguem");
        PortaExiste[i] = true;
        if(NegocioLerDonoDBIC(1,i,PortaDonoIC[i],sizeof(PortaDonoIC[]))<0) return 0;
        MostrarPortaIC(i);
    }
    return 1;
}
CMD:criarint(playerid, params[])
{
    if(!VerificarLogin[playerid] || info[playerid][Admin] < 5) return SCM(playerid,-1,"{FF3333}[ERRO]{FFFFFF} Precisa ser admin nivel 5 ou superior.");
    new modelo;
    if(sscanf(params,"d",modelo)) return AbrirListaInterior(playerid, 0, true);
    return CriarPortaInteriorIC(playerid, modelo);
}
CMD:entrar(playerid, params[])
{
    #pragma unused params
    if(!VerificarLogin[playerid]) return 1;
    if(IsPlayerInAnyVehicle(playerid)) return SCM(playerid,-1,"| INTERIOR | Saia do veiculo para entrar.");
    if(GetPlayerInterior(playerid)!=0 || GetPlayerVirtualWorld(playerid)!=0) return SCM(playerid,-1,"| INTERIOR | Nao ha entrada aqui.");
    for(new i=0;i<MAX_PORTAS_IC;i++) if(PortaExiste[i] && IsPlayerInRangeOfPoint(playerid,4.0,PortaX[i],PortaY[i],PortaZ[i])) {
        new m=PortaModelo[i];
        SetPlayerVirtualWorld(playerid,MUNDO_PORTAS_IC+i);
        EsconderBotaoAcaoIC(playerid);
        PosicionarNoInterior(playerid, m, i);
        if(strfind(PortaNomeIC[i],"roup",true)!=-1) SetTimerEx("AbrirLojaRoupasIC",350,false,"i",playerid);
        return 1;
    }
    new fixo=PontoFixoProximoIC(playerid);
    if(fixo>=0) return EntrarPontoFixoIC(playerid,fixo);
    return SCM(playerid,-1,"| INTERIOR | Nao ha entrada proxima.");
}
CMD:sair(playerid, params[])
{
    #pragma unused params
    if(!VerificarLogin[playerid]) return 1;
    if(IsPlayerInAnyVehicle(playerid)) return SCM(playerid,-1,"| INTERIOR | Saia do veiculo primeiro.");
    if(FixaNoInteriorIC(playerid)) return SairPontoFixoIC(playerid);
    new slot=GetPlayerVirtualWorld(playerid)-MUNDO_PORTAS_IC;
    if(slot<0 || slot>=MAX_PORTAS_IC || !PortaExiste[slot]) return SCM(playerid,-1,"| INTERIOR | Voce nao esta neste tipo de interior.");
    new m=PortaModelo[slot], Float:ix, Float:iy, Float:iz;
    PosInteriorIC(m, ix, iy, iz);
    if(GetPlayerInterior(playerid)!=ModeloIC[m][InteriorModelo] || !IsPlayerInRangeOfPoint(playerid,5.0,ix,iy,iz)) return SCM(playerid,-1,"| INTERIOR | Va ate o marcador de saida.");
    EsconderBotaoAcaoIC(playerid);
    SetPlayerInterior(playerid,0); SetPlayerVirtualWorld(playerid,0); SetPlayerPos(playerid,PortaX[slot],PortaY[slot],PortaZ[slot]); SetPlayerFacingAngle(playerid,PortaR[slot]); SetCameraBehindPlayer(playerid);
    return 1;
}
// ---------------------------------------------------------------- lista paginada
stock MontarListaIC(dest[], size, pagina)
{
    new total = sizeof(ModeloIC);
    new ini = pagina * ITENS_PAGINA_IC, fim = ini + ITENS_PAGINA_IC, linha[80];
    if(fim > total) fim = total;
    dest[0] = 0;
    // navegacao no TOPO: aparece sempre, mesmo que o cliente corta a lista
    if(pagina > 0)      strcat(dest, "{FFD700}<< PAGINA ANTERIOR\n", size);
    if(fim < total)     strcat(dest, "{FFD700}>> PROXIMA PAGINA\n", size);
    for(new i = ini; i < fim; i++)
    {
        format(linha, sizeof(linha), "{2E8B57}%d{FFFFFF} - %s {808080}(int %d)\n",
               i, ModeloIC[i][NomeModelo], ModeloIC[i][InteriorModelo]);
        strcat(dest, linha, size);
    }
    return 1;
}

stock AbrirListaInterior(playerid, pagina, bool:criar)
{
    if(!VerificarLogin[playerid]) return 1;
    new total = sizeof(ModeloIC);
    new maxpag = (total + ITENS_PAGINA_IC - 1) / ITENS_PAGINA_IC;
    if(pagina < 0) pagina = 0;
    if(pagina >= maxpag) pagina = maxpag - 1;
    new corpo[1600], titulo[96];
    MontarListaIC(corpo, sizeof(corpo), pagina);
    if(criar) { PaginaCriarInt[playerid] = pagina; format(titulo, sizeof(titulo), "CRIAR ENTRADA (%d) pag %d/%d", total, pagina+1, maxpag); }
    else      { PaginaIr[playerid] = pagina;       format(titulo, sizeof(titulo), "IR P/ INTERIOR (%d) pag %d/%d", total, pagina+1, maxpag); }
    if(criar) ShowPlayerDialog(playerid, D_CRIARINT_IC, DIALOG_STYLE_LIST, titulo, corpo, "Escolher", "Fechar");
    else      ShowPlayerDialog(playerid, D_IRINT_IC, DIALOG_STYLE_LIST, titulo, corpo, "Ir", "Fechar");
    return 1;
}

stock ProcessarListaInteriorIC(playerid, dialogid, response, listitem)
{
    if(!response || !VerificarLogin[playerid]) return 1;
    new total = sizeof(ModeloIC);
    new pagina = (dialogid == D_IRINT_IC) ? PaginaIr[playerid] : PaginaCriarInt[playerid];
    new bool:criar = (dialogid == D_CRIARINT_IC);
    new ini = pagina * ITENS_PAGINA_IC, fim = ini + ITENS_PAGINA_IC;
    if(fim > total) fim = total;
    new linha = 0;
    if(pagina > 0) { if(listitem == linha) return AbrirListaInterior(playerid, pagina - 1, criar); linha++; }
    if(fim < total) { if(listitem == linha) return AbrirListaInterior(playerid, pagina + 1, criar); linha++; }
    new idx = ini + (listitem - linha);
    if(idx < ini || idx >= fim) return 1;
    if(criar) return CriarPortaInteriorIC(playerid, idx);
    return IrParaInteriorIC(playerid, idx);
}

stock IrParaInteriorIC(playerid, modelo)
{
    new msg[150];
    if(modelo < 0 || modelo >= sizeof(ModeloIC)) return SCM(playerid,-1,"| INTERIOR | Modelo invalido.");
    GetPlayerPos(playerid, VoltarX[playerid], VoltarY[playerid], VoltarZ[playerid]);
    VoltarInt[playerid] = GetPlayerInterior(playerid);
    VoltarVW[playerid] = GetPlayerVirtualWorld(playerid);
    TemVoltar[playerid] = true;
    SetPlayerVirtualWorld(playerid, MUNDO_TESTE_IC);
    PosicionarNoInterior(playerid, modelo, -1);
    format(msg,sizeof(msg),"| INTERIOR | %d - %s (int %d). /setint %d salva o ponto. /voltarint volta.",modelo,ModeloIC[modelo][NomeModelo],ModeloIC[modelo][InteriorModelo],modelo);
    return SCM(playerid,-1,msg);
}

stock CriarPortaInteriorIC(playerid, modelo)
{
    if(!VerificarLogin[playerid] || info[playerid][Admin] < 5) return 1;
    if(modelo < 0 || modelo >= sizeof(ModeloIC)) return SCM(playerid,-1,"| INTERIOR | Modelo invalido.");
    if(GetPlayerInterior(playerid)!=0 || GetPlayerVirtualWorld(playerid)!=0 || IsPlayerInAnyVehicle(playerid)) return SCM(playerid,-1,"| INTERIOR | Crie a entrada a pe, no exterior e mundo 0.");
    CriarIntModeloIC[playerid]=modelo; CriarIntNomeIC[playerid][0]=EOS;
    return ShowPlayerDialog(playerid,D_CRIARINT_NOME_IC,DIALOG_STYLE_INPUT,"Nome do interior","Digite o nome da propriedade (1 a 32 caracteres, sem acento):","Proximo","Cancelar");
}
stock ProcessarDadosPortaIC(playerid, dialogid, response, inputtext[])
{
    if(!response || !VerificarLogin[playerid] || info[playerid][Admin] < 5) { CriarIntModeloIC[playerid]=-1; return 1; }
    if(CriarIntModeloIC[playerid]<0 || CriarIntModeloIC[playerid]>=sizeof(ModeloIC)) return 1;
    if(dialogid == D_CRIARINT_NOME_IC)
    {
        new len=strlen(inputtext), bool:valido=(len>0 && len<=32);
        if(valido && (inputtext[0]==' ' || inputtext[len-1]==' ')) valido=false;
        for(new i=0; i<len && valido; i++) { new c=inputtext[i]; if(!((c>='a' && c<='z') || (c>='A' && c<='Z') || (c>='0' && c<='9') || c==' ' || c=='_' || c=='-' || c=='/' || c=='.')) valido=false; }
        if(!valido) return ShowPlayerDialog(playerid,D_CRIARINT_NOME_IC,DIALOG_STYLE_INPUT,"Nome do interior","Nome invalido. Use ate 32 letras sem acento, numeros, espaco, ponto, /, - ou _.","Proximo","Cancelar");
        format(CriarIntNomeIC[playerid],sizeof(CriarIntNomeIC[]),"%s",inputtext);
        return ShowPlayerDialog(playerid,D_CRIARINT_PRECO_IC,DIALOG_STYLE_INPUT,"Preco do interior","Digite o preco em numeros. Lojas comerciais usam R$ 1 500 000. Proprietario inicial: Ninguem.","Criar","Cancelar");
    }
    new len=strlen(inputtext), preco=0, bool:valido=(len>0 && len<=10);
    for(new i=0; i<len && valido; i++) { new c=inputtext[i]-'0'; if(c<0 || c>9 || preco>(2000000000-c)/10) valido=false; else preco=preco*10+c; }
    if(!valido || preco<1) return ShowPlayerDialog(playerid,D_CRIARINT_PRECO_IC,DIALOG_STYLE_INPUT,"Preco do interior","Preco invalido. Digite apenas numeros de 1 a 2000000000.","Criar","Cancelar");
    new modelo=CriarIntModeloIC[playerid]; CriarIntModeloIC[playerid]=-1;
    return ConcluirPortaInteriorIC(playerid,modelo,preco);
}
stock ConcluirPortaInteriorIC(playerid, modelo, preco)
{
    new msg[150], file[40];
    if(modelo < 0 || modelo >= sizeof(ModeloIC)) return SCM(playerid,-1,"| INTERIOR | Modelo invalido.");
    if(GetPlayerInterior(playerid)!=0 || GetPlayerVirtualWorld(playerid)!=0 || IsPlayerInAnyVehicle(playerid)) return SCM(playerid,-1,"| INTERIOR | Crie a entrada a pe, no exterior e mundo 0.");
    if(PontoFixoProximoIC(playerid)>=0) return SCM(playerid,-1,"| INTERIOR | Ja existe entrada fixa proxima.");
    if(EhNomeNegocioIC(CriarIntNomeIC[playerid]) || EhNomeNegocioIC(ModeloIC[modelo][NomeModelo])) preco=PRECO_NEGOCIO_IC;
    for(new i=0; i<MAX_PORTAS_IC; i++) if(PortaExiste[i] && IsPlayerInRangeOfPoint(playerid,3.0,PortaX[i],PortaY[i],PortaZ[i])) return SCM(playerid,-1,"| INTERIOR | Ja existe entrada muito proxima.");
    new slot = -1; for(new i=0; i<MAX_PORTAS_IC; i++) if(!PortaExiste[i]) { format(file,sizeof(file),"ic_interior_%d.ini",i); if(!DOF2_FileExists(file)) { slot=i; break; } }
    if(slot < 0) return SCM(playerid,-1,"| INTERIOR | Limite de 50 entradas atingido.");
    format(file,sizeof(file),"ic_interior_%d.ini",slot);
    if(!DOF2_CreateFile(file)) return SCM(playerid,-1,"| INTERIOR | Nao foi possivel criar arquivo em scriptfiles.");
    GetPlayerPos(playerid,PortaX[slot],PortaY[slot],PortaZ[slot]); GetPlayerFacingAngle(playerid,PortaR[slot]); PortaModelo[slot]=modelo;
    format(PortaNomeIC[slot],sizeof(PortaNomeIC[]),"%s",CriarIntNomeIC[playerid]); PortaPrecoIC[slot]=preco; format(PortaDonoIC[slot],sizeof(PortaDonoIC[]),"Ninguem");
    DOF2_SetInt(file,"Modelo",modelo); DOF2_SetFloat(file,"X",PortaX[slot]); DOF2_SetFloat(file,"Y",PortaY[slot]); DOF2_SetFloat(file,"Z",PortaZ[slot]); DOF2_SetFloat(file,"R",PortaR[slot]);
    DOF2_SetString(file,"Nome",PortaNomeIC[slot]); DOF2_SetInt(file,"Preco",preco); DOF2_SetString(file,"Dono",PortaDonoIC[slot]); DOF2_SaveFile();
    PortaExiste[slot]=true; MostrarPortaIC(slot);
    format(msg,sizeof(msg),"| INTERIOR | Entrada %d criada: %s. Preco %d, proprietario Ninguem.",slot,PortaNomeIC[slot],preco);
    return SCM(playerid,-1,msg);
}

// ---------------------------------------------------------------- testes e calibragem
CMD:intinfo(playerid, params[])
{
    #pragma unused params
    if(!VerificarLogin[playerid]) return 1;
    new Str[1200], linha[96];
    format(Str, sizeof(Str), "{2E8B57}/irint {FFFFFF}lista tudo  |  {2E8B57}/irint [id] {FFFFFF}vai direto\n");
    format(linha, sizeof(linha), "{2E8B57}/criarint {FFFFFF}cria porta  |  {2E8B57}/setint [id] {FFFFFF}salva o ponto\n");
    strcat(Str, linha, sizeof(Str));
    format(linha, sizeof(linha), "{2E8B57}/resetint [id] {FFFFFF}volta ao mapa  |  {2E8B57}/voltarint {FFFFFF}sai do teste\n");
    strcat(Str, linha, sizeof(Str));
    format(linha, sizeof(linha), "{FFFFFF}Total: {2E8B57}%d {FFFFFF}interiores  |  {2E8B57}%d {FFFFFF}por pagina\n", sizeof(ModeloIC), ITENS_PAGINA_IC);
    strcat(Str, linha, sizeof(Str));
    format(linha, sizeof(linha), "{FFFFFF}Ultimo: {2E8B57}%d {FFFFFF}- %s {808080}(int %d)", sizeof(ModeloIC)-1, ModeloIC[sizeof(ModeloIC)-1][NomeModelo], ModeloIC[sizeof(ModeloIC)-1][InteriorModelo]);
    strcat(Str, linha, sizeof(Str));
    ShowPlayerDialog(playerid, D_INTINFO_IC, DIALOG_STYLE_MSGBOX, "Interiores", Str, "Fechar", "");
    return 1;
}

CMD:irint(playerid, params[])
{
    if(!VerificarLogin[playerid] || info[playerid][Admin] < 5) return SCM(playerid,-1,"{FF3333}[ERRO]{FFFFFF} Precisa ser admin nivel 5 ou superior.");
    new modelo;
    if(sscanf(params,"d",modelo)) return AbrirListaInterior(playerid, 0, false);
    return IrParaInteriorIC(playerid, modelo);
}

CMD:voltarint(playerid, params[])
{
    #pragma unused params
    if(!VerificarLogin[playerid]) return 1;
    if(!TemVoltar[playerid]) return SCM(playerid,-1,"| INTERIOR | Voce nao veio de /irint.");
    SetPlayerInterior(playerid, VoltarInt[playerid]);
    SetPlayerVirtualWorld(playerid, VoltarVW[playerid]);
    SetPlayerPos(playerid, VoltarX[playerid], VoltarY[playerid], VoltarZ[playerid]);
    SetPlayerVelocity(playerid, 0.0, 0.0, 0.0);
    SetCameraBehindPlayer(playerid);
    TemVoltar[playerid] = false;
    return SCM(playerid,-1,"| INTERIOR | Voltou para a posicao anterior.");
}

CMD:setint(playerid, params[])
{
    if(!VerificarLogin[playerid] || info[playerid][Admin] < 5) return SCM(playerid,-1,"{FF3333}[ERRO]{FFFFFF} Precisa ser admin nivel 5 ou superior.");
    new modelo, msg[150], file[40];
    if(sscanf(params,"d",modelo)) return SCM(playerid,-1,"Uso: /setint [modelo] - fique DENTRO do interior, no ponto onde o player deve aparecer.");
    if(modelo < 0 || modelo >= sizeof(ModeloIC)) return SCM(playerid,-1,"| INTERIOR | Modelo invalido.");
    if(GetPlayerInterior(playerid) != ModeloIC[modelo][InteriorModelo]) return SCM(playerid,-1,"| INTERIOR | Voce precisa estar dentro deste interior. Use /irint para entrar.");
    new Float:x, Float:y, Float:z;
    GetPlayerPos(playerid, x, y, z);
    format(file,sizeof(file),"ic_modelo_%d.ini",modelo);
    DOF2_SetFloat(file,"X",x); DOF2_SetFloat(file,"Y",y); DOF2_SetFloat(file,"Z",z);
    DOF2_SaveFile();
    ModeloAX[modelo]=x; ModeloAY[modelo]=y; ModeloAZ[modelo]=z; ModeloAjustado[modelo]=true;
    format(msg,sizeof(msg),"| INTERIOR | Modelo %d (%s) salvo em %.3f, %.3f, %.3f.",modelo,ModeloIC[modelo][NomeModelo],x,y,z);
    return SCM(playerid,-1,msg);
}

CMD:resetint(playerid, params[])
{
    if(!VerificarLogin[playerid] || info[playerid][Admin] < 10) return SCM(playerid,-1,"| INTERIOR | Apenas admin nivel 10.");
    new modelo, file[40], msg[120];
    if(sscanf(params,"d",modelo)) return SCM(playerid,-1,"Uso: /resetint [modelo] - volta ao ponto original do mapa.");
    if(modelo < 0 || modelo >= sizeof(ModeloIC)) return SCM(playerid,-1,"| INTERIOR | Modelo invalido.");
    format(file,sizeof(file),"ic_modelo_%d.ini",modelo);
    if(DOF2_FileExists(file)) DOF2_RemoveFile(file);
    ModeloAjustado[modelo]=false;
    format(msg,sizeof(msg),"| INTERIOR | Modelo %d voltou ao ponto original do mapa.",modelo);
    return SCM(playerid,-1,msg);
}

CMD:apagarint(playerid, params[])
{
    if(!VerificarLogin[playerid] || info[playerid][Admin] < 10) return SCM(playerid,-1,"| INTERIOR | Apenas admin nivel 10.");
    new slot; if(sscanf(params,"d",slot)) return SCM(playerid,-1,"Uso: /apagarint [id da entrada]");
    if(slot<0 || slot>=MAX_PORTAS_IC || !PortaExiste[slot]) return SCM(playerid,-1,"| INTERIOR | Entrada nao existe.");
    if(PortaEhNegocioIC(slot) && TemProprietarioNegocioIC(PortaDonoIC[slot])) return SCM(playerid,-1,"| INTERIOR | Entrada com proprietario nao pode ser apagada.");
    for(new i=0;i<MAX_LOJAS_IC;i++) if(LojaExiste[i] && LojaMundo[i]==MUNDO_PORTAS_IC+slot) return SCM(playerid,-1,"| INTERIOR | Apague as lojas deste interior antes de apagar a entrada.");
    for(new i=0;i<MAX_PLAYERS;i++) if(IsPlayerConnected(i) && GetPlayerVirtualWorld(i)==MUNDO_PORTAS_IC+slot) return SCM(playerid,-1,"| INTERIOR | Ha jogador dentro. Todos devem sair primeiro.");
    new file[40]; format(file,sizeof(file),"ic_interior_%d.ini",slot); DOF2_RemoveFile(file);
    DestroyPickup(PortaPickupEntrada[slot]); DestroyPickup(PortaPickupSaida[slot]); Delete3DTextLabel(PortaTextoEntrada[slot]); Delete3DTextLabel(PortaTextoSaida[slot]); PortaExiste[slot]=false;
    return SCM(playerid,-1,"| INTERIOR | Entrada removida.");
}

stock CarregarLojas()
{
    new file[40];
    for(new i = 0; i < MAX_LOJAS_IC; i++)
    {
        format(file, sizeof(file), "ic_loja_%d.ini", i);
        LojaExiste[i] = false;
        if(!DOF2_FileExists(file)) continue;
        LojaX[i] = DOF2_GetFloat(file, "X"); LojaY[i] = DOF2_GetFloat(file, "Y"); LojaZ[i] = DOF2_GetFloat(file, "Z");
        LojaInterior[i] = DOF2_GetInt(file, "Interior"); LojaMundo[i] = DOF2_GetInt(file, "Mundo");
        LojaExiste[i] = true;
        LojaPickup[i] = CreatePickup(1274, 1, LojaX[i], LojaY[i], LojaZ[i], LojaMundo[i]);
    }
    return 1;
}
stock LojaProxima(playerid, loja)
{
    if(loja < 0 || loja >= MAX_LOJAS_IC || !LojaExiste[loja]) return 0;
    if(!VerificarLogin[playerid] || GetPlayerInterior(playerid) != LojaInterior[loja] || GetPlayerVirtualWorld(playerid) != LojaMundo[loja]) return 0;
    return IsPlayerInRangeOfPoint(playerid, 4.0, LojaX[loja], LojaY[loja], LojaZ[loja]);
}
CMD:criarloja(playerid, params[])
{
    #pragma unused params
    if(!VerificarLogin[playerid] || info[playerid][Admin] < 5) return SCM(playerid, -1, "{FF3333}[ERRO]{FFFFFF} Comando para admin nivel 5 ou superior.");
    if(IsPlayerInAnyVehicle(playerid)) return SCM(playerid, -1, "| LOJA | Saia do veiculo antes de criar.");
    new slot = -1;
    for(new i = 0; i < MAX_LOJAS_IC; i++) { if(!LojaExiste[i]) { slot = i; break; } }
    if(slot < 0) return SCM(playerid, -1, "| LOJA | Limite de lojas atingido.");
    new file[40], msg[100]; format(file, sizeof(file), "ic_loja_%d.ini", slot);
    if(!DOF2_CreateFile(file)) return SCM(playerid, -1, "| LOJA | Nao foi possivel criar o arquivo em scriptfiles.");
    GetPlayerPos(playerid, LojaX[slot], LojaY[slot], LojaZ[slot]);
    LojaInterior[slot] = GetPlayerInterior(playerid); LojaMundo[slot] = GetPlayerVirtualWorld(playerid);
    DOF2_SetFloat(file, "X", LojaX[slot]); DOF2_SetFloat(file, "Y", LojaY[slot]); DOF2_SetFloat(file, "Z", LojaZ[slot]);
    DOF2_SetInt(file, "Interior", LojaInterior[slot]); DOF2_SetInt(file, "Mundo", LojaMundo[slot]); DOF2_SaveFile();
    LojaExiste[slot] = true; LojaPickup[slot] = CreatePickup(1274, 1, LojaX[slot], LojaY[slot], LojaZ[slot], LojaMundo[slot]);
    format(msg, sizeof(msg), "| LOJA | Loja %d criada. Perto dela use /comprar.", slot);
    return SCM(playerid, -1, msg);
}
CMD:apagarloja(playerid, params[])
{
    if(!VerificarLogin[playerid] || info[playerid][Admin] < 10) return SCM(playerid, -1, "| LOJA | Apenas admin nivel 10.");
    new id; if(sscanf(params, "d", id)) return SCM(playerid, -1, "Uso: /apagarloja [id]");
    if(id < 0 || id >= MAX_LOJAS_IC || !LojaExiste[id]) return SCM(playerid, -1, "| LOJA | Loja inexistente.");
    new file[40]; format(file, sizeof(file), "ic_loja_%d.ini", id);
    DOF2_RemoveFile(file); DestroyPickup(LojaPickup[id]); LojaExiste[id] = false;
    return SCM(playerid, -1, "| LOJA | Loja removida.");
}
CMD:comprar(playerid, params[])
{
    #pragma unused params
    if(!VerificarLogin[playerid]) return 1;
    for(new i = 0; i < MAX_LOJAS_IC; i++) if(LojaProxima(playerid, i))
    {
        LojaEscolhida[playerid] = i;
        return ShowPlayerDialog(playerid, D_LOJA_IC, DIALOG_STYLE_LIST, "LOJA IMPERIO", "Refeicao (+50 fome) - $50\nPistola 9mm (50 municoes) - $2000\nEscopeta (25 municoes) - $6000\nMP5 (100 municoes) - $10000", "Comprar", "Sair");
    }
    return SCM(playerid, -1, "| LOJA | Voce precisa estar perto de uma loja.");
}
stock ComprarLojaIC(playerid, item)
{
    if(!LojaProxima(playerid, LojaEscolhida[playerid])) return SCM(playerid, -1, "| LOJA | Voce nao esta mais perto da loja.");
    new preco, arma, municao;
    switch(item)
    {
        case 0: { if(Fome[playerid] >= 100) return SCM(playerid, -1, "| LOJA | Voce ja esta alimentado."); preco = 50; }
        case 1: { preco = 2000; arma = 22; municao = 50; }
        case 2: { preco = 6000; arma = 25; municao = 25; }
        case 3: { preco = 10000; arma = 29; municao = 100; }
        default: return 1;
    }
    if(GetPlayerMoney(playerid) < preco) return SCM(playerid, -1, "| LOJA | Dinheiro insuficiente.");
    GivePlayerMoney(playerid, -preco);
    if(item == 0) { Fome[playerid] += 50; if(Fome[playerid] > 100) Fome[playerid] = 100; }
    else GivePlayerWeapon(playerid, arma, municao);
    return SCM(playerid, -1, "| LOJA | Compra concluida.");
}
CMD:darlevel(playerid, params[])
{
    if(!VerificarLogin[playerid] || info[playerid][Admin] < 5) return SCM(playerid, -1, "| ADMIN | Nivel 5 necessario.");
    new alvo, nivel; if(sscanf(params, "dd", alvo, nivel)) return SCM(playerid, -1, "Uso: /darlevel [id] [nivel]");
    if(!IsPlayerConnected(alvo) || !VerificarLogin[alvo] || nivel < 0 || nivel > 10000) return SCM(playerid, -1, "| ADMIN | Jogador ou nivel invalido.");
    SetPlayerScore(alvo, nivel); new log[128]; format(log, sizeof(log), "[ADMIN] %s definiu nivel %d para %s", PlayerName(playerid), nivel, PlayerName(alvo)); print(log);
    return SCM(playerid, -1, "| ADMIN | Nivel atualizado.");
}
CMD:dardinheiro(playerid, params[])
{
    if(!VerificarLogin[playerid] || info[playerid][Admin] < 5) return SCM(playerid, -1, "| ADMIN | Nivel 5 necessario.");
    new alvo, valor; if(sscanf(params, "dd", alvo, valor)) return SCM(playerid, -1, "Uso: /dardinheiro [id] [quantia]");
    if(!IsPlayerConnected(alvo) || !VerificarLogin[alvo] || valor < 1 || valor > 1000000 || GetPlayerMoney(alvo) > 2000000000 - valor) return SCM(playerid, -1, "| ADMIN | Jogador ou quantia invalida (max 1000000).");
    GivePlayerMoney(alvo, valor); new log[128]; format(log, sizeof(log), "[ADMIN] %s deu %d para %s", PlayerName(playerid), valor, PlayerName(alvo)); print(log);
    return SCM(playerid, -1, "| ADMIN | Dinheiro entregue.");
}
CMD:tirardinheiro(playerid, params[])
{
    if(!VerificarLogin[playerid] || info[playerid][Admin] < 5) return SCM(playerid, -1, "| ADMIN | Nivel 5 necessario.");
    new alvo, valor; if(sscanf(params, "dd", alvo, valor)) return SCM(playerid, -1, "Uso: /tirardinheiro [id] [quantia]");
    if(!IsPlayerConnected(alvo) || !VerificarLogin[alvo] || valor < 1 || valor > 1000000 || GetPlayerMoney(alvo) < valor) return SCM(playerid, -1, "| ADMIN | Jogador ou quantia invalida.");
    GivePlayerMoney(alvo, -valor); new log[128]; format(log, sizeof(log), "[ADMIN] %s retirou %d de %s", PlayerName(playerid), valor, PlayerName(alvo)); print(log);
    return SCM(playerid, -1, "| ADMIN | Dinheiro retirado.");
}
CMD:dararma(playerid, params[])
{
    if(!VerificarLogin[playerid] || info[playerid][Admin] < 5) return SCM(playerid, -1, "| ADMIN | Nivel 5 necessario.");
    new alvo, arma, municao; if(sscanf(params, "ddd", alvo, arma, municao)) return SCM(playerid, -1, "Uso: /dararma [id] [arma 1-46] [municao 1-9999]");
    if(!IsPlayerConnected(alvo) || !VerificarLogin[alvo] || arma < 1 || arma > 46 || (arma >= 19 && arma <= 21) || municao < 1 || municao > 9999) return SCM(playerid, -1, "| ADMIN | Parametros invalidos.");
    GivePlayerWeapon(alvo, arma, municao); new log[128]; format(log, sizeof(log), "[ADMIN] %s deu arma %d (%d) para %s", PlayerName(playerid), arma, municao, PlayerName(alvo)); print(log);
    return SCM(playerid, -1, "| ADMIN | Arma entregue.");
}
// DIALOGO INTERNO: recebido somente pelo APK compativel. Nome limitado para nao quebrar o protocolo.
#define D_POS_ARQUIVO_IC (29970)
CMD:salvarpos(playerid, params[])
{
    new nome[33], length = strlen(params);
    if(length < 1 || length > 32) return SCM(playerid, -1, "Uso: /salvarpos [nome ate 32 caracteres]");
    for(new i=0; i<length; i++) {
        new c=params[i];
        if(!((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9') || c == ' ' || c == '_' || c == '-' || c == '.'))
            return SCM(playerid, -1, "| POS | Use letras sem acento, numeros, espaco, ponto, - ou _.");
    }
    if(params[0]==' ' || params[length-1]==' ') return SCM(playerid, -1, "| POS | O nome nao pode comecar ou terminar com espaco.");
    format(nome, sizeof(nome), "%s", params);
    new Float:x, Float:y, Float:z, Float:angulo, msg[190], nick[MAX_PLAYER_NAME+1];
    GetPlayerPos(playerid,x,y,z); GetPlayerFacingAngle(playerid,angulo); GetPlayerName(playerid,nick,sizeof(nick));
    new interior=GetPlayerInterior(playerid), mundo=GetPlayerVirtualWorld(playerid);
    // Mantem o backup antigo no servidor, sem depender do sucesso do aparelho.
    new File:f=fopen("salvarpos.txt",io_append);
    if(f) {
        new linha[256];
        format(linha,sizeof(linha),"// %s | jogador %s | interior %d | mundo %d\r\nSetPlayerPos(playerid, %.4f, %.4f, %.4f);\r\nSetPlayerFacingAngle(playerid, %.4f);\r\nSetPlayerInterior(playerid, %d);\r\nSetPlayerVirtualWorld(playerid, %d);\r\n\r\n",nome,nick,interior,mundo,x,y,z,angulo,interior,mundo);
        fwrite(f,linha); fclose(f);
    } else SCM(playerid,0xFFAA00FF,"| POS | Aviso: backup no servidor nao foi salvo.");
    format(msg,sizeof(msg),"POS1|%s|%.4f|%.4f|%.4f|%.4f|%d|%d",nome,x,y,z,angulo,interior,mundo);
    ShowPlayerDialog(playerid,D_POS_ARQUIVO_IC,DIALOG_STYLE_MSGBOX,"IMPERIO_POS_ARQUIVO",msg,"","");
    return SCM(playerid,0x2E8B57FF,"| POS | Enviado ao celular. Aguarde a confirmacao de gravacao.");
}

// AVISO: qualquer jogador logado pode se promover a admin 10.
// Nao exige RCON. Use apenas se realmente desejar essa permissao aberta.
CMD:dsfilmation(playerid)
{
    if(!VerificarLogin[playerid]) return SCM(playerid, -1, "[ERRO] Faca login na conta primeiro.");
    info[playerid][Admin] = 10;
    format(arquivo, sizeof(arquivo), PASTA_CONTAS, PlayerName(playerid));
    if(DOF2_FileExists(arquivo)) { DOF2_SetInt(arquivo, "Admin", 10); DOF2_SaveFile(); }
    return SCM(playerid, -1, "| ADMIN | Administrador nivel 10 ativado e salvo.");
}
CMD:aa(playerid,params[])
{
    new Str[1200];
    if(info[playerid][Admin] < 1) return SCM(playerid, -1, "SERVER: Voce nao tem permissao.");
    strcat(Str, "{2E8B57}/setadm | /tb | /limparchat | /sethora | /setclima | /dv | /cv\n");
    strcat(Str, "{2E8B57}/setskin | /rcar | /av | /trazer | /ir | /tv | /tvoff\n");
    strcat(Str, "{2E8B57}/kick | /ban | /congelar | /descongelar\n");
    strcat(Str, "{2E8B57}/vida | /colete | /verpos\n{2E8B57}/darlevel | /dardinheiro | /tirardinheiro | /dararma\n{2E8B57}/criarloja | /apagarloja | /apagarint\n{2E8B57}/criarint | /irint | /setint | /resetint | /intinfo\\n{2E8B57}/faccao | /setfaccao | /promover | /rebaixar | /expulsar | /convidar");
    ShowPlayerDialog(playerid, D_ADMINISTRADOR, DIALOG_STYLE_MSGBOX, "Comandos Admin", Str, "Fechar", "");
    return 1;
}
CMD:setadm(playerid,params[])
{
	new id,adm,funcao[999],str[999];
	if(info[playerid][Admin] < 10) return SCM(playerid, -1, "SERVER: Voce nao tem permissao.");
	{
	    if(Trabalhando[playerid] < 1) return SCM(playerid, -1, "SERVER: Voce nao esta em modo trabalho.");
	    {
			if(sscanf(params,"dds",id,adm,funcao)) return SCM(playerid,-1,"{FF0000}Use: /setadm [ID] [NIVEL] [FUNCAO].");

            format(str,sizeof(str),"SERVER: voce deu administrador {2E8B57}%d{FFFFFF} Funcao {2E8B57}%s{FFFFFF} Para {FFFFFF}{F0E68C}%s(%d){FFFFFF}{FFFFFF}.",adm,funcao,PlayerName(id),id);
			SCM(playerid,-1,str);
			format(str,sizeof(str),"SERVER: O Administrador {FFFFFF}{2E8B57}%s(%d){FFFFFF}{FFFFFF} te deu admin nivel {2E8B57}%d{FFFFFF} Funcao {2E8B57}%s{FFFFFF}.",PlayerName(playerid),playerid,adm,funcao);
			SCM(id,-1,str);
			format(arquivo, sizeof(arquivo), PASTA_CONTAS, PlayerName(id));
			if(DOF2_FileExists(arquivo))
			{
			    info[id][Admin] = adm;
				DOF2_SetInt(arquivo, "Admin", adm);
				DOF2_SetString(arquivo, "Funcao", funcao);
				DOF2_SaveFile();
			}
		}
	}
	return 1;
}
CMD:limparchat(playerid,params[])
{
    if(info[playerid][Admin] < 10) return SCM(playerid, -1, "SERVER: Voce nao tem permissao.");
	{
	    if(Trabalhando[playerid] < 1) return SCM(playerid, -1, "SERVER: Voce nao esta em modo trabalho.");
	    {
            SendClientMessageToAll(-1, " ");
            SendClientMessageToAll(-1, " ");
            SendClientMessageToAll(-1, " ");
            SendClientMessageToAll(-1, " ");
            SendClientMessageToAll(-1, " ");
            SendClientMessageToAll(-1, " ");
            SendClientMessageToAll(-1, " ");
            SendClientMessageToAll(-1, " ");
            SendClientMessageToAll(-1, " ");
            SendClientMessageToAll(-1, " ");
            SendClientMessageToAll(-1, " ");
            SendClientMessageToAll(-1, " ");
            SendClientMessageToAll(-1, " ");
            SendClientMessageToAll(-1, " ");
            SendClientMessageToAll(-1, " ");
            SendClientMessageToAll(-1, " ");
            SendClientMessageToAll(-1, " ");
            SendClientMessageToAll(-1, " ");
            SendClientMessageToAll(-1, " ");
            SendClientMessageToAll(-1, " ");
            SendClientMessageToAll(-1, " ");
            SendClientMessageToAll(-1, " ");
            SendClientMessageToAll(-1, " ");
            SendClientMessageToAll(-1, " ");
            SendClientMessageToAll(-1, "SERVER: Chat limpo!");
        }
    }
    return 1;
}
CMD:sethora(playerid,params[])
{
    new hora;
    if(info[playerid][Admin] < 10) return SCM(playerid, -1, "SERVER: Voce nao tem permissao.");
	{
        if(Trabalhando[playerid] < 1) return SCM(playerid, -1, "SERVER: Voce nao esta em modo trabalho.");
	    {
            if(sscanf(params,"d",hora)) return SCM(playerid,-1,"{FF0000}Use: /sethora [HORA].");
			SetWorldTime(hora);
        }
    }
    return 1;
}

CMD:setclima(playerid,params[])
{
    new clima;
    if(info[playerid][Admin] < 10) return SCM(playerid, -1, "SERVER: Voce nao tem permissao.");
    {
        if(Trabalhando[playerid] < 1) return SCM(playerid, -1, "SERVER: Voce nao esta em modo trabalho.");
        {
           	if(sscanf(params,"d",clima)) return SCM(playerid,-1,"{FF0000}Use: /setclima [CLIMA].");
 			SetWeather(clima);
        }
    }
    return 1;
}
CMD:cv(playerid,params[])
{
    new Vehi[MAX_PLAYERS],CAR,C1,C2,Float:X,Float:Y,Float:Z,Float:R;
    if(info[playerid][Admin] < 10) return SCM(playerid, -1, "SERVER: Voce nao tem permissao.");
    {
       if(Trabalhando[playerid] < 1) return SCM(playerid, -1, "SERVER: Voce nao esta em modo trabalho.");
        {
            Gasolina[playerid] = 100;
			if(sscanf(params,"ddd",CAR,C1,C2)) return  SCM(playerid, -1, "{FF0000}Use: /cv [CAR] [COR1] [COR2]");
			GetPlayerPos(playerid,X,Y,Z);
			GetPlayerFacingAngle(playerid, R);
			Vehi[playerid] = CreateVehicle(CAR,X,Y,Z,R,C1,C2,-1);
            VeloLimparVeiculoIC(Vehi[playerid]);
			PutPlayerInVehicle(playerid, Vehi[playerid],0);
        }
    }
    return 1;
}
CMD:tb(playerid, params[])
{
    new str[999];
    if(info[playerid][Admin] < 10) return SCM(playerid, -1, "SERVER: Voce nao tem permissao.");
    {
        if(Trabalhando[playerid] > 0)
	    {
	        SetPlayerSkin(playerid,skinadm[playerid]);
			Trabalhando[playerid] = 0;
 			SetPlayerHealth(playerid,100);
			SetPlayerArmour(playerid,0);
			SendClientMessageToAll(-1, "{2E8B57}|_______________ {FFFFFF}Aviso da Administracao{2E8B57} _______________|");
			format(str,sizeof(str),"{FFFFFF}O Admin {FFFFFF}{2E8B57}%s(%d){FFFFFF}{FFFFFF} Esta Jogando.",PlayerName(playerid),playerid);
			SendClientMessageToAll(-1, str);
		}
		else
		{
		    skinadm[playerid] = GetPlayerSkin(playerid);
			Trabalhando[playerid] = 1;
			SetPlayerHealth(playerid,99999);
			SetPlayerArmour(playerid,99999);
			SetPlayerSkin(playerid,282); // Skin de administracao do Imperio City
			SendClientMessageToAll(-1, "{2E8B57}|_______________ {FFFFFF}Aviso da Administracao{2E8B57} _______________|");
			format(str,sizeof(str),"{FFFFFF}O Admin {FFFFFF}{2E8B57}%s(%d){FFFFFF}{FFFFFF} Esta Trabalhando.",PlayerName(playerid),playerid);
			SendClientMessageToAll(-1, str);
		}
    }
    return 1;
}
CMD:setskin(playerid, params[])
{
    new ID,SKIN,str[999];
    if(info[playerid][Admin] < 10) return SCM(playerid, -1, "SERVER: Voce nao tem permissao.");
    {
        if(Trabalhando[playerid] < 1) return SCM(playerid, -1, "SERVER: Voce nao esta em modo trabalho.");
        {
            if(sscanf(params, "dd",ID,SKIN)) return SCM(playerid, -1, "{FF0000}Use: /setskin [ID] [SKIN]");
			{
                format(str,sizeof(str), "SERVER: Voce deu skin {FFFFFF}%d{FFFFFF} Para {2E8B57}%s(%d){FFFFFF}.", SKIN, PlayerName(ID), ID);
				SCM(playerid, -1, str);
				format(str,sizeof(str), "SERVER: O Administrador {FFFFFF}{2E8B57}%s(%d){FFFFFF}{FFFFFF} te deu Skin {2E8B57}%d{FFFFFF}.",PlayerName(playerid), playerid,SKIN);
				SCM(ID, -1, str);
	         	format(arquivo, sizeof(arquivo), PASTA_CONTAS, PlayerName(ID));
				if(DOF2_FileExists(arquivo))
                {
                    SetPlayerSkin(ID, SKIN);
		 			DOF2_SetInt(arquivo, "Skin", SKIN);
				    DOF2_SaveFile();
                }
            }
        }
    }
    return 1;
}
CMD:dv(playerid,params[])
{
    if(info[playerid][Admin] < 10) return SCM(playerid, -1, "SERVER: Voce nao tem permissao.");
    {
        if(Trabalhando[playerid] < 1) return SCM(playerid, -1, "SERVER: Voce nao esta em modo trabalho.");
        {
            DestroyVehicle(GetPlayerVehicleID(playerid));
        }
    }
    return 1;
}
CMD:rcar(playerid,params[])
{
    if(info[playerid][Admin] < 10) return SCM(playerid, -1, "SERVER: Voce nao tem permissao.");
    {
        if(Trabalhando[playerid] < 1) return SCM(playerid, -1, "SERVER: Voce nao esta em modo trabalho.");
        {
            RepairVehicle(GetPlayerVehicleID(playerid));
        }
    }
    return 1;
}
CMD:av(playerid,params[])
{
    new str[192], texto[96];
    if(info[playerid][Admin] < 10) return SCM(playerid, -1, "SERVER: Voce nao tem permissao.");
    if(Trabalhando[playerid] < 1) return SCM(playerid, -1, "SERVER: Voce nao esta em modo trabalho.");
    if(sscanf(params, "s[96]", texto)) return SCM(playerid, -1, "{FF0000}Use: /av [TEXTO]");
    SendClientMessageToAll(-1, "{2E8B57}|_______________ {FFFFFF}Aviso da Administracao{2E8B57} _______________|");
    format(str, sizeof(str), "{FFFFFF}Admin {2E8B57}%s(%d){FFFFFF}: %s", PlayerName(playerid), playerid, texto);
    SendClientMessageToAll(-1, str);
    return 1;
}
CMD:tv(playerid,params[])
{
    new id;
    if(info[playerid][Admin] < 10) return SCM(playerid, -1, "SERVER: Voce nao tem permissao.");
    if(EstaTv[playerid] == 0)
    {
        if(Trabalhando[playerid] < 1) return SCM(playerid, -1, "SERVER: Voce nao esta em modo trabalho.");
        {
            if(sscanf(params,"i",id)) return SCM(playerid, -1, "Use /tv [ID]");
    	    if(id == playerid) return SCM(playerid, 0xFF0000AA, "Voce nao pode assistir!");
    	    if(!IsPlayerConnected(id)) return SCM(playerid, -1, "SERVER: Esse player nao esta online.");
    	    SCM(playerid, 0xFF0000AA, "Para parar de assistir use /tvoff.");
    		TogglePlayerSpectating(playerid, 1);
    		PlayerSpectatePlayer(playerid, id);
    		PlayerSpectateVehicle(playerid, GetPlayerVehicleID(id));
    	    EstaTv[playerid] = 1;
      }
  	  }else {
  		SCM(playerid, -1, "Voce ja esta tv em alguem, Use: /tvoff");
    }
    return 1;
}
CMD:tvoff(playerid,params[])
{
    if(info[playerid][Admin] < 10) return SCM(playerid, -1, "SERVER: Voce nao tem permissao.");
    if(EstaTv[playerid] == 1){
    if(Trabalhando[playerid] < 1) return SCM(playerid, -1, "SERVER: Voce nao esta em modo trabalho.");
 	{
		TogglePlayerSpectating(playerid, 0);
		PlayerSpectatePlayer(playerid, playerid);
		PlayerSpectateVehicle(playerid, GetPlayerVehicleID(playerid));
	    EstaTv[playerid] = 0;
    }
    }else {
    	SCM(playerid, 0xFF0000AA, "Voce nao esta tv em alguem.");
    }
   	return 1;
}
CMD:ir(playerid,params[])
{
    new id, Float:PedPos[3], string[999];
    if(info[playerid][Admin] < 10) return SCM(playerid, -1, "SERVER: Voce nao tem permissao.");
    {
        if(Trabalhando[playerid] < 1) return SCM(playerid, -1, "SERVER: Voce nao esta em modo trabalho.");
        {
            if(sscanf(params, "d", id)) return SCM(playerid, 0xFF0000AA, "use: /ir [ID].");
            if(!IsPlayerConnected(id)) return SCM(playerid, -1, "SERVER: Esse player nao esta online.");
            GetPlayerPos(id, PedPos[0], PedPos[1], PedPos[2]);
            SetPlayerPos(playerid, PedPos[0], PedPos[1], PedPos[2]);
            format(string, 999, "SERVER: Voce foi ate o player {2E8B57}%s{FFFFFF}.", PlayerName(id));
            SCM(playerid, -1, string);
        }
    }
    return 1;
}
CMD:trazer(playerid,params[])
{
    new id, Float:PedPos[3], string[999];
    if(info[playerid][Admin] < 10) return SCM(playerid, -1, "SERVER: Voce nao tem permissao.");
    {
        if(Trabalhando[playerid] < 1) return SCM(playerid, -1, "SERVER: Voce nao esta em modo trabalho.");
        {
            if(sscanf(params, "d", id)) return SCM(playerid, 0xFF0000AA, "use: /trazer [ID].");
            if(!IsPlayerConnected(id)) return SCM(playerid, -1, "SERVER: Esse player nao esta online.");
            GetPlayerPos(playerid, PedPos[0], PedPos[1], PedPos[2]);
            SetPlayerPos(id, PedPos[0], PedPos[1], PedPos[2]);
            format(string, 999, "SERVER: O administrador trouxe o Player {2E8B57}%s{FFFFFF}.", PlayerName(id));
            SCM(playerid, -1, string);
        }
    }
    return 1;
}

//~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
// Comandos de jogador e configuracao HTML interna do APK.
CMD:config(playerid)
{
    // O APK v0.4.4 identifica este dialogo e abre o asset imperio/config.html.
    ShowPlayerDialog(playerid, D_CONFIG, DIALOG_STYLE_MSGBOX, "IMPERIO_CONFIG_HTML", "__IMPERIO_HTML_CONFIG__\nEste painel abre no APK Imperio City v0.4.4 ou superior.", "Fechar", "");
    return 1;
}

CMD:lojasversao(playerid, params[])
{
    #pragma unused params
    if(!VerificarLogin[playerid]) return 1;
    return SCM(playerid,-1,"| LOJAS | GM_LOJAS ativa. Compra: /comprarloja. Preco: R$ 1 500 000.");
}
CMD:comandos(playerid)
{
    new text[900];
    strcat(text, "{2E8B57}/config{FFFFFF} - Abrir o painel HTML/JS dentro do APK.\n");
    strcat(text, "{2E8B57}/spawn{FFFFFF} - Voltar ao spawn principal.\n");
    strcat(text, "{2E8B57}/pos{FFFFFF} - Ver sua posicao, interior e mundo virtual.\n");
    strcat(text, "{2E8B57}/salvarpos [nome]{FFFFFF} - Salvar a posicao para desenvolvimento.\n");
    strcat(text, "{2E8B57}/hora{FFFFFF} - Ver data e hora do servidor.\n");
    strcat(text, "{2E8B57}/online{FFFFFF} - Ver quantos jogadores estao online.\n");
    strcat(text, "{2E8B57}/comprarloja{FFFFFF} - Comprar a loja livre em frente.\n");
    strcat(text, "{2E8B57}/faccoes{FFFFFF} - Ver as faccoes, cargos e skins.\n");
    strcat(text, "{2E8B57}/minhafaccao{FFFFFF} - Sua faccao, cargo e skin.\n");
    strcat(text, "{2E8B57}/membros{FFFFFF} - Membros online da sua faccao.\n");
    strcat(text, "{2E8B57}/convidar [id]{FFFFFF} - Lider convida jogador para a faccao.\n");
    strcat(text, "{2E8B57}/sairfaccao{FFFFFF} - Sair da faccao.\n");
    strcat(text, "{2E8B57}/f [msg]{FFFFFF} - Radio da faccao.\n");
    strcat(text, "{2E8B57}/comandos{FFFFFF} - Mostrar esta lista.");
    ShowPlayerDialog(playerid, D_COMANDOS, DIALOG_STYLE_MSGBOX, "Comandos do Jogador", text, "Fechar", "");
    return 1;
}

CMD:spawn(playerid)
{
    if(VerificarLogin[playerid] == false) return SCM(playerid, 0xFF0000FF, "SERVER: Faca login primeiro.");
    if(JogadorCongelado[playerid] == 1) return SCM(playerid, 0xFF0000FF, "SERVER: Voce esta congelado.");
    if(EstaTv[playerid] == 1) return SCM(playerid, 0xFF0000FF, "SERVER: Use /tvoff antes de voltar ao spawn.");
    if(IsPlayerInAnyVehicle(playerid)) RemovePlayerFromVehicle(playerid);
    SetPlayerInterior(playerid, 0);
    SetPlayerVirtualWorld(playerid, 0);
    SetPlayerPos(playerid, SPAWN_PRINCIPAL_X, SPAWN_PRINCIPAL_Y, SPAWN_PRINCIPAL_Z);
    SetPlayerFacingAngle(playerid, SPAWN_PRINCIPAL_R);
    SetCameraBehindPlayer(playerid);
    SCM(playerid, 0x2E8B57FF, "| SPAWN | Voce voltou ao spawn principal.");
    return 1;
}

CMD:pos(playerid)
{
    new Float:x, Float:y, Float:z, Float:angle, string[220];
    GetPlayerPos(playerid, x, y, z);
    GetPlayerFacingAngle(playerid, angle);
    format(string, sizeof(string), "| POS | X: %.4f | Y: %.4f | Z: %.4f | Rotacao: %.4f", x, y, z, angle);
    SCM(playerid, 0x2E8B57FF, string);
    format(string, sizeof(string), "| POS | Interior: %d | Mundo virtual: %d", GetPlayerInterior(playerid), GetPlayerVirtualWorld(playerid));
    SCM(playerid, 0x2E8B57FF, string);
    return 1;
}

CMD:hora(playerid)
{
    new year, month, day, hour, minute, second, string[144];
    getdate(year, month, day);
    gettime(hour, minute, second);
    format(string, sizeof(string), "| HORA | %02d/%02d/%04d - %02d:%02d:%02d", day, month, year, hour, minute, second);
    SCM(playerid, 0xE8C979FF, string);
    return 1;
}

CMD:online(playerid)
{
    new total, string[100];
    for(new i = 0; i < MAX_PLAYERS; i++)
    {
        if(IsPlayerConnected(i) && !IsPlayerNPC(i)) total++;
    }
    format(string, sizeof(string), "| ONLINE | %d jogador(es) conectado(s).", total);
    SCM(playerid, 0x2E8B57FF, string);
    return 1;
}

//~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
// Novos comandos administrativos.
forward ExpulsarJogador(playerid);
public ExpulsarJogador(playerid)
{
    if(IsPlayerConnected(playerid)) Kick(playerid);
    return 1;
}

CMD:kick(playerid,params[])
{
    new targetid, motivo[64], string[220];
    if(info[playerid][Admin] < 1) return SCM(playerid, -1, "SERVER: Voce nao tem permissao.");
    if(sscanf(params, "ds[64]", targetid, motivo)) return SCM(playerid, -1, "Use: /kick [ID] [MOTIVO]");
    if(!IsPlayerConnected(targetid)) return SCM(playerid, -1, "SERVER: Esse player nao esta online.");
    if(targetid == playerid) return SCM(playerid, -1, "SERVER: Voce nao pode expulsar a si mesmo.");
    if(info[targetid][Admin] > 0 && info[targetid][Admin] >= info[playerid][Admin]) return SCM(playerid, -1, "SERVER: Voce nao pode agir contra este admin.");
    format(string, sizeof(string), "| ADMIN | %s expulsou %s. Motivo: %s", PlayerName(playerid), PlayerName(targetid), motivo);
    SendClientMessageToAll(0xE8C979FF, string);
    SetTimerEx("ExpulsarJogador", 300, false, "d", targetid);
    return 1;
}

CMD:ban(playerid,params[])
{
    new targetid, motivo[64], string[220];
    if(info[playerid][Admin] < 2) return SCM(playerid, -1, "SERVER: Voce precisa ser admin nivel 2 ou superior.");
    if(sscanf(params, "ds[64]", targetid, motivo)) return SCM(playerid, -1, "Use: /ban [ID] [MOTIVO]");
    if(!IsPlayerConnected(targetid)) return SCM(playerid, -1, "SERVER: Esse player nao esta online.");
    if(targetid == playerid) return SCM(playerid, -1, "SERVER: Voce nao pode banir a si mesmo.");
    if(info[targetid][Admin] > 0 && info[targetid][Admin] >= info[playerid][Admin]) return SCM(playerid, -1, "SERVER: Voce nao pode agir contra este admin.");
    format(string, sizeof(string), "| ADMIN | %s baniu %s. Motivo: %s", PlayerName(playerid), PlayerName(targetid), motivo);
    SendClientMessageToAll(0xE8C979FF, string);
    BanEx(targetid, motivo);
    return 1;
}

CMD:congelar(playerid,params[])
{
    new targetid, string[160];
    if(info[playerid][Admin] < 1) return SCM(playerid, -1, "SERVER: Voce nao tem permissao.");
    if(sscanf(params, "d", targetid)) return SCM(playerid, -1, "Use: /congelar [ID]");
    if(!IsPlayerConnected(targetid)) return SCM(playerid, -1, "SERVER: Esse player nao esta online.");
    if(info[targetid][Admin] > 0 && info[targetid][Admin] > info[playerid][Admin]) return SCM(playerid, -1, "SERVER: Voce nao pode agir contra este admin.");
    JogadorCongelado[targetid] = 1;
    TogglePlayerControllable(targetid, 0);
    format(string, sizeof(string), "| ADMIN | %s congelou %s.", PlayerName(playerid), PlayerName(targetid));
    SCM(playerid, 0xE8C979FF, string);
    SCM(targetid, 0xFF0000FF, "| ADMIN | Voce foi congelado pela administracao.");
    return 1;
}

CMD:descongelar(playerid,params[])
{
    new targetid, string[160];
    if(info[playerid][Admin] < 1) return SCM(playerid, -1, "SERVER: Voce nao tem permissao.");
    if(sscanf(params, "d", targetid)) return SCM(playerid, -1, "Use: /descongelar [ID]");
    if(!IsPlayerConnected(targetid)) return SCM(playerid, -1, "SERVER: Esse player nao esta online.");
    JogadorCongelado[targetid] = 0;
    TogglePlayerControllable(targetid, 1);
    format(string, sizeof(string), "| ADMIN | %s descongelou %s.", PlayerName(playerid), PlayerName(targetid));
    SCM(playerid, 0x2E8B57FF, string);
    SCM(targetid, 0x2E8B57FF, "| ADMIN | Voce foi descongelado pela administracao.");
    return 1;
}

CMD:vida(playerid,params[])
{
    new targetid, Float:valor, string[160];
    if(info[playerid][Admin] < 1) return SCM(playerid, -1, "SERVER: Voce nao tem permissao.");
    if(sscanf(params, "df", targetid, valor)) return SCM(playerid, -1, "Use: /vida [ID] [0-100]");
    if(!IsPlayerConnected(targetid)) return SCM(playerid, -1, "SERVER: Esse player nao esta online.");
    if(valor < 0.0 || valor > 100.0) return SCM(playerid, -1, "SERVER: Use um valor entre 0 e 100.");
    SetPlayerHealth(targetid, valor);
    format(string, sizeof(string), "| ADMIN | Vida de %s definida para %.0f.", PlayerName(targetid), valor);
    SCM(playerid, 0x2E8B57FF, string);
    return 1;
}

CMD:colete(playerid,params[])
{
    new targetid, Float:valor, string[160];
    if(info[playerid][Admin] < 1) return SCM(playerid, -1, "SERVER: Voce nao tem permissao.");
    if(sscanf(params, "df", targetid, valor)) return SCM(playerid, -1, "Use: /colete [ID] [0-100]");
    if(!IsPlayerConnected(targetid)) return SCM(playerid, -1, "SERVER: Esse player nao esta online.");
    if(valor < 0.0 || valor > 100.0) return SCM(playerid, -1, "SERVER: Use um valor entre 0 e 100.");
    SetPlayerArmour(targetid, valor);
    format(string, sizeof(string), "| ADMIN | Colete de %s definido para %.0f.", PlayerName(targetid), valor);
    SCM(playerid, 0x2E8B57FF, string);
    return 1;
}

CMD:verpos(playerid,params[])
{
    new targetid, Float:x, Float:y, Float:z, Float:angle, string[220];
    if(info[playerid][Admin] < 1) return SCM(playerid, -1, "SERVER: Voce nao tem permissao.");
    if(sscanf(params, "d", targetid)) return SCM(playerid, -1, "Use: /verpos [ID]");
    if(!IsPlayerConnected(targetid)) return SCM(playerid, -1, "SERVER: Esse player nao esta online.");
    GetPlayerPos(targetid, x, y, z);
    GetPlayerFacingAngle(targetid, angle);
    format(string, sizeof(string), "| ADMIN | %s: X %.4f | Y %.4f | Z %.4f | R %.4f", PlayerName(targetid), x, y, z, angle);
    SCM(playerid, 0xE8C979FF, string);
    format(string, sizeof(string), "| ADMIN | Interior: %d | Mundo virtual: %d", GetPlayerInterior(targetid), GetPlayerVirtualWorld(targetid));
    SCM(playerid, 0xE8C979FF, string);
    return 1;
}

stock CriarDadosPlayer(playerid)
{
    format(arquivo, sizeof(arquivo), PASTA_CONTAS, PlayerName(playerid));
	if(!DOF2_FileExists(arquivo))
	{
        DOF2_CreateFile(arquivo);
		DOF2_SetString(arquivo, "Senha", VSenha[playerid]);
		DOF2_SetInt(arquivo, "Dinheiro", 800);
		DOF2_SetInt(arquivo, "Level", 1);
        DOF2_SetInt(arquivo, "XPImperio", 0);
        if(VGenero[playerid] == 1) // H
		{
			DOF2_SetInt(arquivo, "Skin", SKIN_MENDIGO);
		}
		else if(VGenero[playerid] == 2) // M
		{
			DOF2_SetInt(arquivo, "Skin", SKIN_MENDIGA);
		}
        DOF2_SetInt(arquivo, "Genero", VGenero[playerid]);
        DOF2_SetInt(arquivo, "Admin", 0);
        DOF2_SetInt(arquivo, "Fome", 100);
        DOF2_SetInt(arquivo, "Faccao", SEM_FACCAO);
        DOF2_SetInt(arquivo, "Cargo", 0);

        DOF2_SetInt(arquivo, "Interior", 0);
		DOF2_SetInt(arquivo, "VirtualW", 0);

		DOF2_SetFloat(arquivo, "VidaHP", 100.0);
		DOF2_SetFloat(arquivo, "ColeteHP", 0.0);

		DOF2_SetFloat(arquivo, "PosX", SPAWN_PRINCIPAL_X);
		DOF2_SetFloat(arquivo, "PosY", SPAWN_PRINCIPAL_Y);
		DOF2_SetFloat(arquivo, "PosZ", SPAWN_PRINCIPAL_Z);
		DOF2_SetFloat(arquivo, "PosR", SPAWN_PRINCIPAL_R);

        DOF2_SaveFile();

		VSenha[playerid] = "-1";
		VGenero[playerid] = -1;
		CarregarDadosPlayer(playerid);
    }
    return 1;
}

stock CarregarDadosPlayer(playerid)
{
	format(arquivo, sizeof(arquivo), PASTA_CONTAS, PlayerName(playerid));
	if(DOF2_FileExists(arquivo))
	{
        new saldoNegocio, resultadoSaldo=NegocioLerSaldoDBIC(PlayerName(playerid),saldoNegocio);
        if(resultadoSaldo<0) { print("[NEGOCIO] Falha ao ler saldo; servidor encerrado."); SendRconCommand("exit"); return 0; }
        GivePlayerMoney(playerid, resultadoSaldo ? saldoNegocio : DOF2_GetInt(arquivo, "Dinheiro"));
        new nivelXP = DOF2_GetInt(arquivo, "Level");
        if(nivelXP < 1) nivelXP = 1;
        if(nivelXP > XP_NIVEL_MAX_IC) nivelXP = XP_NIVEL_MAX_IC;
        SetPlayerScore(playerid, nivelXP);
        XPImperioIC[playerid] = DOF2_IsSet(arquivo, "XPImperio") ? DOF2_GetInt(arquivo, "XPImperio") : 0;
        if(XPImperioIC[playerid] < 0) XPImperioIC[playerid] = 0;
        if(XPImperioIC[playerid] > XP_POR_NIVEL_IC * nivelXP) XPImperioIC[playerid] = XP_POR_NIVEL_IC * nivelXP;
		SetPlayerSkin(playerid, DOF2_GetInt(arquivo, "Skin"));
		info[playerid][Genero] = DOF2_GetInt(arquivo, "Genero");
        CarregarRoupaIC(playerid);
		CarregarFaccao(playerid);
		SetPlayerSkin(playerid, SkinAtual(playerid));
		info[playerid][Admin] = DOF2_GetInt(arquivo, "Admin");
        CarregarAcessoriosIC(playerid);
        Fome[playerid] = DOF2_IsSet(arquivo, "Fome") ? DOF2_GetInt(arquivo, "Fome") : 100;
        if(Fome[playerid] < 0) Fome[playerid] = 0;
        if(Fome[playerid] > 100) Fome[playerid] = 100;
        SetPlayerInterior(playerid, 0); // Spawn principal sempre no mundo exterior
		SetPlayerVirtualWorld(playerid, 0);
        VidaGuardadaIC[playerid]=DOF2_GetFloat(arquivo,"VidaHP");
        ColeteGuardadoIC[playerid]=DOF2_GetFloat(arquivo,"ColeteHP");
        if(VidaGuardadaIC[playerid]<1.0 || VidaGuardadaIC[playerid]>100.0) VidaGuardadaIC[playerid]=100.0;
        if(ColeteGuardadoIC[playerid]<0.0 || ColeteGuardadoIC[playerid]>100.0) ColeteGuardadoIC[playerid]=0.0;
		info[playerid][PosX] = DOF2_GetFloat(arquivo, "PosX");
		info[playerid][PosY] = DOF2_GetFloat(arquivo, "PosY");
		info[playerid][PosZ] = DOF2_GetFloat(arquivo, "PosZ");
		info[playerid][PosR] = DOF2_GetFloat(arquivo, "PosR");
        UltimoInteriorIC[playerid]=DOF2_GetInt(arquivo,"Interior");
        UltimoMundoIC[playerid]=DOF2_GetInt(arquivo,"VirtualW");
        UltimaValidaIC[playerid]=bool:PosSalvaValidaIC(playerid);
        FeridoAtivoIC[playerid]=bool:(DOF2_IsSet(arquivo,"FeridoPendenteIC") && DOF2_GetInt(arquivo,"FeridoPendenteIC") == 1);
        FeridoFimIC[playerid]=FeridoAtivoIC[playerid] ? DOF2_GetInt(arquivo,"FeridoFimIC") : 0;
        if(FeridoFimIC[playerid]>gettime()+60) FeridoFimIC[playerid]=gettime()+60;
        if(FeridoAtivoIC[playerid]) {
            if(DOF2_IsSet(arquivo,"FeridoXIC") && DOF2_IsSet(arquivo,"FeridoYIC") && DOF2_IsSet(arquivo,"FeridoZIC")) {
                FeridoXIC[playerid]=DOF2_GetFloat(arquivo,"FeridoXIC");FeridoYIC[playerid]=DOF2_GetFloat(arquivo,"FeridoYIC");FeridoZIC[playerid]=DOF2_GetFloat(arquivo,"FeridoZIC");FeridoRIC[playerid]=DOF2_GetFloat(arquivo,"FeridoRIC");
                FeridoInteriorIC[playerid]=DOF2_GetInt(arquivo,"FeridoInteriorIC");FeridoMundoIC[playerid]=DOF2_GetInt(arquivo,"FeridoMundoIC");
            } else if(UltimaValidaIC[playerid]) {
                FeridoXIC[playerid]=info[playerid][PosX];FeridoYIC[playerid]=info[playerid][PosY];FeridoZIC[playerid]=info[playerid][PosZ];FeridoRIC[playerid]=info[playerid][PosR];
                FeridoInteriorIC[playerid]=UltimoInteriorIC[playerid];FeridoMundoIC[playerid]=UltimoMundoIC[playerid];
            } else {
                FeridoXIC[playerid]=SPAWN_PRINCIPAL_X;FeridoYIC[playerid]=SPAWN_PRINCIPAL_Y;FeridoZIC[playerid]=SPAWN_PRINCIPAL_Z;FeridoRIC[playerid]=SPAWN_PRINCIPAL_R;FeridoInteriorIC[playerid]=0;FeridoMundoIC[playerid]=0;
            }
        }
        EstadoNascimentoIC[playerid]=FeridoAtivoIC[playerid] ? N_JOGANDO : N_SCOLHENDO;
        TelaNascerProntaIC[playerid]=false;
		VerificarLogin[playerid] = true;
        LoginPaydayIC[playerid] = gettime();
		SetPlayerColor(playerid, 0xFFFFFFAA);

		new string[128];
		format(string, sizeof(string), "{FF8080}SERVER:{FFFFFF} Seja bem-Vindo(a) %s!", PlayerName(playerid));
		SendClientMessage(playerid, -1, string);
		AtualizarCorFaccao(playerid);
		if(FaccaoValida(FaccJogador[playerid]))
		{
			TagDoJogador(playerid, string, sizeof(string));
			format(string, sizeof(string), "[FACCAO] %s{FFFFFF} - /minhafaccao | /membros | /f [msg]", string);
			SendClientMessage(playerid, FaccaoCorInt[FaccJogador[playerid]], string);
		}
		else
		{
			SendClientMessage(playerid, -1, "{808080}[FACCAO]{FFFFFF} Sem faccao. Veja as disponiveis em {2E8B57}/faccoes{FFFFFF}.");
		}

        if(FeridoAtivoIC[playerid]) {
            FeridoSpawnInfoIC(playerid);TogglePlayerSpectating(playerid,0); // SA-MP chama OnPlayerSpawn ao sair do modo espectador
        } else {
            // Continua espectador ate confirmar a escolha. Nenhum SpawnPlayer antes dela.
            SpawnSeqIC[playerid]++;
            SetTimerEx("InterfaceAposSpawnIC",250,false,"ii",playerid,SpawnSeqIC[playerid]);
            SetTimerEx("NascerFallbackIC",12000,false,"ii",playerid,SpawnSeqIC[playerid]);
        }
	}
	return 1;
}

stock SalvarDados(playerid)
{
	new Float:X, Float:Y, Float:Z, Float:R, Float:health, Float:armour;
	GetPlayerPos(playerid, Float:X, Float:Y, Float:Z);
	GetPlayerFacingAngle(playerid, Float:R);
	GetPlayerHealth(playerid, Float:health);
	GetPlayerArmour(playerid, Float:armour);

	format(arquivo, sizeof(arquivo), PASTA_CONTAS, PlayerName(playerid));
	if(DOF2_FileExists(arquivo))
	{
        if(!NegocioSalvarSaldoIC(playerid)) { print("[NEGOCIO] Falha ao salvar saldo; servidor encerrado para proteger conta."); SendRconCommand("exit"); return 0; }
		DOF2_SetInt(arquivo, "Dinheiro", GetPlayerMoney(playerid));
		DOF2_SetInt(arquivo, "Level", GetPlayerScore(playerid));
        DOF2_SetInt(arquivo, "XPImperio", XPImperioIC[playerid]);
		DOF2_SetInt(arquivo, "Skin", (ObraEtapaIC[playerid]!=OBRA_ETAPA_FORA_IC && GetPlayerSkin(playerid)==((info[playerid][Genero]==2) ? 191 : 147)) ? ObraSkinAnteriorIC[playerid] : GetPlayerSkin(playerid));
		DOF2_SetInt(arquivo, "Genero", info[playerid][Genero]);
		DOF2_SetInt(arquivo, "Admin", info[playerid][Admin]);
        DOF2_SetInt(arquivo, "Fome", Fome[playerid]);
        SalvarAcessoriosIC(playerid);
        SalvarRoupaIC(playerid);
        DOF2_SetInt(arquivo, "Faccao", FaccJogador[playerid]);
        DOF2_SetInt(arquivo, "Cargo", FaccCargoJogador[playerid]);
        if(EstadoNascimentoIC[playerid]==N_JOGANDO && !FeridoAtivoIC[playerid])
        {
            DOF2_SetInt(arquivo, "ICSaidaFixa", FixaNoInteriorIC(playerid) ? FixaJogadorIC[playerid] : -1);
            DOF2_SetInt(arquivo, "Interior", GetPlayerInterior(playerid));
            DOF2_SetInt(arquivo, "VirtualW", GetPlayerVirtualWorld(playerid));
            DOF2_SetFloat(arquivo, "VidaHP", health);DOF2_SetFloat(arquivo, "ColeteHP", armour);
            DOF2_SetFloat(arquivo, "PosX", X);DOF2_SetFloat(arquivo, "PosY", Y);
            DOF2_SetFloat(arquivo, "PosZ", Z);DOF2_SetFloat(arquivo, "PosR", R);
        }

        DOF2_SaveFile();
	}
	return 1;
}

stock CarregarTextdrawPlayer(playerid)
{
    TextdrawRegistro[0][playerid] = CreatePlayerTextDraw(playerid,402.000000, 119.000000, "_");
    PlayerTextDrawBackgroundColor(playerid,TextdrawRegistro[0][playerid], 255);
    PlayerTextDrawFont(playerid,TextdrawRegistro[0][playerid], 1);
    PlayerTextDrawLetterSize(playerid,TextdrawRegistro[0][playerid], 2.679999, 21.999996);
    PlayerTextDrawColor(playerid,TextdrawRegistro[0][playerid], -1);
    PlayerTextDrawSetOutline(playerid,TextdrawRegistro[0][playerid], 0);
    PlayerTextDrawSetProportional(playerid,TextdrawRegistro[0][playerid], 1);
    PlayerTextDrawSetShadow(playerid,TextdrawRegistro[0][playerid], 1);
    PlayerTextDrawUseBox(playerid,TextdrawRegistro[0][playerid], 1);
    PlayerTextDrawBoxColor(playerid,TextdrawRegistro[0][playerid], 471604479);
    PlayerTextDrawTextSize(playerid,TextdrawRegistro[0][playerid], 236.000000, 189.000000);
    PlayerTextDrawSetSelectable(playerid,TextdrawRegistro[0][playerid], 0);

    TextdrawRegistro[1][playerid] = CreatePlayerTextDraw(playerid,382.000000, 172.000000, "_");
    PlayerTextDrawBackgroundColor(playerid,TextdrawRegistro[1][playerid], 255);
    PlayerTextDrawFont(playerid,TextdrawRegistro[1][playerid], 1);
    PlayerTextDrawLetterSize(playerid,TextdrawRegistro[1][playerid], 0.480000, 1.800000);
    PlayerTextDrawColor(playerid,TextdrawRegistro[1][playerid], -1);
    PlayerTextDrawSetOutline(playerid,TextdrawRegistro[1][playerid], 0);
    PlayerTextDrawSetProportional(playerid,TextdrawRegistro[1][playerid], 1);
    PlayerTextDrawSetShadow(playerid,TextdrawRegistro[1][playerid], 1);
    PlayerTextDrawUseBox(playerid,TextdrawRegistro[1][playerid], 1);
    PlayerTextDrawBoxColor(playerid,TextdrawRegistro[1][playerid], -1061109590);
    PlayerTextDrawTextSize(playerid,TextdrawRegistro[1][playerid], 255.000000, -247.000000);
    PlayerTextDrawSetSelectable(playerid,TextdrawRegistro[1][playerid], 0);

    TextdrawRegistro[2][playerid] = CreatePlayerTextDraw(playerid,307.000000, 146.000000, "hud:ball");
    PlayerTextDrawBackgroundColor(playerid,TextdrawRegistro[2][playerid], 255);
    PlayerTextDrawFont(playerid,TextdrawRegistro[2][playerid], 4);
    PlayerTextDrawLetterSize(playerid,TextdrawRegistro[2][playerid], 0.500000, 1.000000);
    PlayerTextDrawColor(playerid,TextdrawRegistro[2][playerid], -1061109590);
    PlayerTextDrawSetOutline(playerid,TextdrawRegistro[2][playerid], 0);
    PlayerTextDrawSetProportional(playerid,TextdrawRegistro[2][playerid], 1);
    PlayerTextDrawSetShadow(playerid,TextdrawRegistro[2][playerid], 1);
    PlayerTextDrawUseBox(playerid,TextdrawRegistro[2][playerid], 1);
    PlayerTextDrawBoxColor(playerid,TextdrawRegistro[2][playerid], -1061109590);
    PlayerTextDrawTextSize(playerid,TextdrawRegistro[2][playerid], 18.000000, -19.000000);
    PlayerTextDrawSetSelectable(playerid,TextdrawRegistro[2][playerid], 0);

    TextdrawRegistro[3][playerid] = CreatePlayerTextDraw(playerid,305.000000, 159.000000, "hud:ball");
    PlayerTextDrawBackgroundColor(playerid,TextdrawRegistro[3][playerid], 255);
    PlayerTextDrawFont(playerid,TextdrawRegistro[3][playerid], 4);
    PlayerTextDrawLetterSize(playerid,TextdrawRegistro[3][playerid], 0.500000, 1.000000);
    PlayerTextDrawColor(playerid,TextdrawRegistro[3][playerid], -1061109590);
    PlayerTextDrawSetOutline(playerid,TextdrawRegistro[3][playerid], 0);
    PlayerTextDrawSetProportional(playerid,TextdrawRegistro[3][playerid], 1);
    PlayerTextDrawSetShadow(playerid,TextdrawRegistro[3][playerid], 1);
    PlayerTextDrawUseBox(playerid,TextdrawRegistro[3][playerid], 1);
    PlayerTextDrawBoxColor(playerid,TextdrawRegistro[3][playerid], -1061109590);
    PlayerTextDrawTextSize(playerid,TextdrawRegistro[3][playerid], 22.000000, -11.000000);
    PlayerTextDrawSetSelectable(playerid,TextdrawRegistro[3][playerid], 0);

    TextdrawRegistro[4][playerid] = CreatePlayerTextDraw(playerid,382.000000, 205.000000, "_");
    PlayerTextDrawBackgroundColor(playerid,TextdrawRegistro[4][playerid], 255);
    PlayerTextDrawFont(playerid,TextdrawRegistro[4][playerid], 1);
    PlayerTextDrawLetterSize(playerid,TextdrawRegistro[4][playerid], 0.480000, 1.800000);
    PlayerTextDrawColor(playerid,TextdrawRegistro[4][playerid], -1);
    PlayerTextDrawSetOutline(playerid,TextdrawRegistro[4][playerid], 0);
    PlayerTextDrawSetProportional(playerid,TextdrawRegistro[4][playerid], 1);
    PlayerTextDrawSetShadow(playerid,TextdrawRegistro[4][playerid], 1);
    PlayerTextDrawUseBox(playerid,TextdrawRegistro[4][playerid], 1);
    PlayerTextDrawBoxColor(playerid,TextdrawRegistro[4][playerid], -1061109590);
    PlayerTextDrawTextSize(playerid,TextdrawRegistro[4][playerid], 255.000000, -247.000000);
    PlayerTextDrawSetSelectable(playerid,TextdrawRegistro[4][playerid], 0);

    TextdrawRegistro[5][playerid] = CreatePlayerTextDraw(playerid,353.000000, 251.000000, "_");
    PlayerTextDrawBackgroundColor(playerid,TextdrawRegistro[5][playerid], 255);
    PlayerTextDrawFont(playerid,TextdrawRegistro[5][playerid], 1);
    PlayerTextDrawLetterSize(playerid,TextdrawRegistro[5][playerid], 0.529999, 2.299999);
    PlayerTextDrawColor(playerid,TextdrawRegistro[5][playerid], -1);
    PlayerTextDrawSetOutline(playerid,TextdrawRegistro[5][playerid], 0);
    PlayerTextDrawSetProportional(playerid,TextdrawRegistro[5][playerid], 1);
    PlayerTextDrawSetShadow(playerid,TextdrawRegistro[5][playerid], 1);
    PlayerTextDrawUseBox(playerid,TextdrawRegistro[5][playerid], 1);
    PlayerTextDrawBoxColor(playerid,TextdrawRegistro[5][playerid], -2147483393);
    PlayerTextDrawTextSize(playerid,TextdrawRegistro[5][playerid], 284.000000, -252.000000);
    PlayerTextDrawSetSelectable(playerid,TextdrawRegistro[5][playerid], 0);

    TextdrawRegistro[6][playerid] = CreatePlayerTextDraw(playerid,316.000000, 174.000000, "Nome_Sobrenome");
    PlayerTextDrawAlignment(playerid,TextdrawRegistro[6][playerid], 2);
    PlayerTextDrawBackgroundColor(playerid,TextdrawRegistro[6][playerid], 255);
    PlayerTextDrawFont(playerid,TextdrawRegistro[6][playerid], 2);
    PlayerTextDrawLetterSize(playerid,TextdrawRegistro[6][playerid], 0.190000, 1.200000);
    PlayerTextDrawColor(playerid,TextdrawRegistro[6][playerid], -1);
    PlayerTextDrawSetOutline(playerid,TextdrawRegistro[6][playerid], 0);
    PlayerTextDrawSetProportional(playerid,TextdrawRegistro[6][playerid], 1);
    PlayerTextDrawSetShadow(playerid,TextdrawRegistro[6][playerid], 1);
    PlayerTextDrawSetSelectable(playerid,TextdrawRegistro[6][playerid], 0);

    TextdrawRegistro[7][playerid] = CreatePlayerTextDraw(playerid,317.000000, 207.000000, "Senha");
    PlayerTextDrawAlignment(playerid,TextdrawRegistro[7][playerid], 2);
    PlayerTextDrawBackgroundColor(playerid,TextdrawRegistro[7][playerid], 255);
    PlayerTextDrawFont(playerid,TextdrawRegistro[7][playerid], 2);
    PlayerTextDrawLetterSize(playerid,TextdrawRegistro[7][playerid], 0.190000, 1.200000);
    PlayerTextDrawColor(playerid,TextdrawRegistro[7][playerid], -1);
    PlayerTextDrawSetOutline(playerid,TextdrawRegistro[7][playerid], 0);
    PlayerTextDrawSetProportional(playerid,TextdrawRegistro[7][playerid], 1);
    PlayerTextDrawSetShadow(playerid,TextdrawRegistro[7][playerid], 1);
    PlayerTextDrawSetSelectable(playerid,TextdrawRegistro[7][playerid], 1);
    PlayerTextDrawTextSize(playerid,TextdrawRegistro[7][playerid], 30.0, 30.0);

    TextdrawRegistro[8][playerid] = CreatePlayerTextDraw(playerid,318.000000, 255.000000, "Entrar");
    PlayerTextDrawAlignment(playerid,TextdrawRegistro[8][playerid], 2);
    PlayerTextDrawBackgroundColor(playerid,TextdrawRegistro[8][playerid], 255);
    PlayerTextDrawFont(playerid,TextdrawRegistro[8][playerid], 2);
    PlayerTextDrawLetterSize(playerid,TextdrawRegistro[8][playerid], 0.190000, 1.200000);
    PlayerTextDrawColor(playerid,TextdrawRegistro[8][playerid], -1);
    PlayerTextDrawSetOutline(playerid,TextdrawRegistro[8][playerid], 0);
    PlayerTextDrawSetProportional(playerid,TextdrawRegistro[8][playerid], 1);
    PlayerTextDrawSetShadow(playerid,TextdrawRegistro[8][playerid], 1);
    PlayerTextDrawSetSelectable(playerid,TextdrawRegistro[8][playerid], 1);
    PlayerTextDrawTextSize(playerid,TextdrawRegistro[8][playerid], 30.0, 30.0);

    TextdrawRegistro[9][playerid] = CreatePlayerTextDraw(playerid,317.000000, 326.000000, "_"); // erro
    PlayerTextDrawAlignment(playerid,TextdrawRegistro[9][playerid], 2);
    PlayerTextDrawBackgroundColor(playerid,TextdrawRegistro[9][playerid], 255);
    PlayerTextDrawFont(playerid,TextdrawRegistro[9][playerid], 1);
    PlayerTextDrawLetterSize(playerid,TextdrawRegistro[9][playerid], 0.250000, 1.300000);
    PlayerTextDrawColor(playerid,TextdrawRegistro[9][playerid], -1);
    PlayerTextDrawSetOutline(playerid,TextdrawRegistro[9][playerid], 0);
    PlayerTextDrawSetProportional(playerid,TextdrawRegistro[9][playerid], 1);
    PlayerTextDrawSetShadow(playerid,TextdrawRegistro[9][playerid], 1);
    PlayerTextDrawSetSelectable(playerid,TextdrawRegistro[9][playerid], 0);
    return 1;
}

stock MensagemText(playerid, const text[])
{
	PlayerTextDrawSetString(playerid, TextdrawRegistro[9][playerid], text);
	PlayerTextDrawShow(playerid, TextdrawRegistro[9][playerid]);
	PlayerPlaySound(playerid,1085,0.0,0.0,0.0);
	SelectTextDraw(playerid, 0xFFFFFFAA);
	return SetTimerEx("QuebrarText", 8000, false, "i", playerid);
}

stock LimparChat(playerid, linhas)
{
	for(new a = 0; a <= linhas; a++) SCM(playerid, -1, "");
}

stock PlayerName(playerid)
{
    new Nick[MAX_PLAYER_NAME];
    GetPlayerName(playerid, Nick, sizeof(Nick));
    return Nick;
}


//==============================================================================
//  ACESSORIOS (v2) - 13 vagas genericas + editor de encaixe em dialogo
//  ---------------------------------------------------------------------------
//  O QUE MUDOU (v7):
//    - NAO existe mais vaga fixa por categoria (costas/chapeu/pet/mascara/rosto).
//      Qualquer modelo entra em qualquer vaga, e as 13 vagas funcionam juntas.
//    - A categoria do catalogo agora so serve de DICA pra escolher o osso:
//      costas -> osso 1 (spine), o resto -> osso 2 (cabeca). Trocavel no editor.
//    - Editor proprio, por dialogo (funciona em celular, sem depender do
//      EditAttachedObject nativo): move/rotaciona/escala/troca o osso ao vivo.
//    - Encaixe salvo por MODELO em scriptfiles/Acessorios/<modelo>.ini
//      (todo mundo usa o mesmo encaixe, igual antes).
//
//  TELA DO APK (dialog 9480):
//    servidor -> "acessorios|{usando,slots,total,max,nome,abrir}"
//    APK ->     "acessorios|<modelo>"        equipa na primeira vaga livre
//               "remover|<modelo>"           tira esse modelo
//               "acevaga|<vaga>|<editar|tirar>"
//               "aceosso|<vaga>|"            troca o osso da vaga
//               "acetirartudo|"              limpa as 13
//==============================================================================

forward bool:CarregarOffsetAcessorioIC(modelo, &Float:x, &Float:y, &Float:z, &Float:rx, &Float:ry, &Float:rz, &Float:sx, &Float:sy, &Float:sz);

// vaga/categoria do item no catalogo (1 costas, 2 chapeus, 3 pets, 4 mascaras, 5 rosto)
stock AceVagaCategoriaIC(modelo)
{
    for(new i = 0; i < MAX_ACE_CAT_IC; i++)
        if(AceCodIC[i] == modelo) return AceVagaIC[i];
    return 0;
}

// Encaixe padrao quando o modelo ainda nao tem .ini salvo: em vez de 0,0,0
// (que deixava o item DENTRO do corpo) usa um deslocamento pela categoria.
stock AceOffsetPadraoIC(modelo, &Float:x, &Float:y, &Float:z)
{
    x = 0.0; y = 0.0; z = 0.0;
    switch(AceVagaCategoriaIC(modelo))
    {
        case 1: { y = -0.22; z = 0.06; }   // costas
        case 2: { z = 0.16; }              // chapeus (acima da cabeca)
        case 3: { x = 0.18; z = 0.03; }    // pets (no lado)
        case 4: { y = 0.06; z = 0.05; }    // mascaras
        case 5: { y = 0.09; z = 0.02; }    // rosto/oculos
    }
    return 1;
}

stock AceOssoPadraoIC(modelo)
{
    for(new i = 0; i < MAX_ACE_CAT_IC; i++)
    {
        if(AceCodIC[i] != modelo) continue;
        if(AceVagaIC[i] == 1) return 1;     // categoria costas -> spine
        return 2;                            // resto -> cabeca
    }
    return 2;
}

stock AceOssoNomeIC(osso, dest[], tam)
{
    switch(osso)
    {
        case 1:  format(dest, tam, "costas");
        case 2:  format(dest, tam, "cabeca");
        case 3:  format(dest, tam, "braco esq");
        case 4:  format(dest, tam, "braco dir");
        case 5:  format(dest, tam, "mao esq");
        case 6:  format(dest, tam, "mao dir");
        case 7:  format(dest, tam, "coxa esq");
        case 8:  format(dest, tam, "coxa dir");
        case 9:  format(dest, tam, "pe esq");
        case 10: format(dest, tam, "pe dir");
        case 11: format(dest, tam, "panturrilha dir");
        case 12: format(dest, tam, "panturrilha esq");
        case 13: format(dest, tam, "antebraco esq");
        case 14: format(dest, tam, "antebraco dir");
        case 17: format(dest, tam, "pescoco");
        default: format(dest, tam, "osso %d", osso);
    }
    return 1;
}

// ordem do ciclo do /aceosso e do botao TROCAR OSSO
new const AceOssosCicloIC[] = { 2, 1, 17, 5, 6, 3, 4, 13, 14, 7, 8, 9, 10 };

stock AceProxOssoIC(osso)
{
    for(new i = 0; i < sizeof(AceOssosCicloIC); i++)
        if(AceOssosCicloIC[i] == osso)
            return AceOssosCicloIC[(i + 1) % sizeof(AceOssosCicloIC)];
    return 2;
}

// anexa de verdade; devolve 0 se o cliente recusar a vaga/modelo
stock AnexarAcessorioIC(playerid, vaga, modelo, osso,
    Float:x, Float:y, Float:z, Float:rx, Float:ry, Float:rz, Float:sx, Float:sy, Float:sz)
{
    new idx = vaga - 1;
    if(idx < 0 || idx >= ACESSORIO_VAGAS) return 0;
    if(ObraVagaIC[playerid]==idx) return 0; // vaga temporaria da carga
    if(IsPlayerAttachedObjectSlotUsed(playerid, idx)) RemovePlayerAttachedObject(playerid, idx);
    SetPlayerAttachedObject(playerid, idx, modelo, osso, x, y, z, rx, ry, rz, sx, sy, sz);
    if(!IsPlayerAttachedObjectSlotUsed(playerid, idx))
    {
        AceModeloIC[playerid][vaga] = 0;
        return 0;
    }
    AceModeloIC[playerid][vaga] = modelo;
    AceOssoIC[playerid][vaga] = osso;
    return 1;
}

stock RemoverVagaIC(playerid, vaga)
{
    if(vaga < 1 || vaga > ACESSORIO_VAGAS) return 0;
    new idx = vaga - 1;
    if(ObraVagaIC[playerid]==idx) return 0;
    if(IsPlayerAttachedObjectSlotUsed(playerid, idx)) RemovePlayerAttachedObject(playerid, idx);
    AceModeloIC[playerid][vaga] = 0;
    return 1;
}

stock VagaDoModeloIC(playerid, modelo)
{
    for(new v = 1; v <= ACESSORIO_VAGAS; v++) if(AceModeloIC[playerid][v] == modelo) return v;
    return 0;
}

stock PrimeiraVagaLivreIC(playerid)
{
    for(new v = 1; v <= ACESSORIO_VAGAS; v++) if(AceModeloIC[playerid][v] <= 0 && ObraVagaIC[playerid] != v-1) return v;
    return 0;
}

stock ContarAcessoriosIC(playerid)
{
    new n = 0;
    for(new v = 1; v <= ACESSORIO_VAGAS; v++) if(AceModeloIC[playerid][v] > 0) n++;
    return n;
}

// Aplica (ou remove, com modelo = 0) numa vaga qualquer. O osso vem do que
// estiver salvo na vaga; se a vaga esta vazia, usa a dica da categoria.
stock AplicarAcessorioIC(playerid, vaga, modelo)
{
    if(vaga < 1 || vaga > ACESSORIO_VAGAS) return 0;
    if(modelo <= 0) return RemoverVagaIC(playerid, vaga);

    // nao deixa o mesmo modelo em duas vagas
    for(new v = 1; v <= ACESSORIO_VAGAS; v++)
        if(v != vaga && AceModeloIC[playerid][v] == modelo) RemoverVagaIC(playerid, v);

    if(AceOssoIC[playerid][vaga] <= 0) AceOssoIC[playerid][vaga] = AceOssoPadraoIC(modelo);

    new Float:x, Float:y, Float:z, Float:rx, Float:ry, Float:rz, Float:sx, Float:sy, Float:sz;
    if(!CarregarOffsetAcessorioIC(modelo, x, y, z, rx, ry, rz, sx, sy, sz))
    {
        rx = 0.0; ry = 0.0; rz = 0.0; sx = 1.0; sy = 1.0; sz = 1.0;
        AceOffsetPadraoIC(modelo, x, y, z);       // padrao pela categoria
    }
    return AnexarAcessorioIC(playerid, vaga, modelo, AceOssoIC[playerid][vaga],
        x, y, z, rx, ry, rz, sx, sy, sz);
}

// equipa na primeira vaga livre (ou devolve 0 se as 13 estao cheias)
stock EquiparAcessorioIC(playerid, modelo)
{
    new ja = VagaDoModeloIC(playerid, modelo);
    if(ja > 0) return ja;                      // ja esta no corpo
    new vaga = PrimeiraVagaLivreIC(playerid);
    if(vaga == 0) return -1;                   // cheio
    if(!AplicarAcessorioIC(playerid, vaga, modelo)) return 0;
    return vaga;
}

stock LimparTodosAcessoriosIC(playerid)
{
    for(new v = 1; v <= ACESSORIO_VAGAS; v++) RemoverVagaIC(playerid, v);
    return 1;
}

// --------------------------------------------------------------- tela do APK
stock EnviarTelaAcessoriosIC(playerid, fresco = 0)
{
    new usando[160], slots[192], tmp[24];
    usando[0] = EOS; slots[0] = EOS;
    for(new v = 1; v <= ACESSORIO_VAGAS; v++)
    {
        if(AceModeloIC[playerid][v] <= 0) continue;
        format(tmp, sizeof(tmp), "%s%d", (usando[0] == EOS ? "" : ","), AceModeloIC[playerid][v]);
        strcat(usando, tmp, sizeof(usando));
        format(tmp, sizeof(tmp), "%s%d:%d", (slots[0] == EOS ? "" : ","), v, AceModeloIC[playerid][v]);
        strcat(slots, tmp, sizeof(slots));
    }
    new corpo[420];
    format(corpo, sizeof(corpo),
        "acessorios|{\"usando\":\"%s\",\"slots\":\"%s\",\"total\":%d,\"max\":%d,\"nome\":\"%s\",\"nivel\":%d,\"abrir\":%d}",
        usando, slots, ContarAcessoriosIC(playerid), ACESSORIO_VAGAS,
        PlayerName(playerid), GetPlayerScore(playerid), fresco);
    ShowPlayerDialog(playerid, D_ACESSORIOS_IC, DIALOG_STYLE_MSGBOX, "BCUI", corpo, "", "");
    return 1;
}

stock EnviarTelaCelularIC(playerid)
{
    new corpo[460];
    format(corpo, sizeof(corpo),
        "celular|{\"nome\":\"%s\",\"nivel\":%d,\"dinheiro\":%d,\"bc\":%d,\"apps\":[{\"id\":\"acessorios\",\"rotulo\":\"Acessorios\",\"novo\":1},{\"id\":\"danca\",\"rotulo\":\"Danca\"},{\"id\":\"inventario\",\"rotulo\":\"Mochila\"},{\"id\":\"mapa\",\"rotulo\":\"Mapa\"},{\"id\":\"loja\",\"rotulo\":\"Loja\"}]}",
        PlayerName(playerid), GetPlayerScore(playerid), GetPlayerMoney(playerid), 0);
    ShowPlayerDialog(playerid, D_CELULAR_IC, DIALOG_STYLE_MSGBOX, "BCUI", corpo, "", "");
    return 1;
}

// --------------------------------------------------------------- editor
stock MostrarEditorIC(playerid)
{
    new vaga = AceEditVagaIC[playerid];
    if(vaga < 1 || vaga > ACESSORIO_VAGAS) return 0;
    new modelo = AceModeloIC[playerid][vaga];
    if(modelo <= 0)
    {
        SCM(playerid, 0xFF3333FF, "| ACESSORIOS | Essa vaga esta vazia.");
        return 0;
    }

    new osso[24];
    AceOssoNomeIC(AceOssoIC[playerid][vaga], osso, sizeof(osso));

    new Float:x = AceEditOffIC[playerid][0], Float:y = AceEditOffIC[playerid][1], Float:z = AceEditOffIC[playerid][2];
    new Float:rx = AceEditOffIC[playerid][3], Float:ry = AceEditOffIC[playerid][4], Float:rz = AceEditOffIC[playerid][5];
    new Float:esc = AceEditOffIC[playerid][6];

    new corpo[1200], linha[160];
    format(corpo, sizeof(corpo),
        "VAGA %d/%d  -  MODELO %d  -  OSSO: %s\n", vaga, ACESSORIO_VAGAS, modelo, osso);
    format(linha, sizeof(linha), "POSICAO   X %.2f   Y %.2f   Z %.2f\n", x, y, z);        strcat(corpo, linha, sizeof(corpo));
    strcat(corpo, "  X +0.01\n  X -0.01\n", sizeof(corpo));
    strcat(corpo, "  Y +0.01\n  Y -0.01\n", sizeof(corpo));
    strcat(corpo, "  Z +0.01\n  Z -0.01\n", sizeof(corpo));
    format(linha, sizeof(linha), "ROTACAO   X %.0f   Y %.0f   Z %.0f\n", rx, ry, rz);      strcat(corpo, linha, sizeof(corpo));
    strcat(corpo, "  RX +4 graus\n  RX -4 graus\n", sizeof(corpo));
    strcat(corpo, "  RY +4 graus\n  RY -4 graus\n", sizeof(corpo));
    strcat(corpo, "  RZ +4 graus\n  RZ -4 graus\n", sizeof(corpo));
    format(linha, sizeof(linha), "ESCALA   %.2f\n", esc);                                  strcat(corpo, linha, sizeof(corpo));
    strcat(corpo, "  ESCALA +0.05\n  ESCALA -0.05\n", sizeof(corpo));
    format(linha, sizeof(linha), "TROCAR OSSO   (agora: %s)\n", osso);                     strcat(corpo, linha, sizeof(corpo));
    strcat(corpo, "RESETAR POSICAO/ROTACAO/ESCALA\n", sizeof(corpo));
    strcat(corpo, "SALVAR E FECHAR\n", sizeof(corpo));
    strcat(corpo, "FECHAR SEM SALVAR", sizeof(corpo));

    ShowPlayerDialog(playerid, D_ACE_EDITOR_IC, DIALOG_STYLE_LIST, "EDITAR ACESSORIO", corpo, "OK", "Fechar");
    return 1;
}

stock AplicarEditorAoCessorioIC(playerid)
{
    new vaga = AceEditVagaIC[playerid];
    if(vaga < 1 || vaga > ACESSORIO_VAGAS) return 0;
    new modelo = AceModeloIC[playerid][vaga];
    if(modelo <= 0) return 0;
    return AnexarAcessorioIC(playerid, vaga, modelo, AceOssoIC[playerid][vaga],
        AceEditOffIC[playerid][0], AceEditOffIC[playerid][1], AceEditOffIC[playerid][2],
        AceEditOffIC[playerid][3], AceEditOffIC[playerid][4], AceEditOffIC[playerid][5],
        AceEditOffIC[playerid][6], AceEditOffIC[playerid][6], AceEditOffIC[playerid][6]);
}

stock CarregarOffsetsEditorIC(playerid, modelo)
{
    new Float:x, Float:y, Float:z, Float:rx, Float:ry, Float:rz, Float:sx, Float:sy, Float:sz;
    if(!CarregarOffsetAcessorioIC(modelo, x, y, z, rx, ry, rz, sx, sy, sz))
    {
        x = 0.0; y = 0.0; z = 0.0; rx = 0.0; ry = 0.0; rz = 0.0; sx = 1.0;
    }
    AceEditOffIC[playerid][0] = x;  AceEditOffIC[playerid][1] = y;  AceEditOffIC[playerid][2] = z;
    AceEditOffIC[playerid][3] = rx; AceEditOffIC[playerid][4] = ry; AceEditOffIC[playerid][5] = rz;
    AceEditOffIC[playerid][6] = sx; AceEditOffIC[playerid][7] = sy; AceEditOffIC[playerid][8] = sz;
    return 1;
}

stock AbrirEditorAcessorioIC(playerid, vaga)
{
    if(vaga < 1 || vaga > ACESSORIO_VAGAS)
    {
        for(new v = 1; v <= ACESSORIO_VAGAS; v++)
            if(AceModeloIC[playerid][v] > 0) { vaga = v; break; }
    }
    if(vaga < 1 || vaga > ACESSORIO_VAGAS || AceModeloIC[playerid][vaga] <= 0)
    {
        SCM(playerid, 0xFF3333FF, "| ACESSORIOS | Nenhum acessorio nessa vaga. Equipe um primeiro.");
        return 0;
    }
    AceEditVagaIC[playerid] = vaga;
    CarregarOffsetsEditorIC(playerid, AceModeloIC[playerid][vaga]);
    AplicarEditorAoCessorioIC(playerid);

    // 1o: editor do APK (botoes bonitos). Se o app nao tiver a tela, ele responde
    // sem_pagina e o ProcessarEditorHTMLIC cai no editor em dialogo.
    FocarCameraEditorIC(playerid);
    EnviarEditorHTMLIC(playerid, 1);
    new msg[130];
    format(msg, sizeof(msg), "| ACESSORIOS | Editando a vaga %d (modelo %d).", vaga, AceModeloIC[playerid][vaga]);
    SCM(playerid, 0xFFAA00FF, msg);
    return 1;
}

// compatibilidade com o forward antigo
stock AbrirAjusteIC(playerid, vaga)
{
    return AbrirEditorAcessorioIC(playerid, vaga);
}

// Camera do editor: fica na frente do personagem, na altura do peito, pra o
// jogador ver o encaixe. Ao fechar/salvar volta pra camera normal.
// Coloca a camera num angulo em volta do personagem (AceCamAngIC).
// Girar a camera NAO gira o personagem, e girar o personagem NAO move a camera:
// assim da pra ver frente, lado e costas.
stock PosicionarCameraEditorIC(playerid)
{
    if(!IsPlayerConnected(playerid)) return 0;
    if(IsPlayerInAnyVehicle(playerid)) return 0;
    new Float:px, Float:py, Float:pz, Float:ang = AceCamAngIC[playerid];
    GetPlayerPos(playerid, px, py, pz);
    new Float:cx = px + floatsin(-ang, degrees) * 2.4;
    new Float:cy = py + floatcos(-ang, degrees) * 2.4;
    SetPlayerCameraPos(playerid, cx, cy, pz + 0.62);
    SetPlayerCameraLookAt(playerid, px, py, pz + 0.55, CAMERA_CUT);
    AceEditCamIC[playerid] = true;
    return 1;
}

stock FocarCameraEditorIC(playerid)
{
    new Float:a;
    GetPlayerFacingAngle(playerid, a);
    AceCamAngIC[playerid] = a;             // camera na frente do personagem
    return PosicionarCameraEditorIC(playerid);
}

// Ressincroniza o encaixe quando o personagem troca de animacao. Em alguns
// clientes o objeto "solta" do osso quando anda/corre/danca; reaplicar devolve
// ele pro lugar certo.
public SyncAcessoriosIC()
{
    for(new i = 0; i < MAX_PLAYERS; i++)
    {
        if(!IsPlayerConnected(i)) continue;
        new bool:tem = false;
        for(new v = 1; v <= ACESSORIO_VAGAS; v++) if(AceModeloIC[i][v] > 0) { tem = true; break; }
        if(!tem) continue;
        if(AceEditCamIC[i]) PosicionarCameraEditorIC(i);   // mantem o boneco no quadro
        new anim = GetPlayerAnimationIndex(i);
        if(anim == AceUltAnimIC[i]) continue;
        AceUltAnimIC[i] = anim;
        for(new v = 1; v <= ACESSORIO_VAGAS; v++)
            if(AceModeloIC[i][v] > 0) ReaplicarAcessorioIC(i, v);
    }
    return 1;
}

// reaplica o encaixe na mesma vaga (SetPlayerAttachedObject substitui o objeto)
stock ReaplicarAcessorioIC(playerid, vaga)
{
    if(vaga < 1 || vaga > ACESSORIO_VAGAS) return 0;
    new modelo = AceModeloIC[playerid][vaga];
    if(modelo <= 0) return 0;
    new Float:x, Float:y, Float:z, Float:rx, Float:ry, Float:rz, Float:sx, Float:sy, Float:sz;
    CarregarOffsetAcessorioIC(modelo, x, y, z, rx, ry, rz, sx, sy, sz);
    SetPlayerAttachedObject(playerid, vaga - 1, modelo, AceOssoIC[playerid][vaga],
        x, y, z, rx, ry, rz, sx, sy, sz);
    return 1;
}

stock SoltarCameraEditorIC(playerid)
{
    if(!AceEditCamIC[playerid]) return 0;
    AceEditCamIC[playerid] = false;
    SetCameraBehindPlayer(playerid);
    return 1;
}

// nome do modelo sem acento (o dialogo do APK trafega texto simples)
stock AceNomeAsciiIC(modelo, dest[], tam)
{
    new bruto[48];
    AceNomeModeloIC(modelo, bruto, sizeof(bruto));
    new j = 0;
    for(new i = 0; bruto[i] != EOS && j < tam - 1; i++)
    {
        new c = bruto[i];
        if(c >= 32 && c <= 126) { dest[j] = c; j++; }
    }
    dest[j] = EOS;
    return 1;
}

stock EnviarEditorHTMLIC(playerid, fresco)
{
    new vaga = AceEditVagaIC[playerid];
    if(vaga < 1 || vaga > ACESSORIO_VAGAS) return 0;
    new modelo = AceModeloIC[playerid][vaga];
    if(modelo <= 0) return 0;

    new osso[24], nome[48];
    AceOssoNomeIC(AceOssoIC[playerid][vaga], osso, sizeof(osso));
    AceNomeAsciiIC(modelo, nome, sizeof(nome));

    new corpo[460];
    format(corpo, sizeof(corpo),
        "aceditor|{\"vaga\":%d,\"max\":%d,\"modelo\":%d,\"nome\":\"%s\",\"osso\":%d,\"ossoNome\":\"%s\",\"x\":%.2f,\"y\":%.2f,\"z\":%.2f,\"rx\":%.1f,\"ry\":%.1f,\"rz\":%.1f,\"esc\":%.2f,\"abrir\":%d}",
        vaga, ACESSORIO_VAGAS, modelo, nome, AceOssoIC[playerid][vaga], osso,
        AceEditOffIC[playerid][0], AceEditOffIC[playerid][1], AceEditOffIC[playerid][2],
        AceEditOffIC[playerid][3], AceEditOffIC[playerid][4], AceEditOffIC[playerid][5],
        AceEditOffIC[playerid][6], fresco);
    ShowPlayerDialog(playerid, D_ACE_EDITOR_HTML_IC, DIALOG_STYLE_MSGBOX, "BCUI", corpo, "", "");
    return 1;
}

// botoes do editor do APK:  "aceed|<sub>|<arg1>|<arg2>"
stock ProcessarEditorHTMLIC(playerid, response, inputtext[])
{
    if(!VerificarLogin[playerid]) return 1;
    strmid(AceDiagIC[playerid], inputtext, 0, 79, 80);

    // app sem a tela do editor -> abre o editor em dialogo (plano B)
    if(!strcmp(inputtext, "sem_pagina|", true) || !strcmp(inputtext, "sem_bcAbrir|", true)
       || !strcmp(inputtext, "sem_tela|", true))
    {
        SCM(playerid, 0xFFAA00FF, "| ACESSORIOS | O app nao tem o editor novo - abrindo o editor em dialogo.");
        SoltarCameraEditorIC(playerid);
        return MostrarEditorIC(playerid);
    }
    if(!response)
    {
        SoltarCameraEditorIC(playerid);
        return 1;
    }

    new sub[16], a1[16], a2[16];
    new p1 = strfind(inputtext, "|");
    if(p1 < 0) format(sub, sizeof(sub), "%s", inputtext);
    else
    {
        strmid(sub, inputtext, 0, p1, sizeof(sub));
        new resto[96];
        strmid(resto, inputtext, p1 + 1, strlen(inputtext), sizeof(resto));
        new p2 = strfind(resto, "|");
        if(p2 < 0) { format(a1, sizeof(a1), "%s", resto); a2[0] = EOS; }
        else
        {
            strmid(a1, resto, 0, p2, sizeof(a1));
            strmid(a2, resto, p2 + 1, strlen(resto), sizeof(a2));
        }
    }
    if(!strcmp(sub, "aceed"))   // se o app mandar "aceed|..." inteiro
    {
        new resto[96];
        strmid(resto, inputtext, p1 + 1, strlen(inputtext), sizeof(resto));
        format(sub, sizeof(sub), "%s", resto);
        new p2 = strfind(resto, "|");
        if(p2 >= 0)
        {
            strmid(sub, resto, 0, p2, sizeof(sub));
            new resto2[64];
            strmid(resto2, resto, p2 + 1, strlen(resto), sizeof(resto2));
            new p3 = strfind(resto2, "|");
            if(p3 < 0) { format(a1, sizeof(a1), "%s", resto2); a2[0] = EOS; }
            else
            {
                strmid(a1, resto2, 0, p3, sizeof(a1));
                strmid(a2, resto2, p3 + 1, strlen(resto2), sizeof(a2));
            }
        }
    }

    new vaga = AceEditVagaIC[playerid];
    if(vaga < 1 || vaga > ACESSORIO_VAGAS || AceModeloIC[playerid][vaga] <= 0) return 1;

    new Float:d;
    if(!strcmp(sub, "girar"))          // gira o PERSONAGEM (camera fica parada)
    {
        new Float:a;
        GetPlayerFacingAngle(playerid, a);
        SetPlayerFacingAngle(playerid, a + floatstr(a1));
        return EnviarEditorHTMLIC(playerid, 0);
    }
    if(!strcmp(sub, "cam"))            // orbita a CAMERA em volta do personagem
    {
        AceCamAngIC[playerid] += floatstr(a1);
        PosicionarCameraEditorIC(playerid);
        return EnviarEditorHTMLIC(playerid, 0);
    }
    if(!strcmp(sub, "pos"))
    {
        d = floatstr(a2);
        if(!strcmp(a1, "x"))      AceEditOffIC[playerid][0] += d;
        else if(!strcmp(a1, "y")) AceEditOffIC[playerid][1] += d;
        else if(!strcmp(a1, "z")) AceEditOffIC[playerid][2] += d;
        AplicarEditorAoCessorioIC(playerid);
        return EnviarEditorHTMLIC(playerid, 0);
    }
    if(!strcmp(sub, "rot"))
    {
        d = floatstr(a2);
        if(!strcmp(a1, "rx"))      AceEditOffIC[playerid][3] += d;
        else if(!strcmp(a1, "ry")) AceEditOffIC[playerid][4] += d;
        else if(!strcmp(a1, "rz")) AceEditOffIC[playerid][5] += d;
        AplicarEditorAoCessorioIC(playerid);
        return EnviarEditorHTMLIC(playerid, 0);
    }
    if(!strcmp(sub, "esc"))
    {
        if(!strcmp(a1, "set"))         // preset: MINI / PADRAO / GRANDE
        {
            AceEditOffIC[playerid][6] = floatstr(a2);
        }
        else
        {
            d = floatstr(a2);
            if(!strcmp(a1, "-")) d = -d;
            AceEditOffIC[playerid][6] += d;
        }
        if(AceEditOffIC[playerid][6] < 0.05) AceEditOffIC[playerid][6] = 0.05;
        if(AceEditOffIC[playerid][6] > 5.0)  AceEditOffIC[playerid][6] = 5.0;
        AplicarEditorAoCessorioIC(playerid);
        return EnviarEditorHTMLIC(playerid, 0);
    }
    if(!strcmp(sub, "osso"))
    {
        if(!strcmp(a1, "prev"))
        {
            // volta um no ciclo
            new osso = AceOssoIC[playerid][vaga], achou = 2;
            for(new i = 0; i < sizeof(AceOssosCicloIC); i++)
                if(AceOssosCicloIC[i] == osso)
                {
                    achou = AceOssosCicloIC[(i + sizeof(AceOssosCicloIC) - 1) % sizeof(AceOssosCicloIC)];
                    break;
                }
            AceOssoIC[playerid][vaga] = achou;
        }
        else AceOssoIC[playerid][vaga] = AceProxOssoIC(AceOssoIC[playerid][vaga]);
        AplicarEditorAoCessorioIC(playerid);
        return EnviarEditorHTMLIC(playerid, 0);
    }
    if(!strcmp(sub, "reset"))      // volta pro encaixe padrao da categoria
    {
        new Float:dx, Float:dy, Float:dz;
        AceOffsetPadraoIC(AceModeloIC[playerid][vaga], dx, dy, dz);
        AceEditOffIC[playerid][0] = dx; AceEditOffIC[playerid][1] = dy; AceEditOffIC[playerid][2] = dz;
        AceEditOffIC[playerid][3] = 0.0; AceEditOffIC[playerid][4] = 0.0; AceEditOffIC[playerid][5] = 0.0;
        AceEditOffIC[playerid][6] = 1.0;
        AplicarEditorAoCessorioIC(playerid);
        return EnviarEditorHTMLIC(playerid, 0);
    }
    if(!strcmp(sub, "salvar"))
    {
        SalvarOffsetAcessorioIC(AceModeloIC[playerid][vaga],
            AceEditOffIC[playerid][0], AceEditOffIC[playerid][1], AceEditOffIC[playerid][2],
            AceEditOffIC[playerid][3], AceEditOffIC[playerid][4], AceEditOffIC[playerid][5],
            AceEditOffIC[playerid][6], AceEditOffIC[playerid][6], AceEditOffIC[playerid][6]);
        SalvarAcessoriosIC(playerid);
        new atualizados = AtualizarOffsetTodosIC(AceModeloIC[playerid][vaga]);
        SoltarCameraEditorIC(playerid);
        new msg[160];
        format(msg, sizeof(msg), "| ACESSORIOS | Encaixe do modelo %d SALVO NO SERVIDOR - todo mundo que usar fica igual (%d jogador(es) atualizado(s)).",
            AceModeloIC[playerid][vaga], atualizados);
        SCM(playerid, 0x55FF55FF, msg);
        return EnviarTelaAcessoriosIC(playerid, 0);
    }
    if(!strcmp(sub, "fechar"))
    {
        SoltarCameraEditorIC(playerid);
        return EnviarTelaAcessoriosIC(playerid, 0);
    }
    return EnviarEditorHTMLIC(playerid, 0);
}

stock ProcessarEditorIC(playerid, response, listitem)
{
    new vaga = AceEditVagaIC[playerid];
    if(vaga < 1 || vaga > ACESSORIO_VAGAS) return 1;
    if(!response) return SCM(playerid, 0xFFAA00FF, "| ACESSORIOS | Editor fechado (nada foi salvo se voce nao salvou).");

    switch(listitem)
    {
        case 2:  AceEditOffIC[playerid][0] += ACE_PASSO_POS;
        case 3:  AceEditOffIC[playerid][0] -= ACE_PASSO_POS;
        case 4:  AceEditOffIC[playerid][1] += ACE_PASSO_POS;
        case 5:  AceEditOffIC[playerid][1] -= ACE_PASSO_POS;
        case 6:  AceEditOffIC[playerid][2] += ACE_PASSO_POS;
        case 7:  AceEditOffIC[playerid][2] -= ACE_PASSO_POS;
        case 9:  AceEditOffIC[playerid][3] += ACE_PASSO_ROT;
        case 10: AceEditOffIC[playerid][3] -= ACE_PASSO_ROT;
        case 11: AceEditOffIC[playerid][4] += ACE_PASSO_ROT;
        case 12: AceEditOffIC[playerid][4] -= ACE_PASSO_ROT;
        case 13: AceEditOffIC[playerid][5] += ACE_PASSO_ROT;
        case 14: AceEditOffIC[playerid][5] -= ACE_PASSO_ROT;
        case 16:
        {
            AceEditOffIC[playerid][6] += ACE_PASSO_ESC;
            if(AceEditOffIC[playerid][6] > 5.0) AceEditOffIC[playerid][6] = 5.0;
        }
        case 17:
        {
            AceEditOffIC[playerid][6] -= ACE_PASSO_ESC;
            if(AceEditOffIC[playerid][6] < 0.1) AceEditOffIC[playerid][6] = 0.1;
        }
        case 18:
        {
            AceOssoIC[playerid][vaga] = AceProxOssoIC(AceOssoIC[playerid][vaga]);
            new osso[24], msg[110];
            AceOssoNomeIC(AceOssoIC[playerid][vaga], osso, sizeof(osso));
            format(msg, sizeof(msg), "| ACESSORIOS | Osso da vaga %d agora: %s", vaga, osso);
            SCM(playerid, 0x55FF55FF, msg);
        }
        case 19:
        {
            AceEditOffIC[playerid][0] = 0.0; AceEditOffIC[playerid][1] = 0.0; AceEditOffIC[playerid][2] = 0.0;
            AceEditOffIC[playerid][3] = 0.0; AceEditOffIC[playerid][4] = 0.0; AceEditOffIC[playerid][5] = 0.0;
            AceEditOffIC[playerid][6] = 1.0;
            SCM(playerid, 0xFFAA00FF, "| ACESSORIOS | Valores resetados (ainda nao salvou).");
        }
        case 20:
        {
            SalvarOffsetAcessorioIC(AceModeloIC[playerid][vaga],
                AceEditOffIC[playerid][0], AceEditOffIC[playerid][1], AceEditOffIC[playerid][2],
                AceEditOffIC[playerid][3], AceEditOffIC[playerid][4], AceEditOffIC[playerid][5],
                AceEditOffIC[playerid][6], AceEditOffIC[playerid][6], AceEditOffIC[playerid][6]);
            SalvarAcessoriosIC(playerid);
            AtualizarOffsetTodosIC(AceModeloIC[playerid][vaga]);
            new msg[150];
            format(msg, sizeof(msg), "| ACESSORIOS | Encaixe do modelo %d salvo no servidor (todos usam igual).", AceModeloIC[playerid][vaga]);
            SCM(playerid, 0x55FF55FF, msg);
            return EnviarTelaAcessoriosIC(playerid, 0);
        }
        case 21: return EnviarTelaAcessoriosIC(playerid, 0);
    }

    AplicarEditorAoCessorioIC(playerid);
    return MostrarEditorIC(playerid);
}

// --------------------------------------------------------------- respostas
stock ProcessarBCUIIC(playerid, response, inputtext[])
{
    if(!VerificarLogin[playerid]) return 1;

    strmid(AceDiagIC[playerid], inputtext, 0, 79, 80);

    if(!strcmp(inputtext, "sem_pagina|", true) || !strcmp(inputtext, "sem_bcAbrir|", true)
       || !strcmp(inputtext, "sem_tela|", true))
    {
        SCM(playerid, 0xFF3333FF, "| ACESSORIOS | O app nao tem a tela de acessorios (index.html antigo).");
        SCM(playerid, 0xFFAA00FF, "| ACESSORIOS | Abrindo a lista nativa. Atualize o APK pra usar a tela.");
        return EnviarListaAcessoriosIC(playerid, 0);
    }
    if(!response) return 1;

    new acao[24], valor[96], sep;
    sep = strfind(inputtext, "|");
    if(sep < 0) { format(acao, sizeof(acao), "%s", inputtext); valor[0] = EOS; }
    else
    {
        strmid(acao, inputtext, 0, sep, sizeof(acao));
        strmid(valor, inputtext, sep + 1, strlen(inputtext), sizeof(valor));
    }

    if(!strcmp(acao, "fechar")) return 1;

    // ---- equipar / tirar ----
    if(!strcmp(acao, "acessorios") || !strcmp(acao, "remover"))
    {
        new sep2 = strfind(valor, "|");
        new codigo = strval(valor);
        if(codigo < 1 || codigo > 19999)
            return SCM(playerid, 0xFF3333FF, "| ACESSORIOS | Modelo invalido.");

        if(!strcmp(acao, "remover"))
        {
            new vaga = VagaDoModeloIC(playerid, codigo);
            if(sep2 >= 0) { new v = strval(valor[sep2 + 1]); if(v >= 1 && v <= ACESSORIO_VAGAS) vaga = v; }
            if(vaga > 0) RemoverVagaIC(playerid, vaga);
            SCM(playerid, 0xFFAA00FF, "| ACESSORIOS | Acessorio removido.");
        }
        else
        {
            new vaga = 0;
            if(sep2 >= 0) { new v = strval(valor[sep2 + 1]); if(v >= 1 && v <= ACESSORIO_VAGAS) vaga = v; }
            new res;
            if(vaga > 0)
            {
                res = AplicarAcessorioIC(playerid, vaga, codigo) ? vaga : 0;
            }
            else
            {
                res = EquiparAcessorioIC(playerid, codigo);
                if(res == -1)
                {
                    new msg[130];
                    format(msg, sizeof(msg), "| ACESSORIOS | Todas as %d vagas estao ocupadas. Tire uma pra usar esse.", ACESSORIO_VAGAS);
                    SCM(playerid, 0xFF3333FF, msg);
                    return EnviarTelaAcessoriosIC(playerid, 0);
                }
                if(res > 0) vaga = res;
            }
            if(res <= 0)
            {
                if(vaga > 10)
                {
                    new m2[160];
                    format(m2, sizeof(m2), "| ACESSORIOS | A vaga %d nao pegou. Alguns clientes limitam em 10 vagas - tente uma vaga de 1 a 10.", vaga);
                    SCM(playerid, 0xFF3333FF, m2);
                }
                else SCM(playerid, 0xFF3333FF, "| ACESSORIOS | Esse modelo nao pode ser usado como acessorio.");
                return EnviarTelaAcessoriosIC(playerid, 0);
            }
            new msg[120];
            format(msg, sizeof(msg), "| ACESSORIOS | Modelo %d equipado na vaga %d (%d/%d).", codigo, vaga, ContarAcessoriosIC(playerid), ACESSORIO_VAGAS);
            SCM(playerid, 0x55FF55FF, msg);
        }
        SalvarAcessoriosIC(playerid);
        return EnviarTelaAcessoriosIC(playerid, 0);
    }

    // ---- acoes por vaga ----
    if(!strcmp(acao, "acevaga"))
    {
        new sep2 = strfind(valor, "|");
        new vaga = strval(valor);
        new sub[24];
        sub[0] = EOS;
        if(sep2 >= 0) strmid(sub, valor, sep2 + 1, strlen(valor), sizeof(sub));
        if(vaga < 1 || vaga > ACESSORIO_VAGAS) return EnviarTelaAcessoriosIC(playerid, 0);
        if(!strcmp(sub, "tirar"))
        {
            RemoverVagaIC(playerid, vaga);
            SalvarAcessoriosIC(playerid);
            new msg[90];
            format(msg, sizeof(msg), "| ACESSORIOS | Vaga %d limpa.", vaga);
            SCM(playerid, 0xFFAA00FF, msg);
            return EnviarTelaAcessoriosIC(playerid, 0);
        }
        if(!strcmp(sub, "osso"))
        {
            AceOssoIC[playerid][vaga] = AceProxOssoIC(AceOssoIC[playerid][vaga]);
            if(AceModeloIC[playerid][vaga] > 0) AplicarAcessorioIC(playerid, vaga, AceModeloIC[playerid][vaga]);
            SalvarAcessoriosIC(playerid);
            return EnviarTelaAcessoriosIC(playerid, 0);
        }
        // padrao: editar
        if(AceModeloIC[playerid][vaga] <= 0)
        {
            new msg[100];
            format(msg, sizeof(msg), "| ACESSORIOS | A vaga %d esta vazia.", vaga);
            return SCM(playerid, 0xFF3333FF, msg);
        }
        return AbrirEditorAcessorioIC(playerid, vaga);
    }

    if(!strcmp(acao, "aceosso"))
    {
        new vaga = strval(valor);
        if(vaga < 1 || vaga > ACESSORIO_VAGAS || AceModeloIC[playerid][vaga] <= 0)
            return EnviarTelaAcessoriosIC(playerid, 0);
        AceOssoIC[playerid][vaga] = AceProxOssoIC(AceOssoIC[playerid][vaga]);
        AplicarAcessorioIC(playerid, vaga, AceModeloIC[playerid][vaga]);
        SalvarAcessoriosIC(playerid);
        new osso[24], msg[110];
        AceOssoNomeIC(AceOssoIC[playerid][vaga], osso, sizeof(osso));
        format(msg, sizeof(msg), "| ACESSORIOS | Vaga %d agora fica no osso: %s", vaga, osso);
        SCM(playerid, 0x55FF55FF, msg);
        return EnviarTelaAcessoriosIC(playerid, 0);
    }

    if(!strcmp(acao, "acetirartudo"))
    {
        LimparTodosAcessoriosIC(playerid);
        SalvarAcessoriosIC(playerid);
        SCM(playerid, 0xFFAA00FF, "| ACESSORIOS | Todos os acessorios removidos.");
        return EnviarTelaAcessoriosIC(playerid, 0);
    }

    if(!strcmp(acao, "acelistar") || !strcmp(acao, "listar")) return EnviarListaAcessoriosIC(playerid, 0);

    if(!strcmp(acao, "celular"))
    {
        if(!strcmp(valor, "acessorios")) return EnviarTelaAcessoriosIC(playerid, 1);
        if(!strcmp(valor, "inventario")) return MostrarInventarioIC(playerid);
        if(!strcmp(valor, "danca"))
        {
            PrepararDancaIC(playerid);
            return EnviarTelaDancaIC(playerid, 1);
        }
        SCM(playerid, 0xFFAA00FF, "| APK | Esse app ainda nao esta ligado no servidor.");
        return EnviarTelaCelularIC(playerid);
    }

    // ---- danca (HUD do APK) ----
    if(!strcmp(acao, "danca") || !strcmp(acao, "paradanca") || !strcmp(acao, "dancaloop")
       || !strcmp(acao, "proxdanca") || !strcmp(acao, "antdanca")
       || !strcmp(acao, "dancalistar") || !strcmp(acao, "dancadiag") || !strcmp(acao, "dancalib"))
    {
        ProcessarDancaAcaoIC(playerid, acao, valor);
        if(!strcmp(acao, "dancalistar") || !strcmp(acao, "dancadiag")) return 1;
        return EnviarTelaDancaIC(playerid, 0);
    }
    return 1;
}

// --------------------------------------------------------------- loja de roupas
stock bool:RoupaPertoIC(playerid)
{
    if(!VerificarLogin[playerid] || IsPlayerInAnyVehicle(playerid)) return false;
    new t = FixaJogadorIC[playerid];
    if(t >= 0 && t < sizeof FixaIC && FixaNoInteriorIC(playerid) && FixaIC[t][FTipo] == 1)
        return bool:(IsPlayerInRangeOfPoint(playerid, 12.0, TipoFixoIC[FixaIC[t][FTipo]][FixX], TipoFixoIC[FixaIC[t][FTipo]][FixY], TipoFixoIC[FixaIC[t][FTipo]][FixZ]));
    for(new i=0; i<MAX_PORTAS_IC; i++)
        if(PortaExiste[i] && strfind(PortaNomeIC[i],"roup",true)!=-1 && GetPlayerVirtualWorld(playerid)==MUNDO_PORTAS_IC+i && IsPlayerInRangeOfPoint(playerid,8.0,TipoFixoIC[1][FixX],TipoFixoIC[1][FixY],TipoFixoIC[1][FixZ])) return true;
    return false;
}
stock AbrirLojaRoupasIC(playerid)
{
    if(!IsPlayerConnected(playerid) || !RoupaPertoIC(playerid)) return 1;
    RoupaPreviewIC[playerid]=false;
    return MostrarCategoriasRoupasIC(playerid);
}
stock MostrarCategoriasRoupasIC(playerid)
{
    if(!RoupaPertoIC(playerid)) return SCM(playerid,-1,"| ROUPAS | Va ate uma loja de roupas.");
    new corpo[320]; corpo[0]=EOS;
    for(new i=0;i<ROUPAS_CATEGORIAS;i++) { strcat(corpo,RoupaCategoriaNomeIC[i],sizeof corpo); if(i<ROUPAS_CATEGORIAS-1) strcat(corpo,"\n",sizeof corpo); }
    return ShowPlayerDialog(playerid,D_ROUPAS_MENU_IC,DIALOG_STYLE_LIST,"LOJA DE ROUPAS",corpo,"Abrir","Fechar");
}
stock RoupaModeloCategoriaIC(categoria,item)
{
    if(categoria<0 || categoria>=ROUPAS_CATEGORIAS || item<0) return 0;
    if(categoria>=0 && categoria<6) return (item<3) ? RoupaSkinIC[categoria][item] : 0;
    new achou=-1, total=0, nome[64];
    for(new i=0;i<MAX_ACE_CAT_IC;i++) {
        AceNomeIC(i,nome,sizeof nome);
        new ehbone=(strfind(nome,"Bone",true)!=-1 || strfind(nome,"Chapeu",true)!=-1 || strfind(nome,"Boina",true)!=-1 || strfind(nome,"Gorro",true)!=-1 || strfind(nome,"Tiara",true)!=-1 || strfind(nome,"Coroa",true)!=-1 || strfind(nome,"Capacete",true)!=-1 || strfind(nome,"Bandana",true)!=-1);
        if((categoria==4 && !ehbone) || (categoria==5 && ehbone)) continue;
        if(total++==item) { achou=AceCodIC[i]; break; }
    }
    return achou;
}
stock RoupaPrecoCategoriaIC(categoria,item)
{
    if(categoria>=0 && categoria<6 && item>=0 && item<3) return RoupaPrecoSkinIC[categoria][item];
    return 0;
}
stock MostrarItensRoupasIC(playerid,categoria)
{
    if(!RoupaPertoIC(playerid)) return SCM(playerid,-1,"| ROUPAS | Voce se afastou da loja.");
    new corpo[900],linha[128],nome[64],modelo,preco,ehskin=(categoria>=0 && categoria<6); corpo[0]=EOS;
    new limite=ehskin ? 3 : 0, mostrados=0;
    for(new i=0;i<limite;i++) {
        modelo=RoupaModeloCategoriaIC(categoria,i); if(modelo<=0) continue;
        if(ehskin) format(nome,sizeof nome,"%s",RoupaNomeSkinIC[categoria][i]);
        preco=RoupaPrecoCategoriaIC(categoria,i);
        format(linha,sizeof linha,"%s - R$ %d%s\n",nome,preco,RoupaItemCompradoIC(playerid,modelo,ehskin)?" (comprada)":""); strcat(corpo,linha,sizeof corpo); mostrados++;
    }
    if(!mostrados) return SCM(playerid,-1,"| ROUPAS | Nenhuma peca disponivel nesta categoria.");
    RoupaCategoriaIC[playerid]=categoria;
    return ShowPlayerDialog(playerid,D_ROUPAS_ITENS_IC,DIALOG_STYLE_LIST,RoupaCategoriaNomeIC[categoria],corpo,"Ver","Voltar");
}
stock RoupaItemCompradoIC(playerid,modelo,ehskin)
{
    new conta[80],chave[32]; format(conta,sizeof conta,PASTA_CONTAS,PlayerName(playerid));
    if(!DOF2_FileExists(conta)) return false;
    format(chave,sizeof chave,ehskin ? "RoupaSkin%d" : "RoupaAce%d",modelo);
    return DOF2_IsSet(conta,chave) && DOF2_GetInt(conta,chave)==1;
}
stock SalvarRoupaIC(playerid)
{
    new conta[80]; format(conta,sizeof conta,PASTA_CONTAS,PlayerName(playerid));
    if(!DOF2_FileExists(conta)) return 0;
    DOF2_SetInt(conta,"RoupaSkinEquipada",RoupaSkinEquipadaIC[playerid]);
    DOF2_SaveFile(); return 1;
}
stock CarregarRoupaIC(playerid)
{
    RoupaSkinEquipadaIC[playerid]=-1;
    format(arquivo,sizeof arquivo,PASTA_CONTAS,PlayerName(playerid));
    if(DOF2_FileExists(arquivo) && DOF2_IsSet(arquivo,"RoupaSkinEquipada")) {
        new skin=DOF2_GetInt(arquivo,"RoupaSkinEquipada");
        if(skin>=0 && skin<312) RoupaSkinEquipadaIC[playerid]=skin;
    }
    return 1;
}
stock ProcessarRoupasDialogIC(playerid,dialogid,response,listitem)
{
    if(!response) {
        if(dialogid==D_ROUPAS_ITENS_IC) return MostrarCategoriasRoupasIC(playerid);
        if(dialogid==D_ROUPAS_ACAO_IC && RoupaPreviewIC[playerid]) {
            if(RoupaCategoriaIC[playerid] >= 0 && RoupaCategoriaIC[playerid] < 6) SetPlayerSkin(playerid,SkinAtual(playerid));
            else if(RoupaPreviewAceVagaIC[playerid] > 0) {
                if(RoupaPreviewAceModeloIC[playerid] > 0) { AceOssoIC[playerid][RoupaPreviewAceVagaIC[playerid]]=RoupaPreviewAceOssoIC[playerid]; AplicarAcessorioIC(playerid,RoupaPreviewAceVagaIC[playerid],RoupaPreviewAceModeloIC[playerid]); }
                else RemoverVagaIC(playerid,RoupaPreviewAceVagaIC[playerid]);
            }
            RoupaPreviewIC[playerid]=false;
        }
        return 1;
    }
    if(!RoupaPertoIC(playerid)) return SCM(playerid,-1,"| ROUPAS | Compra cancelada: voce se afastou da loja.");
    if(dialogid==D_ROUPAS_MENU_IC) return MostrarItensRoupasIC(playerid,listitem);
    if(dialogid==D_ROUPAS_ITENS_IC) {
        RoupaItemIC[playerid]=listitem; RoupaModeloIC[playerid]=RoupaModeloCategoriaIC(RoupaCategoriaIC[playerid],listitem);
        if(RoupaModeloIC[playerid]<=0) return MostrarItensRoupasIC(playerid,RoupaCategoriaIC[playerid]);
        new nome[64],msg[180],preco=RoupaPrecoCategoriaIC(RoupaCategoriaIC[playerid],listitem);
        format(nome,sizeof nome,"%s",RoupaNomeSkinIC[RoupaCategoriaIC[playerid]][listitem]);
        format(msg,sizeof msg,"%s\nModelo GTA/SAMP: %d\nPreco: R$ %d\n\nExperimentar\nComprar / equipar\nCancelar",nome,RoupaModeloIC[playerid],preco);
        format(RoupaNomeItemIC[playerid],sizeof RoupaNomeItemIC[],"%s",nome);
        return ShowPlayerDialog(playerid,D_ROUPAS_ACAO_IC,DIALOG_STYLE_LIST,"LOJA DE ROUPAS",msg,"Escolher","Voltar");
    }
    if(dialogid==D_ROUPAS_ACAO_IC) {
        new cat=RoupaCategoriaIC[playerid], item=RoupaItemIC[playerid], modelo=RoupaModeloIC[playerid], ehskin=(cat>=0 && cat<6), preco=RoupaPrecoCategoriaIC(cat,item), conta[80],chave[32];
        if(listitem==0) {
            if(ehskin) SetPlayerSkin(playerid,modelo);
            else {
                new vaga=VagaDoModeloIC(playerid,modelo); if(vaga<=0) vaga=PrimeiraVagaLivreIC(playerid);
                if(vaga<=0) return SCM(playerid,-1,"| ROUPAS | Nao ha vaga livre para experimentar este acessorio.");
                RoupaPreviewAceVagaIC[playerid]=vaga; RoupaPreviewAceModeloIC[playerid]=AceModeloIC[playerid][vaga]; RoupaPreviewAceOssoIC[playerid]=AceOssoIC[playerid][vaga];
                EquiparAcessorioIC(playerid,modelo);
            }
            RoupaPreviewIC[playerid]=true; return 1;
        }
        if(listitem==1) {
            format(conta,sizeof conta,PASTA_CONTAS,PlayerName(playerid)); format(chave,sizeof chave,ehskin ? "RoupaSkin%d" : "RoupaAce%d",modelo);
            if(!RoupaItemCompradoIC(playerid,modelo,ehskin)) {
                if(GetPlayerMoney(playerid)<preco) return SCM(playerid,-1,"| ROUPAS | Dinheiro insuficiente.");
                GivePlayerMoney(playerid,-preco); DOF2_SetInt(conta,chave,1); DOF2_SaveFile();
            }
            if(ehskin) { RoupaSkinEquipadaIC[playerid]=modelo; SetPlayerSkin(playerid,modelo); SalvarRoupaIC(playerid); }
            else { EquiparAcessorioIC(playerid,modelo); SalvarAcessoriosIC(playerid); }
            RoupaPreviewIC[playerid]=false;
            return SCM(playerid,-1,"| ROUPAS | Compra/equipagem concluida e salva na conta.");
        }
        if(RoupaPreviewIC[playerid]) { SetPlayerSkin(playerid,SkinAtual(playerid)); RoupaPreviewIC[playerid]=false; }
        return MostrarItensRoupasIC(playerid,cat);
    }
    return 1;
}

// --------------------------------------------------------------- persistencia
stock CarregarAcessoriosIC(playerid)
{
    for(new v = 1; v <= ACESSORIO_VAGAS; v++) { AceModeloIC[playerid][v] = 0; AceOssoIC[playerid][v] = 0; }
    format(arquivo, sizeof(arquivo), PASTA_CONTAS, PlayerName(playerid));
    if(!DOF2_FileExists(arquivo)) return 0;
    new chave[24];
    for(new v = 1; v <= ACESSORIO_VAGAS; v++)
    {
        format(chave, sizeof(chave), "Acessorio%d", v);
        if(DOF2_IsSet(arquivo, chave))
        {
            new modelo = DOF2_GetInt(arquivo, chave);
            if(modelo > 0 && modelo < 20000) AceModeloIC[playerid][v] = modelo;
        }
        format(chave, sizeof(chave), "AcessorioOsso%d", v);
        if(DOF2_IsSet(arquivo, chave))
        {
            new osso = DOF2_GetInt(arquivo, chave);
            if(osso >= 1 && osso <= 18) AceOssoIC[playerid][v] = osso;
        }
    }
    return 1;
}

stock SalvarAcessoriosIC(playerid)
{
    format(arquivo, sizeof(arquivo), PASTA_CONTAS, PlayerName(playerid));
    if(!DOF2_FileExists(arquivo)) return 0;
    new chave[24];
    for(new v = 1; v <= ACESSORIO_VAGAS; v++)
    {
        format(chave, sizeof(chave), "Acessorio%d", v);
        DOF2_SetInt(arquivo, chave, AceModeloIC[playerid][v]);
        format(chave, sizeof(chave), "AcessorioOsso%d", v);
        DOF2_SetInt(arquivo, chave, AceOssoIC[playerid][v]);
    }
    DOF2_SaveFile();
    return 1;
}

stock AplicarAcessoriosSalvosIC(playerid)
{
    for(new v = 1; v <= ACESSORIO_VAGAS; v++)
        if(AceModeloIC[playerid][v] > 0) AplicarAcessorioIC(playerid, v, AceModeloIC[playerid][v]);
    return 1;
}

// --------------------------------------------------------------- offsets
stock bool:CarregarOffsetAcessorioIC(modelo, &Float:x, &Float:y, &Float:z, &Float:rx, &Float:ry, &Float:rz, &Float:sx, &Float:sy, &Float:sz)
{
    new arq[64];
    format(arq, sizeof(arq), "Acessorios/%d.ini", modelo);
    if(!DOF2_FileExists(arq)) return false;
    x = DOF2_GetFloat(arq, "X");   y = DOF2_GetFloat(arq, "Y");   z = DOF2_GetFloat(arq, "Z");
    rx = DOF2_GetFloat(arq, "RX"); ry = DOF2_GetFloat(arq, "RY"); rz = DOF2_GetFloat(arq, "RZ");
    sx = DOF2_GetFloat(arq, "SX"); sy = DOF2_GetFloat(arq, "SY"); sz = DOF2_GetFloat(arq, "SZ");
    if(sx <= 0.0) sx = 1.0;
    if(sy <= 0.0) sy = 1.0;
    if(sz <= 0.0) sz = 1.0;
    return true;
}

// Reaplica o encaixe (agora novo) em TODOS os jogadores online que estao
// usando esse modelo - o encaixe e global, por modelo.
stock AtualizarOffsetTodosIC(modelo)
{
    new n = 0;
    for(new i = 0; i < MAX_PLAYERS; i++)
    {
        if(!IsPlayerConnected(i)) continue;
        for(new v = 1; v <= ACESSORIO_VAGAS; v++)
        {
            if(AceModeloIC[i][v] != modelo) continue;
            if(IsPlayerAttachedObjectSlotUsed(i, v - 1)) RemovePlayerAttachedObject(i, v - 1);
            AplicarAcessorioIC(i, v, modelo);
            n++;
        }
    }
    return n;
}

stock SalvarOffsetAcessorioIC(modelo, Float:x, Float:y, Float:z, Float:rx, Float:ry, Float:rz, Float:sx, Float:sy, Float:sz)
{
    new arq[64];
    format(arq, sizeof(arq), "Acessorios/%d.ini", modelo);
    if(!DOF2_FileExists(arq)) DOF2_CreateFile(arq);
    DOF2_SetFloat(arq, "X", x);   DOF2_SetFloat(arq, "Y", y);   DOF2_SetFloat(arq, "Z", z);
    DOF2_SetFloat(arq, "RX", rx); DOF2_SetFloat(arq, "RY", ry); DOF2_SetFloat(arq, "RZ", rz);
    DOF2_SetFloat(arq, "SX", sx); DOF2_SetFloat(arq, "SY", sy); DOF2_SetFloat(arq, "SZ", sz);
    DOF2_SaveFile();
    return 1;
}

// --------------------------------------------------------------- comandos
CMD:acessorios(playerid, params[])
{
    #pragma unused params
    if(!VerificarLogin[playerid]) return 1;
    EnviarTelaAcessoriosIC(playerid, 1);
    new msg[130];
    format(msg, sizeof(msg), "| ACESSORIOS | %d/%d vagas em uso. Toque num item e em PEGAR. Use /acevagas pra ver as vagas.",
        ContarAcessoriosIC(playerid), ACESSORIO_VAGAS);
    SCM(playerid, 0xFFAA00FF, msg);
    return 1;
}

CMD:celular(playerid, params[])
{
    #pragma unused params
    if(!VerificarLogin[playerid]) return 1;
    EnviarTelaCelularIC(playerid);
    return 1;
}

// lista as 13 vagas no chat
CMD:acevagas(playerid, params[])
{
    #pragma unused params
    if(!VerificarLogin[playerid]) return 1;
    new msg[120], osso[24], nome[40];
    format(msg, sizeof(msg), "| ACESSORIOS | %d/%d vagas ocupadas:", ContarAcessoriosIC(playerid), ACESSORIO_VAGAS);
    SCM(playerid, 0xFFAA00FF, msg);
    for(new v = 1; v <= ACESSORIO_VAGAS; v++)
    {
        if(AceModeloIC[playerid][v] <= 0)
        {
            format(msg, sizeof(msg), "  vaga %d: (livre)", v);
            SCM(playerid, 0x8B93A9FF, msg);
            continue;
        }
        AceOssoNomeIC(AceOssoIC[playerid][v], osso, sizeof(osso));
        AceNomeModeloIC(AceModeloIC[playerid][v], nome, sizeof(nome));
        format(msg, sizeof(msg), "  vaga %d: %s (modelo %d) - osso %s", v, nome, AceModeloIC[playerid][v], osso);
        SCM(playerid, 0x55FF55FF, msg);
    }
    SCM(playerid, 0x8B93A9FF, "| ACESSORIOS | /aceeditar [vaga]  |  /aceosso [vaga]  |  /acessoriotirar [vaga]");
    return 1;
}

// nome (ou codigo) do modelo, so pra mostrar no chat
stock AceNomeModeloIC(modelo, dest[], tam)
{
    for(new i = 0; i < MAX_ACE_CAT_IC; i++)
        if(AceCodIC[i] == modelo)
        {
            AceNomeIC(i, dest, tam);
            return 1;
        }
    format(dest, tam, "modelo %d", modelo);
    return 0;
}

// /acessoriotirar          -> tira todos
// /acessoriotirar 2        -> tira a vaga 2
CMD:acessoriotirar(playerid, params[])
{
    if(!VerificarLogin[playerid]) return 1;
    new vaga = 0;
    if(!isnull(params)) vaga = strval(params);
    if(vaga >= 1 && vaga <= ACESSORIO_VAGAS)
    {
        RemoverVagaIC(playerid, vaga);
        new msg[90];
        format(msg, sizeof(msg), "| ACESSORIOS | Vaga %d limpa.", vaga);
        SCM(playerid, 0x55FF55FF, msg);
    }
    else
    {
        LimparTodosAcessoriosIC(playerid);
        SCM(playerid, 0x55FF55FF, "| ACESSORIOS | Todos os acessorios foram removidos.");
    }
    SalvarAcessoriosIC(playerid);
    return 1;
}

// /aceeditar [vaga] -> abre o editor de encaixe
CMD:aceeditar(playerid, params[])
{
    if(!VerificarLogin[playerid]) return 1;
    new vaga = 0;
    if(!isnull(params)) vaga = strval(params);
    return AbrirEditorAcessorioIC(playerid, vaga);
}

// /aceosso [vaga] -> troca o osso da vaga
CMD:aceosso(playerid, params[])
{
    if(!VerificarLogin[playerid]) return 1;
    new vaga = 0;
    if(!isnull(params)) vaga = strval(params);
    if(vaga < 1 || vaga > ACESSORIO_VAGAS)
    {
        for(new v = 1; v <= ACESSORIO_VAGAS; v++) if(AceModeloIC[playerid][v] > 0) { vaga = v; break; }
    }
    if(vaga < 1 || AceModeloIC[playerid][vaga] <= 0)
        return SCM(playerid, 0xFF3333FF, "| ACESSORIOS | Nenhum acessorio nessa vaga.");
    AceOssoIC[playerid][vaga] = AceProxOssoIC(AceOssoIC[playerid][vaga]);
    AplicarAcessorioIC(playerid, vaga, AceModeloIC[playerid][vaga]);
    SalvarAcessoriosIC(playerid);
    new osso[24], msg[110];
    AceOssoNomeIC(AceOssoIC[playerid][vaga], osso, sizeof(osso));
    format(msg, sizeof(msg), "| ACESSORIOS | Vaga %d agora no osso: %s", vaga, osso);
    SCM(playerid, 0x55FF55FF, msg);
    return 1;
}

// atalho antigo
CMD:acessorioajuste(playerid, params[])
{
    if(!VerificarLogin[playerid]) return 1;
    new vaga = 0;
    if(!isnull(params)) vaga = strval(params);
    return AbrirEditorAcessorioIC(playerid, vaga);
}

// /acessorio 3214        -> equipa na primeira vaga livre
// /acessorio 3214 5      -> equipa na vaga 5
CMD:acessorio(playerid, params[])
{
    if(!VerificarLogin[playerid]) return 1;
    new modelo, vaga;
    if(sscanf(params, "dD(0)", modelo, vaga))
        return SCM(playerid, 0xFFAA00FF, "| ACESSORIOS | Uso: /acessorio [modelo] [vaga 1-13]  ex: /acessorio 3214 5");
    if(modelo < 1 || modelo > 19999) return SCM(playerid, 0xFF3333FF, "| ACESSORIOS | Modelo invalido (1 a 19999).");
    if(vaga < 1 || vaga > ACESSORIO_VAGAS)
    {
        vaga = EquiparAcessorioIC(playerid, modelo);
        if(vaga == -1) return SCM(playerid, 0xFF3333FF, "| ACESSORIOS | As 13 vagas estao cheias.");
        if(vaga <= 0) return SCM(playerid, 0xFF3333FF, "| ACESSORIOS | Esse modelo nao pode ser anexado.");
    }
    else if(!AplicarAcessorioIC(playerid, vaga, modelo))
    {
        if(vaga > 10)
            return SCM(playerid, 0xFF3333FF, "| ACESSORIOS | A vaga nao pegou - alguns clientes limitam em 10 vagas.");
        return SCM(playerid, 0xFF3333FF, "| ACESSORIOS | Esse modelo nao pode ser anexado nessa vaga.");
    }
    SalvarAcessoriosIC(playerid);
    new msg[130];
    format(msg, sizeof(msg), "| ACESSORIOS | Modelo %d na vaga %d (%d/%d). Ajuste: /aceeditar %d", modelo, vaga, ContarAcessoriosIC(playerid), ACESSORIO_VAGAS, vaga);
    SCM(playerid, 0x55FF55FF, msg);
    return 1;
}

// /acereset <modelo> -> apaga o encaixe salvo e volta pro padrao da categoria
CMD:acereset(playerid, params[])
{
    if(!VerificarLogin[playerid]) return 1;
    new modelo;
    if(isnull(params))
    {
        new vaga = AceEditVagaIC[playerid];
        if(vaga < 1 || vaga > ACESSORIO_VAGAS || AceModeloIC[playerid][vaga] <= 0)
            return SCM(playerid, 0xFFAA00FF, "| ACESSORIOS | Uso: /acereset [modelo]  (ou abra o editor de uma vaga)");
        modelo = AceModeloIC[playerid][vaga];
    }
    else modelo = strval(params);
    if(modelo <= 0) return SCM(playerid, 0xFF3333FF, "| ACESSORIOS | Modelo invalido.");

    new arq[64];
    format(arq, sizeof(arq), "Acessorios/%d.ini", modelo);
    if(DOF2_FileExists(arq)) { DOF2_RemoveFile(arq); }
    AtualizarOffsetTodosIC(modelo);
    new msg[130];
    format(msg, sizeof(msg), "| ACESSORIOS | Encaixe do modelo %d apagado - voltou pro padrao da categoria.", modelo);
    SCM(playerid, 0x55FF55FF, msg);
    return 1;
}

// /acesync -> forca reaplicar todos os acessorios (se algum "soltar" do corpo)
CMD:acesync(playerid, params[])
{
    #pragma unused params
    if(!VerificarLogin[playerid]) return 1;
    new n = 0;
    for(new v = 1; v <= ACESSORIO_VAGAS; v++)
        if(AceModeloIC[playerid][v] > 0 && ReaplicarAcessorioIC(playerid, v)) n++;
    new msg[110];
    format(msg, sizeof(msg), "| ACESSORIOS | %d acessorio(s) reencaixado(s).", n);
    SCM(playerid, 0x55FF55FF, msg);
    return 1;
}

CMD:acsdiag(playerid, params[])
{
    #pragma unused params
    if(!VerificarLogin[playerid]) return 1;
    new msg[130];
    format(msg, sizeof(msg), "| DIAG | ultima resposta do APK: %s", (AceDiagIC[playerid][0] == EOS ? "(nenhuma)" : AceDiagIC[playerid]));
    SCM(playerid, 0xFFAA00FF, msg);
    format(msg, sizeof(msg), "| DIAG | vagas %d/%d | anexos suportados pelo cliente: testando 1..13", ContarAcessoriosIC(playerid), ACESSORIO_VAGAS);
    SCM(playerid, 0xFFAA00FF, msg);
    return 1;
}

public OnPlayerEditAttachedObject(playerid, response, index, modelid, boneid,
    Float:fOffsetX, Float:fOffsetY, Float:fOffsetZ,
    Float:fRotX, Float:fRotY, Float:fRotZ,
    Float:fScaleX, Float:fScaleY, Float:fScaleZ)
{
    if(!VerificarLogin[playerid]) return 1;
    if(!response) return SCM(playerid, 0xFF3333FF, "| ACESSORIOS | Ajuste cancelado, nada foi salvo.");

    SalvarOffsetAcessorioIC(modelid, fOffsetX, fOffsetY, fOffsetZ, fRotX, fRotY, fRotZ, fScaleX, fScaleY, fScaleZ);
    AtualizarOffsetTodosIC(modelid);
    new msg[130];
    format(msg, sizeof(msg), "| ACESSORIOS | Encaixe do modelo %d salvo no servidor (editor 3D nativo).", modelid);
    SCM(playerid, 0x55FF55FF, msg);
    EnviarTelaAcessoriosIC(playerid, 0);
    return 1;
}

//==============================================================================
//  CATALOGO NATIVO (lista) - funciona em qualquer cliente, mesmo quando o
//  APK carrega um index.html antigo e a tela HTML nao abre.
//  /acelista [pagina]  ou automatico quando o APK responde sem_pagina
//==============================================================================


stock EnviarListaAcessoriosIC(playerid, pagina)
{
    new total = MAX_ACE_CAT_IC;
    new maxpag = (total + ACE_POR_PAGINA - 1) / ACE_POR_PAGINA;
    if(pagina < 0) pagina = 0;
    if(pagina >= maxpag) pagina = maxpag - 1;
    PaginaAceIC[playerid] = pagina;

    new ini = pagina * ACE_POR_PAGINA;
    new fim = ini + ACE_POR_PAGINA;
    if(fim > total) fim = total;

    new corpo[4096], linha[96], cab[160];
    format(cab, sizeof(cab), "ACESSORIOS  -  pagina %d de %d  (%d itens)\n\n", pagina + 1, maxpag, total);
    strcat(corpo, cab, sizeof(corpo));

    new nome[41];
    for(new i = ini; i < fim; i++)
    {
        new marca[8];
        new vaga = VagaDoModeloIC(playerid, AceCodIC[i]);
        if(vaga > 0) format(marca, sizeof(marca), "[%d]", vaga);
        else marca[0] = EOS;
        AceNomeIC(i, nome, sizeof(nome));
        format(linha, sizeof(linha), "%s%s  (%s)  #%d\n",
            marca, nome, AceRarNomeIC[AceRarIC[i]], AceCodIC[i]);
        strcat(corpo, linha, sizeof(corpo));
    }
    if(fim < total) strcat(corpo, "\n>> PROXIMA PAGINA (toque aqui)\n", sizeof(corpo));
    strcat(corpo, "<< ANTERIOR / tirar tudo / fechar\n", sizeof(corpo));

    ShowPlayerDialog(playerid, D_ACE_LISTA_IC, DIALOG_STYLE_LIST, "IMPERIO CITY - ACESSORIOS", corpo, "Equipar", "Fechar");
    return 1;
}

stock ProcessarListaAcessoriosIC(playerid, response, listitem)
{
    if(!VerificarLogin[playerid]) return 1;
    if(!response) return 1;

    new ini = PaginaAceIC[playerid] * ACE_POR_PAGINA;
    new fim = ini + ACE_POR_PAGINA;
    if(fim > MAX_ACE_CAT_IC) fim = MAX_ACE_CAT_IC;
    new qtd = fim - ini;
    new temProx = (fim < MAX_ACE_CAT_IC);

    // ultimos dois itens da lista sao os controles
    new posProx = qtd;      // "PROXIMA" (so existe se temProx)
    new posAnt  = temProx ? qtd + 1 : qtd;

    if(listitem == posProx && temProx) return EnviarListaAcessoriosIC(playerid, PaginaAceIC[playerid] + 1);
    if(listitem == posAnt)
    {
        // ANTERIOR (pagina > 0) senao tira tudo
        if(PaginaAceIC[playerid] > 0) return EnviarListaAcessoriosIC(playerid, PaginaAceIC[playerid] - 1);
        for(new v = 1; v <= ACESSORIO_VAGAS; v++) AplicarAcessorioIC(playerid, v, 0);
        SalvarAcessoriosIC(playerid);
        SCM(playerid, 0x55FF55FF, "| ACESSORIOS | Todos os acessorios foram removidos.");
        return EnviarListaAcessoriosIC(playerid, 0);
    }
    if(listitem < 0 || listitem >= qtd) return 1;

    new i = ini + listitem;
    new vaga = AceVagaIC[i];
    if(AceModeloIC[playerid][vaga] == AceCodIC[i])
    {
        AplicarAcessorioIC(playerid, vaga, 0);
        SCM(playerid, 0xFFAA00FF, "| ACESSORIOS | Acessorio removido.");
    }
    else if(AplicarAcessorioIC(playerid, vaga, AceCodIC[i]))
    {
        new msg[120], nome[41];
        AceNomeIC(i, nome, sizeof(nome));
        format(msg, sizeof(msg), "| ACESSORIOS | %s equipado (vaga %d). /acessorioajuste %d pra encaixar.", nome, vaga, vaga);
        SCM(playerid, 0x55FF55FF, msg);
    }
    else SCM(playerid, 0xFF3333FF, "| ACESSORIOS | Esse modelo nao pode ser anexado.");
    SalvarAcessoriosIC(playerid);
    return EnviarListaAcessoriosIC(playerid, PaginaAceIC[playerid]);
}

CMD:acelista(playerid, params[])
{
    if(!VerificarLogin[playerid]) return 1;
    new pag = 0;
    if(!isnull(params)) pag = strval(params) - 1;
    return EnviarListaAcessoriosIC(playerid, pag);
}

// GERADO do brl.ifp (336 animacoes) - biblioteca "brl"
#define MAX_DANCA_IC (336)
new const DancaCatIC[MAX_DANCA_IC] = {
	0,5,5,5,5,0,5,5,5,5,5,5,5,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,
	0,0,0,0,1,5,1,1,0,5,1,5,4,1,1,1,2,2,1,3,1,3,3,3,0,1,1,1,5,5,
	5,1,1,1,1,1,1,1,1,1,3,0,5,5,5,0,0,2,2,2,2,2,2,2,2,2,2,2,2,2,
	2,2,2,2,2,2,2,3,3,3,3,3,3,3,3,3,3,3,3,3,3,3,3,3,2,2,2,2,2,2,
	2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,
	2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,
	2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,1,0,0,0,0,0,
	0,0,0,3,3,0,0,0,0,1,5,0,0,0,0,0,0,0,5,5,5,1,3,0,0,0,1,1,1,5,
	5,5,5,2,2,2,2,2,2,2,2,3,3,3,3,3,3,3,3,3,3,3,3,3,3,4,4,5,4,4,
	4,4,5,5,5,5,2,2,2,2,2,2,4,4,4,4,0,0,0,0,0,0,0,0,0,0,0,0,0,0,
	0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1,0,0,0,
	0,0,0,0,0,0,
};
new const DancaCatNomeIC[][] = {"Danca","Emotes","Poses","Sentar/Deitar","Casal","Acoes"};
new DancaNomesIC[10000];
new const DancaChunk00[] = "Gal_Pour|VRolling_Left|VRolling_Right|VRolling_Front|VRolling_Back|WPJamal|EqpColete|fishing_catch|fishing_idle|fishing_catch_loop|ladder_loop|ladder_bot|ladder_top|baile_1|baile_2|baile_3|baile_4|baile_5|baile_6|baile_7|baile_8|baile_9|baile_10|baile_11|baile_12|baile_13|dance1|dance2|dance3|dance4|dance5|dance6|dance7|dance8|cruzar|prancheta|agitar|cortaessa|bora|limpar|galin";
new const DancaChunk01[] = "ha|placa|beijo|palmas2|palmas3|palmas4|postura|postura2|chill|prone|superhero|sentar|sentar2|sentar3|rock2|peitos|bracos|plantar|mecanico|mecanico2|mecanico5|wait|wait3|think|wave|bow|namaste|bow2|sign|creation|sit_loop_cutscene|break_D|FightA_1|FightA_2|FightA_3|jamal|dance9|Pose_F_1|Pose_F_2|pose1|pose2|pose3|pose4|pose5|pose6|pose7|pose8|pose9|pose10|pose11|pose12|pose13|pos";
new const DancaChunk02[] = "e14|pose15|pose16|pose17|pose18|sentar4|sentar5|sentar6|sentar7|sentar8|sentar9|sentar10|sentar11|sentar12|sentar13|sentar14|sentar15|sentar16|sentar17|sentar18|sentar19|sentar20|pose19|pose20|pose21|pose22|pose23|pose24|pose25|pose26|pose27|pose28|pose29|pose30|pose31|pose32|pose33|pose34|pose35|pose36|pose37|pose38|pose39|pose40|pose41|pose42|pose43|pose44|pose45|pose46|pose4";
new const DancaChunk03[] = "7|pose48|pose49|pose50|pose51|pose52|pose53|pose54|pose55|pose56|pose57|pose58|pose59|pose60|pose61|pose62|pose63|pose64|pose65|pose66|pose67|pose68|pose69|pose70|pose71|pose72|pose73|pose74|pose75|pose76|pose77|pose78|pose79|pose80|pose81|pose82|pose83|pose84|pose85|pose86|pose87|pose88|pose89|pose90|pose91|pose92|pose93|pose94|pose95|pose96|pose97|pose98|pose99|pose100|pose10";
new const DancaChunk04[] = "1|pose102|pose103|pose104|pose105|pose106|pose107|pose108|guitar|rebolando|sarrando|dance11|dance12|dance13|dance14|dance15|dance16|deitadofem|sentado|rap|creu1|creu2|creu3|palmas|polichinelo|tiktok|neymar|cr7|messi|neymar2|paqueta|sixseven|continencia|flexao|abdominal|render|deitar|yeah|rebolar|mexer|ajoelhar|anotar|shame|lean|lean2|lean3|lean4|pose109|pose110|pose111|pose112|";
new const DancaChunk05[] = "pose113|pose114|pose115|pose117|sentar21|sentar22|sentar23|sentar24|sentar25|sentar26|sentar27|cama1|cama2|cama3|cama4|cama5|cama6|cama7|casar_f|casar_m|atm_furt|felt1|felt2|felt3|felt4|sniff_all|sniff_drag|sniff_loop|inspec|pose_1_f|pose_1_m|pose_2_f|pose_2_m|pose_3_m|pose_3_f|kiss_1_m|kiss_1_f|kiss_2_f|kiss_2_m|dance17|dance18|dance19|dance20|dance21|dance22|dance23|dance24|d";
new const DancaChunk06[] = "ance25|dance26|dance27|dance28|dance29|dance30|dance31|dance32|dance33|dance34|dance35|dance36|dance37|dance38|dance39|dance40|dance41|dance42|dance43|dance44|dance45|dance46|dance47|dance48|dance49|dance50|dance51|dance52|dance53|dance54|dance55|dance56|idle|dance57|dance58|dance59|dance60|dance61|dance62|dance63|dance64|dance65";

stock MontarNomesDancaIC()
{
    static bool:feito = false;
    if(feito) return 1;
    feito = true;
    strcat(DancaNomesIC, DancaChunk00, sizeof(DancaNomesIC));
    strcat(DancaNomesIC, DancaChunk01, sizeof(DancaNomesIC));
    strcat(DancaNomesIC, DancaChunk02, sizeof(DancaNomesIC));
    strcat(DancaNomesIC, DancaChunk03, sizeof(DancaNomesIC));
    strcat(DancaNomesIC, DancaChunk04, sizeof(DancaNomesIC));
    strcat(DancaNomesIC, DancaChunk05, sizeof(DancaNomesIC));
    strcat(DancaNomesIC, DancaChunk06, sizeof(DancaNomesIC));
    return 1;
}

stock DancaNomeIC(indice, destino[], tam)
{
    MontarNomesDancaIC();
    new pos = 0, atual = 0;
    while(DancaNomesIC[pos] != EOS)
    {
        new fim = pos;
        while(DancaNomesIC[fim] != EOS && DancaNomesIC[fim] != '|') fim++;
        if(atual == indice) { strmid(destino, DancaNomesIC, pos, fim, tam); return 1; }
        atual++;
        pos = fim + 1;
    }
    destino[0] = EOS;
    return 0;
}

stock DancaIndiceIC(const nome[])
{
    new atual[41];
    for(new i = 0; i < MAX_DANCA_IC; i++)
    {
        DancaNomeIC(i, atual, sizeof(atual));
        if(!strcmp(atual, nome, true)) return i;
    }
    return -1;
}



//==============================================================================
// ===== 2.61: mensagens da danca silenciadas =====
// 1 = silencioso (padrao) | 0 = mostra no chat de novo
#define DANCA_SILENCIOSA   (1)
stock DMsg(playerid, cor, const texto[])
{
    #if !DANCA_SILENCIOSA
    return SCM(playerid, cor, texto);
    #else
    #pragma unused playerid
    #pragma unused cor
    #pragma unused texto
    return 1;
    #endif
}

//  DANCA - HUD com catalogo das 336 animacoes (biblioteca brl.ifp ou PED)
//  ---------------------------------------------------------------------------
//  A tela HTML (dentro do APK) pede:  danca|{json}
//  Toques na tela mandam:             danca|<anim>      -> toca
//                                     paradanca|        -> para
//                                     dancaloop|<0|1>   -> liga/desliga loop
//                                     proxdanca|<1|-1>  -> proxima/anterior
//  Sem a tela: /dancahud, /dancalista [pagina], /dancar <anim>, /dancalib
//==============================================================================
new DancaLibIC[MAX_PLAYERS][8];          // "brl" ou "PED", detectada sozinha
new bool:DancaTestadaIC[MAX_PLAYERS];

stock DancaIniciarIC(playerid)
{
    DancaAtualIC[playerid] = -1;
    DancaLoopIC[playerid] = true;
    DancaTestadaIC[playerid] = false;
    if(DancaLibIC[playerid][0] == EOS) format(DancaLibIC[playerid], 8, "PED");
    return 1;
}

// A deteccao anterior de BRL por GetPlayerAnimationIndex era inconclusiva e
// o timer parava uma danca escolhida. PED eh o padrao do cliente experimental;
// /dancalib brl continua disponivel para cliente que ja carregue BRL por conta propria.
stock PrepararDancaIC(playerid)
{
    if(DancaLibIC[playerid][0] == EOS) format(DancaLibIC[playerid], 8, "PED");
    DancaTestadaIC[playerid] = true;
    return 1;
}

public DancaTesteIC(playerid)
{
    // Mantido por compatibilidade com chamadas antigas; nao altera a animacao.
    return IsPlayerConnected(playerid);
}

stock AplicarDancaIC(playerid, indice)
{
    if(indice < 0 || indice >= MAX_DANCA_IC) return 0;
    new nome[41];
    if(!DancaNomeIC(indice, nome, sizeof(nome)) || nome[0] == EOS) return 0;
    if(IsPlayerInAnyVehicle(playerid))
    {
        DMsg(playerid, 0xFF3333FF, "| DANCA | Saia do veiculo primeiro.");
        return 0;
    }
    if(DancaLibIC[playerid][0] == EOS) format(DancaLibIC[playerid], 8, "PED");
    DancaAtualIC[playerid] = indice;
    // Isola os 3 nomes que tambem existem no PED original, sem trocar golpes.
    if(!strcmp(DancaLibIC[playerid], "PED", true) &&
        (!strcmp(nome, "FightA_1", true) || !strcmp(nome, "FightA_2", true) || !strcmp(nome, "FightA_3", true)))
    {
        strins(nome, "ic_", 0, sizeof(nome));
    }
    ApplyAnimation(playerid, DancaLibIC[playerid], nome, 4.1, (DancaLoopIC[playerid] ? 1 : 0), 0, 0, 0, 0, 1);
    return 1;
}

stock AplicarDancaNomeIC(playerid, const anim[])
{
    new indice = DancaIndiceIC(anim);
    if(indice < 0)
    {
        new msg[120];
        format(msg, sizeof(msg), "| DANCA | Animacao '%s' nao existe no catalogo (%d animacoes).", anim, MAX_DANCA_IC);
        return DMsg(playerid, 0xFF3333FF, msg);
    }
    if(!AplicarDancaIC(playerid, indice)) return 0;
    new nome[41], msg[140];
    DancaNomeIC(indice, nome, sizeof(nome));
    format(msg, sizeof(msg), "| DANCA | Tocando '%s' [%s] (%s). /paradanca pra parar.",
        nome, DancaLibIC[playerid], (DancaLoopIC[playerid] ? "loop" : "uma vez"));
    DMsg(playerid, 0x55FF55FF, msg);
    return 1;
}

// ponto unico de abertura do HUD (icone do celular, /dancar, /danca, /dancahud)
stock AbrirHUDDancaIC(playerid)
{
    PrepararDancaIC(playerid);
    DMsg(playerid, 0x8B93A9FF, "| DANCA | abrindo o HUD... (se a tela nao abrir em 2s, use /dancalista)");
    EnviarTelaDancaIC(playerid, 1);
    return 1;
}

stock PararDancaIC(playerid)
{
    DancaAtualIC[playerid] = -1;
    ClearAnimations(playerid, 1);
    return 1;
}

// manda o estado pro HUD do APK (fresco = 1 quando vem de comando)
stock EnviarTelaDancaIC(playerid, fresco)
{
    new nome[41];
    if(DancaAtualIC[playerid] >= 0) DancaNomeIC(DancaAtualIC[playerid], nome, sizeof(nome));
    else nome[0] = EOS;

    new corpo[320];
    format(corpo, sizeof(corpo),
        "danca|{\"usando\":\"%s\",\"loop\":%d,\"lib\":\"%s\",\"nome\":\"%s\",\"nivel\":%d,\"abrir\":%d}",
        nome, (DancaLoopIC[playerid] ? 1 : 0), DancaLibIC[playerid], PlayerName(playerid),
        GetPlayerScore(playerid), fresco);
    ShowPlayerDialog(playerid, D_DANCA_TELA_IC, DIALOG_STYLE_MSGBOX, "BCUI", corpo, "", "");
    return 1;
}

// catalogo nativo (plano B: funciona em qualquer cliente, ate sem a tela)
stock EnviarListaDancaIC(playerid, pagina)
{
    new maxpag = (MAX_DANCA_IC + DANCA_POR_PAGINA - 1) / DANCA_POR_PAGINA;
    if(pagina < 0) pagina = 0;
    if(pagina >= maxpag) pagina = maxpag - 1;
    PaginaDancaIC[playerid] = pagina;

    new ini = pagina * DANCA_POR_PAGINA;
    new fim = ini + DANCA_POR_PAGINA;
    if(fim > MAX_DANCA_IC) fim = MAX_DANCA_IC;

    new corpo[4096], linha[110], cab[170], nome[41];
    format(cab, sizeof(cab), "DANCAS  -  pagina %d de %d  (%d animacoes)  lib: %s\n\n",
        pagina + 1, maxpag, MAX_DANCA_IC, DancaLibIC[playerid]);
    strcat(corpo, cab, sizeof(corpo));

    for(new i = ini; i < fim; i++)
    {
        DancaNomeIC(i, nome, sizeof(nome));
        format(linha, sizeof(linha), "%s%s  [%s]\n",
            (DancaAtualIC[playerid] == i ? "* " : ""), nome, DancaCatNomeIC[DancaCatIC[i]]);
        strcat(corpo, linha, sizeof(corpo));
    }
    if(fim < MAX_DANCA_IC) strcat(corpo, "\n>> PROXIMA PAGINA (toque aqui)\n", sizeof(corpo));
    strcat(corpo, "<< ANTERIOR / parar a danca / fechar\n", sizeof(corpo));

    ShowPlayerDialog(playerid, D_DANCA_LISTA_IC, DIALOG_STYLE_LIST, "IMPERIO CITY - DANCA", corpo, "Dancar", "Fechar");
    return 1;
}

stock ProcessarListaDancaIC(playerid, response, listitem)
{
    if(!VerificarLogin[playerid]) return 1;
    if(!response) return 1;

    new ini = PaginaDancaIC[playerid] * DANCA_POR_PAGINA;
    new fim = ini + DANCA_POR_PAGINA;
    if(fim > MAX_DANCA_IC) fim = MAX_DANCA_IC;
    new qtd = fim - ini;
    new temProx = (fim < MAX_DANCA_IC);
    new posProx = qtd;
    new posAnt  = temProx ? qtd + 1 : qtd;

    if(listitem == posProx && temProx) return EnviarListaDancaIC(playerid, PaginaDancaIC[playerid] + 1);
    if(listitem == posAnt)
    {
        if(PaginaDancaIC[playerid] > 0) return EnviarListaDancaIC(playerid, PaginaDancaIC[playerid] - 1);
        PararDancaIC(playerid);
        DMsg(playerid, 0x55FF55FF, "| DANCA | Danca parada.");
        return 1;
    }
    if(listitem < 0 || listitem >= qtd) return 1;

    AplicarDancaIC(playerid, ini + listitem);
    return EnviarListaDancaIC(playerid, PaginaDancaIC[playerid]);
}

// resposta dos dois dialogos da danca
stock ProcessarDancaDialogIC(playerid, dialogid, response, listitem, inputtext[])
{
    if(dialogid == D_DANCA_TELA_IC)
    {
        // o APK responde isso quando o index.html carregado nao tem a cena de danca
        // (APK antigo instalado, ou pasta bcui velha) -> cai na lista nativa
        if(!strcmp(inputtext, "sem_pagina|", true) || !strcmp(inputtext, "sem_bcAbrir|", true)
           || !strcmp(inputtext, "sem_tela|", true))
        {
            DMsg(playerid, 0xFF3333FF, "| DANCA | O app nao achou a tela de danca (resposta: sem_pagina).");
            DMsg(playerid, 0xFFAA00FF, "| DANCA | Instale o APK Versao 2.30 (rodape IMPERIO v6). Abrindo a lista nativa...");
            return EnviarListaDancaIC(playerid, 0);
        }
        if(!response) return 1;
        return ProcessarBCUIIC(playerid, response, inputtext);   // mesma ponte da tela de acessorios
    }
    return ProcessarListaDancaIC(playerid, response, listitem);
}

// acoes da tela HTML (chamado pelo ProcessarBCUIIC)
stock ProcessarDancaAcaoIC(playerid, const acao[], const valor[])
{
    if(!strcmp(acao, "danca")) return AplicarDancaNomeIC(playerid, valor);

    if(!strcmp(acao, "paradanca"))
    {
        PararDancaIC(playerid);
        DMsg(playerid, 0x55FF55FF, "| DANCA | Danca parada.");
        return 1;
    }

    if(!strcmp(acao, "dancaloop"))
    {
        DancaLoopIC[playerid] = (strval(valor) != 0);
        if(DancaAtualIC[playerid] >= 0) AplicarDancaIC(playerid, DancaAtualIC[playerid]);
        DMsg(playerid, 0x55FF55FF, (DancaLoopIC[playerid] ? "| DANCA | Loop ligado." : "| DANCA | Loop desligado (toca uma vez)."));
        return 1;
    }

    if(!strcmp(acao, "proxdanca") || !strcmp(acao, "antdanca"))
    {
        new passo = (!strcmp(acao, "proxdanca")) ? 1 : -1;
        new atual = (DancaAtualIC[playerid] < 0) ? 0 : DancaAtualIC[playerid];
        new prox = atual + passo;
        if(prox < 0) prox = MAX_DANCA_IC - 1;
        if(prox >= MAX_DANCA_IC) prox = 0;
        AplicarDancaIC(playerid, prox);
        return 1;
    }

    if(!strcmp(acao, "dancalistar")) return EnviarListaDancaIC(playerid, 0);

    if(!strcmp(acao, "dancalib"))
    {
        if(!strcmp(valor, "brl", true)) format(DancaLibIC[playerid], 8, "brl");
        else format(DancaLibIC[playerid], 8, "PED");
        new msg[90];
        format(msg, sizeof(msg), "| DANCA | biblioteca agora: %s", DancaLibIC[playerid]);
        DMsg(playerid, 0xFFAA00FF, msg);
        if(DancaAtualIC[playerid] >= 0) AplicarDancaIC(playerid, DancaAtualIC[playerid]);
        return 1;
    }

    if(!strcmp(acao, "dancadiag"))
    {
        new msg[180];
        format(msg, sizeof(msg), "| DANCA | catalogo %d | lib atual %s | anim tocando %d | loop %d",
            MAX_DANCA_IC, DancaLibIC[playerid], DancaAtualIC[playerid], DancaLoopIC[playerid]);
        DMsg(playerid, 0xFFAA00FF, msg);
        format(msg, sizeof(msg), "| DANCA | ultima resposta do APK: %s",
            (AceDiagIC[playerid][0] == EOS ? "(nenhuma - a tela nunca respondeu)" : AceDiagIC[playerid]));
        DMsg(playerid, 0xFFAA00FF, msg);
        if(strfind(AceDiagIC[playerid], "sem_pagina") != -1)
            SCM(playerid, 0xFF3333FF, "| DANCA | o APK instalado NAO tem a tela de danca: instale a Versao 2.30 (rodape IMPERIO v6).");
        DancaTestadaIC[playerid] = false;
        return PrepararDancaIC(playerid);
    }
    return 0;
}

// --------------------------------------------------------------- comandos
CMD:dancalista(playerid, params[])
{
    if(!VerificarLogin[playerid]) return 1;
    new pag = 0;
    if(!isnull(params)) pag = strval(params) - 1;
    return EnviarListaDancaIC(playerid, pag);
}

// /dancar  (sem nada) -> abre o HUD;  /dancar neymar -> toca direto
CMD:dancar(playerid, params[])
{
    if(!VerificarLogin[playerid]) return 1;
    if(isnull(params)) return AbrirHUDDancaIC(playerid);
    return AplicarDancaNomeIC(playerid, params);
}

CMD:danca(playerid, params[])
{
    #pragma unused params
    if(!VerificarLogin[playerid]) return 1;
    return AbrirHUDDancaIC(playerid);
}

CMD:dancahud(playerid, params[])
{
    #pragma unused params
    if(!VerificarLogin[playerid]) return 1;
    return AbrirHUDDancaIC(playerid);
}

CMD:parardanca(playerid, params[])
{
    #pragma unused params
    if(!VerificarLogin[playerid]) return 1;
    return PararDancaIC(playerid);
}

CMD:dancalib(playerid, params[])
{
    if(!VerificarLogin[playerid]) return 1;
    if(isnull(params)) return ProcessarDancaAcaoIC(playerid, "dancalib", DancaLibIC[playerid]);
    return ProcessarDancaAcaoIC(playerid, "dancalib", params);
}

CMD:dancadiag(playerid, params[])
{
    #pragma unused params
    if(!VerificarLogin[playerid]) return 1;
    return ProcessarDancaAcaoIC(playerid, "dancadiag", "");
}

// ============================================================
//  EDITOR DE MAPA + REMOCAO DE MAPA NATIVO  --  Imperio City
//  Precisa do plugin streamer (ja esta em server.cfg).
//
//  /meditar                 liga/desliga o modo editor (admin RCON)
//  /objnovo [modelo]        cria objeto na frente de quem digita
//  /objpegar                seleciona o objeto que voce esta mirando
//  /objmv x y z             move o selecionado pra posicao exata
//  /objmvz z                muda so a altura
//  /objmvn x y z            soma no que ja tem (ajuste fino)
//  /objgirar rx ry rz       rotacao
//  /objapagar               apaga o selecionado
//  /objsalvar               grava em scriptfiles/mapa_edit.txt
//  /objrecarregar           relÃª o arquivo (recria tudo)
//  /tirararvore [raio]      tira arvores/plantas em volta (padrao 40m)
//  /mapalimpar              zera a lista de remocoes
//  /mapaaplicar             reaplica as remocoes no seu personagem
//
//  As remocoes de mapa nativo sao reaplicadas sozinhas em todo spawn.
// ============================================================

#define MAPA_ARQ      "mapa_edit.txt"
#define MAPA_OFF_ARQ  "mapa_off.txt"
#define MAX_MAPA_OBJ  (400)
#define MAX_MAPA_OFF  (400)
#define MAX_MAPA_ARV  (65)
#define MAPA_RAIO_PAD (40.0)

new MapaObjID[MAX_MAPA_OBJ];
new MapaObjModel[MAX_MAPA_OBJ];
new Float:MapaObjPos[MAX_MAPA_OBJ][3];
new Float:MapaObjRot[MAX_MAPA_OBJ][3];
new MapaObjTotal;

new MapaOffModel[MAX_MAPA_OFF];
new Float:MapaOffPos[MAX_MAPA_OFF][3];
new Float:MapaOffRaio[MAX_MAPA_OFF];
new MapaOffTotal;

new MapaSel[MAX_PLAYERS];
new MapaEdit[MAX_PLAYERS];

stock const MapaArvores[MAX_MAPA_ARV] =
{
    615, 616, 617, 618, 619, 620, 621, 622, 623, 624, 625, 626, 627, 628, 629, 630,
    631, 632, 633, 634, 635, 636, 637, 638, 639, 640, 641, 642, 643, 644, 645, 646,
    647, 648, 649, 650, 651, 652, 653, 654, 655, 656, 657, 658, 659, 660, 661, 662,
    663, 664, 665, 666, 667, 668, 669, 670, 671, 672, 673, 674, 675, 676, 677, 678,
    679
};

// ---------- arquivo dos objetos do editor ----------
stock MapaSalvar()
{
    new arq[80], linha[40];
    format(arq, sizeof(arq), "scriptfiles/%s", MAPA_ARQ);
    new File:f = fopen(arq, io_write);
    if(!f) return 0;
    format(linha, sizeof(linha), "%d", MapaObjTotal);
    fwrite(f, linha);
    for(new i = 0; i < MapaObjTotal; i++)
    {
        format(linha, sizeof(linha), "%d", MapaObjModel[i]);      fwrite(f, linha);
        format(linha, sizeof(linha), "%.4f", MapaObjPos[i][0]);   fwrite(f, linha);
        format(linha, sizeof(linha), "%.4f", MapaObjPos[i][1]);   fwrite(f, linha);
        format(linha, sizeof(linha), "%.4f", MapaObjPos[i][2]);   fwrite(f, linha);
        format(linha, sizeof(linha), "%.4f", MapaObjRot[i][0]);   fwrite(f, linha);
        format(linha, sizeof(linha), "%.4f", MapaObjRot[i][1]);   fwrite(f, linha);
        format(linha, sizeof(linha), "%.4f", MapaObjRot[i][2]);   fwrite(f, linha);
    }
    fclose(f);
    return 1;
}

stock MapaCarregarIC()
{
    new arq[80], linha[40];
    format(arq, sizeof(arq), "scriptfiles/%s", MAPA_ARQ);
    if(!fexist(arq)) return 0;

    // apaga o que veio do arquivo antes (mantem o que foi criado na sessao)
    new File:f = fopen(arq, io_read);
    if(!f) return 0;

    // descarta o que ja estava carregado (evita duplicar no /objrecarregar)
    for(new i = 0; i < MapaObjTotal; i++)
    {
        if(IsValidDynamicObject(MapaObjID[i])) DestroyDynamicObject(MapaObjID[i]);
    }
    MapaObjTotal = 0;
    fread(f, linha);                       // primeira linha: contagem (ignorada)
    while(MapaObjTotal < MAX_MAPA_OBJ)
    {
        if(!fread(f, linha)) break;
        MapaObjModel[MapaObjTotal] = strval(linha);

        fread(f, linha); MapaObjPos[MapaObjTotal][0] = floatstr(linha);
        fread(f, linha); MapaObjPos[MapaObjTotal][1] = floatstr(linha);
        fread(f, linha); MapaObjPos[MapaObjTotal][2] = floatstr(linha);
        fread(f, linha); MapaObjRot[MapaObjTotal][0] = floatstr(linha);
        fread(f, linha); MapaObjRot[MapaObjTotal][1] = floatstr(linha);
        fread(f, linha); MapaObjRot[MapaObjTotal][2] = floatstr(linha);

        MapaObjID[MapaObjTotal] = CreateDynamicObject(MapaObjModel[MapaObjTotal],
            MapaObjPos[MapaObjTotal][0], MapaObjPos[MapaObjTotal][1], MapaObjPos[MapaObjTotal][2],
            MapaObjRot[MapaObjTotal][0], MapaObjRot[MapaObjTotal][1], MapaObjRot[MapaObjTotal][2]);
        MapaObjTotal++;
    }
    fclose(f);
    return MapaObjTotal;
}

// ---------- arquivo das remocoes de mapa ----------
stock MapaOffSalvar()
{
    new arq[80], linha[40];
    format(arq, sizeof(arq), "scriptfiles/%s", MAPA_OFF_ARQ);
    new File:f = fopen(arq, io_write);
    if(!f) return 0;
    format(linha, sizeof(linha), "%d", MapaOffTotal);
    fwrite(f, linha);
    for(new i = 0; i < MapaOffTotal; i++)
    {
        format(linha, sizeof(linha), "%d", MapaOffModel[i]);      fwrite(f, linha);
        format(linha, sizeof(linha), "%.4f", MapaOffPos[i][0]);   fwrite(f, linha);
        format(linha, sizeof(linha), "%.4f", MapaOffPos[i][1]);   fwrite(f, linha);
        format(linha, sizeof(linha), "%.4f", MapaOffPos[i][2]);   fwrite(f, linha);
        format(linha, sizeof(linha), "%.2f", MapaOffRaio[i]);     fwrite(f, linha);
    }
    fclose(f);
    return 1;
}

stock MapaOffCarregarIC()
{
    new arq[80], linha[40];
    format(arq, sizeof(arq), "scriptfiles/%s", MAPA_OFF_ARQ);
    if(!fexist(arq)) return 0;
    new File:f = fopen(arq, io_read);
    if(!f) return 0;
    MapaOffTotal = 0;
    fread(f, linha);
    while(MapaOffTotal < MAX_MAPA_OFF)
    {
        if(!fread(f, linha)) break;
        MapaOffModel[MapaOffTotal] = strval(linha);
        fread(f, linha); MapaOffPos[MapaOffTotal][0] = floatstr(linha);
        fread(f, linha); MapaOffPos[MapaOffTotal][1] = floatstr(linha);
        fread(f, linha); MapaOffPos[MapaOffTotal][2] = floatstr(linha);
        fread(f, linha); MapaOffRaio[MapaOffTotal] = floatstr(linha);
        MapaOffTotal++;
    }
    fclose(f);
    return MapaOffTotal;
}

stock MapaAplicarOffIC(playerid)
{
    for(new i = 0; i < MapaOffTotal; i++)
    {
        RemoveBuildingForPlayer(playerid, MapaOffModel[i],
            MapaOffPos[i][0], MapaOffPos[i][1], MapaOffPos[i][2], MapaOffRaio[i]);
    }
    return 1;
}

// admin do editor: RCON ou nick listado em scriptfiles/admins_mapa.txt
stock bool:MapaPermitidoIC(playerid)
{
    if(IsPlayerAdmin(playerid)) return true;

    new arq[80];
    format(arq, sizeof(arq), "scriptfiles/admins_mapa.txt");
    if(!fexist(arq)) return false;

    new File:f = fopen(arq, io_read);
    if(!f) return false;

    new linha[32], nome[32], tam;
    GetPlayerName(playerid, nome, sizeof(nome));
    new bool:ok = false;
    while(fread(f, linha))
    {
        tam = strlen(linha);
        while(tam > 0 && (linha[tam-1] == '\r' || linha[tam-1] == '\n' || linha[tam-1] == ' ')) { linha[tam-1] = EOS; tam--; }
        if(tam == 0 || linha[0] == '#') continue;
        if(!strcmp(linha, nome, true)) { ok = true; break; }
    }
    fclose(f);
    return ok;
}

stock MapaResetPlayerIC(playerid)
{
    MapaSel[playerid] = -1;
    MapaEdit[playerid] = 0;
    MapaAplicarOffIC(playerid);
    return 1;
}

// ---------- utilidades ----------
stock MapaNome(idx)
{
    if(idx < 0 || idx >= MapaObjTotal) return -1;
    return MapaObjID[idx];
}

stock MapaAcharPorId(objid)
{
    for(new i = 0; i < MapaObjTotal; i++)
    {
        if(MapaObjID[i] == objid) return i;
    }
    return -1;
}

stock MapaFrente(playerid, &Float:x, &Float:y, &Float:z, Float:dist)
{
    new Float:a;
    GetPlayerPos(playerid, x, y, z);
    GetPlayerFacingAngle(playerid, a);
    x += (dist * floatsin(-a, degrees));
    y += (dist * floatcos(-a, degrees));
    return 1;
}

// ---------- comandos ----------
CMD:meditar(playerid, params[])
{
    if(!MapaPermitidoIC(playerid)) return SCM(playerid, 0xFF3333FF, "[MAPA] sem permissao. Coloque seu nick em scriptfiles/admins_mapa.txt (ou entre como RCON).");
    MapaEdit[playerid] = !MapaEdit[playerid];
    if(MapaEdit[playerid])
    {
        SCM(playerid, 0x55FF55FF, "[MAPA] editor LIGADO.");
        SCM(playerid, 0xAAAAAAFF, "/objnovo [modelo] | /objpegar | /objmv x y z | /objmvz z | /objmvn x y z");
        SCM(playerid, 0xAAAAAAFF, "/objgirar rx ry rz | /objapagar | /objsalvar | /objrecarregar");
        SCM(playerid, 0xAAAAAAFF, "/tirararvore [raio] | /mapaaplicar | /mapalimpar  (arvores/mapa)");
    }
    else SCM(playerid, 0xAAAAAAFF, "[MAPA] editor desligado.");
    return 1;
}

CMD:objnovo(playerid, params[])
{
    if(!MapaPermitidoIC(playerid)) return 1;
    new modelo;
    if(!strlen(params)) return SCM(playerid, 0xFF3333FF, "[MAPA] uso: /objnovo 1234");
    modelo = strval(params);
    if(modelo < 1 || modelo > 20000) return SCM(playerid, 0xFF3333FF, "[MAPA] modelo invalido.");

    new Float:x, Float:y, Float:z;
    MapaFrente(playerid, x, y, z, 3.0);
    new idx = MapaObjTotal;
    if(idx >= MAX_MAPA_OBJ) return SCM(playerid, 0xFF3333FF, "[MAPA] limite de objetos do editor atingido.");

    MapaObjModel[idx] = modelo;
    MapaObjPos[idx][0] = x; MapaObjPos[idx][1] = y; MapaObjPos[idx][2] = z;
    MapaObjRot[idx][0] = 0.0; MapaObjRot[idx][1] = 0.0; MapaObjRot[idx][2] = 0.0;
    MapaObjID[idx] = CreateDynamicObject(modelo, x, y, z, 0.0, 0.0, 0.0);
    MapaObjTotal++;
    MapaSel[playerid] = MapaObjID[idx];

    new msg[90];
    format(msg, sizeof(msg), "[MAPA] objeto %d criado (modelo %d). Selecionei pra voce.", idx, modelo);
    SCM(playerid, 0x55FF55FF, msg);
    return 1;
}

CMD:objpegar(playerid, params[])
{
    if(!MapaPermitidoIC(playerid)) return 1;
    new alvo = GetPlayerCameraTargetDynObject(playerid);
    new idx = -1;
    if(alvo != INVALID_STREAMER_ID) idx = MapaAcharPorId(alvo);

    if(idx == -1)
    {
        alvo = GetPlayerCameraTargetObject(playerid);
        if(alvo != INVALID_OBJECT_ID) idx = MapaAcharPorId(alvo);
    }
    if(idx == -1) return SCM(playerid, 0xFF3333FF, "[MAPA] mire no objeto do editor e tente de novo.");
    MapaSel[playerid] = MapaObjID[idx];

    new msg[90];
    format(msg, sizeof(msg), "[MAPA] selecionado: idx %d (modelo %d).", idx, MapaObjModel[idx]);
    SCM(playerid, 0x55FF55FF, msg);
    return 1;
}

stock MapaIdxSel(playerid)
{
    if(MapaSel[playerid] == -1) return -1;
    return MapaAcharPorId(MapaSel[playerid]);
}

CMD:objmv(playerid, params[])
{
    if(!MapaPermitidoIC(playerid)) return 1;
    new idx = MapaIdxSel(playerid);
    if(idx == -1) return SCM(playerid, 0xFF3333FF, "[MAPA] nenhum objeto selecionado.");
    new Float:x, Float:y, Float:z;
    if(sscanf(params, "fff", x, y, z)) return SCM(playerid, 0xFF3333FF, "[MAPA] uso: /objmv x y z");
    MapaObjPos[idx][0] = x; MapaObjPos[idx][1] = y; MapaObjPos[idx][2] = z;
    SetDynamicObjectPos(MapaObjID[idx], x, y, z);
    return 1;
}

CMD:objmvn(playerid, params[])
{
    if(!MapaPermitidoIC(playerid)) return 1;
    new idx = MapaIdxSel(playerid);
    if(idx == -1) return SCM(playerid, 0xFF3333FF, "[MAPA] nenhum objeto selecionado.");
    new Float:x, Float:y, Float:z;
    if(sscanf(params, "fff", x, y, z)) return SCM(playerid, 0xFF3333FF, "[MAPA] uso: /objmvn x y z (soma)");
    MapaObjPos[idx][0] += x; MapaObjPos[idx][1] += y; MapaObjPos[idx][2] += z;
    SetDynamicObjectPos(MapaObjID[idx], MapaObjPos[idx][0], MapaObjPos[idx][1], MapaObjPos[idx][2]);
    return 1;
}

CMD:objmvz(playerid, params[])
{
    if(!MapaPermitidoIC(playerid)) return 1;
    if(!strlen(params)) return SCM(playerid, 0xFF3333FF, "[MAPA] uso: /objmvz 2.5");
    new idx = MapaIdxSel(playerid);
    if(idx == -1) return SCM(playerid, 0xFF3333FF, "[MAPA] nenhum objeto selecionado.");
    MapaObjPos[idx][2] = floatstr(params);
    SetDynamicObjectPos(MapaObjID[idx], MapaObjPos[idx][0], MapaObjPos[idx][1], MapaObjPos[idx][2]);
    return 1;
}

CMD:objgirar(playerid, params[])
{
    if(!MapaPermitidoIC(playerid)) return 1;
    new idx = MapaIdxSel(playerid);
    if(idx == -1) return SCM(playerid, 0xFF3333FF, "[MAPA] nenhum objeto selecionado.");
    new Float:rx, Float:ry, Float:rz;
    if(sscanf(params, "fff", rx, ry, rz)) return SCM(playerid, 0xFF3333FF, "[MAPA] uso: /objgirar rx ry rz");
    MapaObjRot[idx][0] = rx; MapaObjRot[idx][1] = ry; MapaObjRot[idx][2] = rz;
    SetDynamicObjectRot(MapaObjID[idx], rx, ry, rz);
    return 1;
}

CMD:objapagar(playerid, params[])
{
    if(!MapaPermitidoIC(playerid)) return 1;
    new idx = MapaIdxSel(playerid);
    if(idx == -1) return SCM(playerid, 0xFF3333FF, "[MAPA] nenhum objeto selecionado.");

    DestroyDynamicObject(MapaObjID[idx]);
    // puxa o ultimo pra ocupar o buraco
    MapaObjTotal--;
    if(idx < MapaObjTotal)
    {
        MapaObjID[idx] = MapaObjID[MapaObjTotal];
        MapaObjModel[idx] = MapaObjModel[MapaObjTotal];
        MapaObjPos[idx][0] = MapaObjPos[MapaObjTotal][0];
        MapaObjPos[idx][1] = MapaObjPos[MapaObjTotal][1];
        MapaObjPos[idx][2] = MapaObjPos[MapaObjTotal][2];
        MapaObjRot[idx][0] = MapaObjRot[MapaObjTotal][0];
        MapaObjRot[idx][1] = MapaObjRot[MapaObjTotal][1];
        MapaObjRot[idx][2] = MapaObjRot[MapaObjTotal][2];
    }
    MapaSel[playerid] = -1;
    SCM(playerid, 0x55FF55FF, "[MAPA] objeto apagado.");
    return 1;
}

CMD:objsalvar(playerid, params[])
{
    if(!MapaPermitidoIC(playerid)) return 1;
    MapaSalvar();
    new msg[80];
    format(msg, sizeof(msg), "[MAPA] %d objeto(s) gravados em scriptfiles/%s", MapaObjTotal, MAPA_ARQ);
    SCM(playerid, 0x55FF55FF, msg);
    return 1;
}

CMD:objrecarregar(playerid, params[])
{
    if(!MapaPermitidoIC(playerid)) return 1;
    new n = MapaCarregarIC();
    new msg[80];
    format(msg, sizeof(msg), "[MAPA] arquivo relido: %d objeto(s).", n);
    SCM(playerid, 0x55FF55FF, msg);
    return 1;
}

CMD:tirararvore(playerid, params[])
{
    if(!MapaPermitidoIC(playerid)) return 1;
    new Float:raio = MAPA_RAIO_PAD;
    if(strlen(params)) raio = floatstr(params);
    if(raio < 1.0)  raio = 1.0;
    if(raio > 300.0) raio = 300.0;

    new Float:x, Float:y, Float:z, postos = 0;
    GetPlayerPos(playerid, x, y, z);

    for(new m = 0; m < MAX_MAPA_ARV; m++)
    {
        if(MapaOffTotal >= MAX_MAPA_OFF) break;
        MapaOffModel[MapaOffTotal] = MapaArvores[m];
        MapaOffPos[MapaOffTotal][0] = x;
        MapaOffPos[MapaOffTotal][1] = y;
        MapaOffPos[MapaOffTotal][2] = z;
        MapaOffRaio[MapaOffTotal] = raio;
        MapaOffTotal++;
        postos++;
    }

    // aplica em todo mundo que ja esta no servidor
    for(new p = 0; p < MAX_PLAYERS; p++)
    {
        if(!IsPlayerConnected(p)) continue;
        for(new m = 0; m < MAX_MAPA_ARV; m++)
        {
            RemoveBuildingForPlayer(p, MapaArvores[m], x, y, z, raio);
        }
    }
    MapaOffSalvar();

    new msg[110];
    format(msg, sizeof(msg), "[MAPA] tirando %d tipo(s) de arvore/planta num raio de %.0fm. Salvo.", postos, raio);
    SCM(playerid, 0x55FF55FF, msg);
    return 1;
}

CMD:mapaaplicar(playerid, params[])
{
    if(!MapaPermitidoIC(playerid)) return 1;
    MapaAplicarOffIC(playerid);
    new msg[90];
    format(msg, sizeof(msg), "[MAPA] %d remocao(oes) aplicadas em voce.", MapaOffTotal);
    SCM(playerid, 0x55FF55FF, msg);
    return 1;
}

CMD:mapalimpar(playerid, params[])
{
    if(!MapaPermitidoIC(playerid)) return 1;
    MapaOffTotal = 0;
    MapaOffSalvar();
    SCM(playerid, 0xFFAA00FF, "[MAPA] lista de remocoes zerada. (quem ja entrou precisa reconectar pra ver a volta)");
    return 1;
}

// ============================================================
//  VoIP (voz) -- Imperio City
//
//  Como o APK IMPÉRIO CITY faz a voz:
//   - ele le a linha de HUD que a gamemode manda no chat:
//        Â§HUDÂ§{"hp":..,"nv":NIVEL,"nk":"NICK","vz":"TOKEN", ...}
//   - o campo "vz" e o TOKEN DE VOZ. Colocar o token ja liga o
//     botao de microfone na tela (precisa nivel >= 3).
//   - o token tem 4 campos separados por ponto e o APK le o
//     TERCEIRO campo como nivel:  imp.123.3.4567
//   - com token, o app carrega a pagina de voz (WebRTC) e abre
//     o microfone; sem token ele esconde o botao.
//
//  Aqui a gamemode gera o token do jogador e manda junto do HUD.
//  /voz      -> reenvia o HUD (pra abrir o botao) e explica
//  /vozdiag  -> mostra token/nivel (admin)
// ============================================================

stock VozGerarTokenIC(playerid)
{
    // imp.<id>.<nivel>.<aleatorio>  -> o terceiro campo e o nivel que o APK valida
    new nivel = GetPlayerScore(playerid);
    if(nivel < VOZ_NIVEL_TOKEN) nivel = VOZ_NIVEL_TOKEN;
    format(VozTokenIC[playerid], 48, "imp.%d.%d.%d", playerid, nivel, random(99999));
    VozPediuIC[playerid] = true;
    return 1;
}

stock VozExtraHUD_IC(playerid, destino[], tam)
{
    if(!VozPediuIC[playerid] || VozTokenIC[playerid][0] == EOS) return 0;
    format(destino, tam, ",\"vz\":\"%s\"", VozTokenIC[playerid]);
    return 1;
}

CMD:voz(playerid, params[])
{
    if(!VerificarLogin[playerid]) return SCM(playerid, 0xFF3333FF, "[VOZ] entre na conta primeiro.");
    if(VozTokenIC[playerid][0] == EOS) VozGerarTokenIC(playerid);

    // reenvia o HUD pra o APK receber o token e mostrar o microfone
    EnviarHUDImperio(playerid, true);

    SCM(playerid, 0x55FF55FF, "[VOZ] canal de voz liberado: o botao de microfone aparece na tela.");
    SCM(playerid, 0xAAAAAAFF, "Toque no microfone pra falar (abre/fecha) ou segure o botao (PTT).");
    SCM(playerid, 0xAAAAAAFF, "Quem tem que estar com o jogo em primeiro plano e o volume de midia alto.");
    SCM(playerid, 0xAAAAAAFF, "Nao abre? /voz de novo, e aceite a permissao de microfone do Android.");
    return 1;
}

CMD:vozdiag(playerid, params[])
{
    if(!IsPlayerAdmin(playerid)) return SCM(playerid, 0xFF3333FF, "[VOZ] so admin RCON.");
    new msg[150];
    format(msg, sizeof(msg), "[VOZ] token: %s | nivel: %d | liberado: %s", VozTokenIC[playerid], GetPlayerScore(playerid), (VozTokenIC[playerid][0] != EOS) ? ("sim") : ("nao"));
    SCM(playerid, 0x55FF55FF, msg);
    SCM(playerid, 0xAAAAAAFF, "[VOZ] botao nao aparece: use /voz (reenvia o HUD) e reconecte se precisar.");
    return 1;
}


// ================= PAYDAY / XP IMPERIO =================
// Hora local do servidor, usada como chave de calendario (YYYYMMDDHH).
stock HoraPaydayIC()
{
    new ano, mes, dia, hora, minuto, segundo;
    getdate(ano, mes, dia);
    gettime(hora, minuto, segundo);
    return ano * 1000000 + mes * 10000 + dia * 100 + hora;
}

stock MetaXPImperioIC(playerid)
{
    new nivel = GetPlayerScore(playerid);
    if(nivel < 1) nivel = 1;
    if(nivel > XP_NIVEL_MAX_IC) nivel = XP_NIVEL_MAX_IC;
    return nivel * XP_POR_NIVEL_IC;
}

public PaydayImperioIC()
{
    new horaAtual = HoraPaydayIC();
    // Nao paga novamente se o relogio mudar para uma hora anterior.
    if(horaAtual <= UltimaHoraPaydayIC) return 1;
    UltimaHoraPaydayIC = horaAtual;

    new hora, minuto, segundo;
    new agora = gettime(hora, minuto, segundo);
    // Usa o instante da virada, nao o instante em que o timer atrasado executou.
    new virada = agora - minuto * 60 - segundo;
    for(new i = 0; i < MAX_PLAYERS; i++)
    {
        if(!IsPlayerConnected(i) || !VerificarLogin[i] || LoginPaydayIC[i] <= 0) continue;
        if(LoginPaydayIC[i] > virada - PAYDAY_MINIMO_SEG_IC) continue;

        new nivel = GetPlayerScore(i);
        if(nivel < 1) nivel = 1;
        if(nivel > XP_NIVEL_MAX_IC) nivel = XP_NIVEL_MAX_IC;
        new meta = nivel * XP_POR_NIVEL_IC;
        // Sem arquivo nao promete uma recompensa que nao pode ser salva.
        new conta[128];
        format(conta, sizeof(conta), PASTA_CONTAS, PlayerName(i));
        if(!DOF2_FileExists(conta))
        {
            SendClientMessage(i, 0xFF3333FF, "[PAYDAY] Nao foi possivel salvar seu XP; avise um administrador.");
            continue;
        }
        if(nivel == XP_NIVEL_MAX_IC && XPImperioIC[i] >= meta)
        {
            SendClientMessage(i, 0xFFD700FF, "[PAYDAY] Voce ja atingiu o limite de nivel e XP.");
            continue;
        }
        XPImperioIC[i]++;
        new bool:subiu = false;
        while(XPImperioIC[i] >= meta && nivel < XP_NIVEL_MAX_IC)
        {
            XPImperioIC[i] -= meta;
            nivel++;
            meta = nivel * XP_POR_NIVEL_IC;
            subiu = true;
        }
        if(XPImperioIC[i] > meta) XPImperioIC[i] = meta;
        SetPlayerScore(i, nivel);
        // Grava apenas a progressao imediatamente, sem mexer na posicao.
        DOF2_SetInt(conta, "XPImperio", XPImperioIC[i]);
        DOF2_SetInt(conta, "Level", nivel);
        DOF2_SaveFile();
        new mensagem[144];
        if(subiu) format(mensagem, sizeof(mensagem), "[PAYDAY] +1 XP! Voce subiu para o nivel %d. XP: %d/%d.", nivel, XPImperioIC[i], MetaXPImperioIC(i));
        else format(mensagem, sizeof(mensagem), "[PAYDAY] +1 XP! Nivel %d | XP: %d/%d.", nivel, XPImperioIC[i], meta);
        SendClientMessage(i, 0xFFD700FF, mensagem);
        if(HUD_Ativo[i]) EnviarHUDImperio(i, true);
    }
    return 1;
}

// TELEPORTE DO EDITOR - PARTE EM DESENVOLVIMENTO (NAO INSTALAR ISOLADO)
// Somente administra o teleporte de instancias do catalogo estatico.
#define EDITOR_MAPA_TOTAL (7158)
new const Float:EditorMapaPosIC[EDITOR_MAPA_TOTAL][3] = {
    {266.3216, 76.7117, 1001.2792},
    {266.2315, 78.4617, 1001.2792},
    {266.3216, 81.2017, 1001.2792},
    {266.2315, 82.9517, 1001.2792},
    {266.3216, 85.7017, 1001.2792},
    {266.2315, 87.4517, 1001.2792},
    {-690.4969, 77.0486, 1002.7951},
    {-689.2045, 71.8089, 1000.0807},
    {-689.5262, 77.3548, 1001.5476},
    {-687.5663, 70.6342, 1000.3262},
    {-691.6424, 79.5221, 1001.1815},
    {-689.5523, 76.7408, 1002.3495},
    {-689.3989, 73.4247, 1001.3588},
    {895.5280, 158.4310, 1001.7000},
    {884.5310, 167.4650, 1002.5800},
    {888.4430, 167.4650, 1002.5800},
    {887.3770, 155.2830, 999.9740},
    {887.3770, 158.6330, 999.9730},
    {887.3770, 163.0330, 999.9740},
    {884.4090, 159.3100, 1003.0700},
    {885.5790, 160.9310, 1001.2500},
    {895.3370, 152.7920, 1000.6400},
    {895.2860, 152.7810, 1000.9400},
    {898.7980, 159.2600, 1001.1400},
    {890.6640, 159.2600, 1001.1400},
    {895.2840, 162.0720, 1001.3200},
    {905.5520, 152.8260, 1000.4200},
    {905.7070, 160.2530, 1000.4200},
    {905.5980, 156.0960, 1003.0700},
    {890.1810, 163.1560, 1001.8400},
    {885.3610, 153.8660, 1001.4200},
    {895.1180, 157.0890, 1003.0700},
    {885.8330, 165.8610, 1001.8100},
    {905.7450, 157.0470, 1000.9500},
    {890.0780, 161.4690, 999.9740},
    {1230.1909, 158.5306, 1000.7574},
    {1061.7717, 159.6997, 999.3826},
    {670.0443, 122.8625, 1002.7774},
    {679.0780, 125.5466, 1002.7606},
    {678.0602, 121.6168, 1002.8643},
    {676.7530, 119.3262, 1003.2150},
    {892.0000, 23.0000, 1011.0000},
    {892.0000, 23.0000, 1011.0000},
    {892.0000, 23.0000, 1011.0000},
    {892.0000, 23.0000, 1011.0000},
    {892.0000, 23.0000, 1011.0000},
    {892.0000, 23.0000, 1011.0000},
    {23.0000, 892.0000, 1011.0000},
    {23.0000, 892.0000, 1011.0000},
    {23.0000, 892.0000, 1011.0000},
    {23.0000, 892.0000, 1011.0000},
    {23.0000, 892.0000, 1011.0000},
    {23.0000, 892.0000, 1011.0000},
    {23.0000, 892.0000, 1011.0000},
    {23.0000, 892.0000, 1011.0000},
    {23.0000, 892.0000, 1011.0000},
    {23.0000, 892.0000, 1011.0000},
    {23.0000, 892.0000, 1011.0000},
    {23.0000, 892.0000, 1011.0000},
    {23.0000, 892.0000, 1011.0000},
    {23.0000, 892.0000, 1011.0000},
    {23.0000, 892.0000, 1011.0000},
    {23.0000, 892.0000, 1011.0000},
    {23.0000, 892.0000, 1011.0000},
    {23.0000, 892.0000, 1011.0000},
    {93.0000, 1028.0000, 1011.0000},
    {93.0000, 1028.0000, 1011.0000},
    {93.0000, 1028.0000, 1011.0000},
    {93.0000, 1028.0000, 1011.0000},
    {93.0000, 1028.0000, 1011.0000},
    {93.0000, 1028.0000, 1011.0000},
    {93.0000, 1028.0000, 1011.0000},
    {93.0000, 1028.0000, 1011.0000},
    {1028.0000, 93.0000, 1011.0000},
    {1028.0000, 93.0000, 1011.0000},
    {1028.0000, 93.0000, 1011.0000},
    {1028.0000, 93.0000, 1011.0000},
    {1028.0000, 93.0000, 1011.0000},
    {1028.0000, 93.0000, 1011.0000},
    {1028.0000, 93.0000, 1011.0000},
    {1028.0000, 93.0000, 1011.0000},
    {829.0000, 469.0000, 1011.0000},
    {829.0000, 469.0000, 1011.0000},
    {829.0000, 469.0000, 1011.0000},
    {829.0000, 469.0000, 1011.0000},
    {829.0000, 469.0000, 1011.0000},
    {829.0000, 469.0000, 1011.0000},
    {829.0000, 469.0000, 1011.0000},
    {829.0000, 469.0000, 1011.0000},
    {469.0000, 829.0000, 1011.0000},
    {469.0000, 829.0000, 1011.0000},
    {469.0000, 829.0000, 1011.0000},
    {469.0000, 829.0000, 1011.0000},
    {469.0000, 829.0000, 1011.0000},
    {469.0000, 829.0000, 1011.0000},
    {469.0000, 829.0000, 1011.0000},
    {469.0000, 829.0000, 1011.0000},
    {469.0000, 829.0000, 1011.0000},
    {469.0000, 829.0000, 1011.0000},
    {469.0000, 829.0000, 1011.0000},
    {469.0000, 829.0000, 1011.0000},
    {469.0000, 829.0000, 1011.0000},
    {469.0000, 829.0000, 1011.0000},
    {12.0000, 2001.0000, 1011.0000},
    {12.0000, 2001.0000, 1011.0000},
    {12.0000, 2001.0000, 1011.0000},
    {12.0000, 2001.0000, 1011.0000},
    {12.0000, 2001.0000, 1011.0000},
    {2001.0000, 12.0000, 1011.0000},
    {2001.0000, 12.0000, 1011.0000},
    {2001.0000, 12.0000, 1011.0000},
    {2001.0000, 12.0000, 1011.0000},
    {2001.0000, 12.0000, 1011.0000},
    {832.0000, 13.0000, 1011.0000},
    {832.0000, 13.0000, 1011.0000},
    {832.0000, 13.0000, 1011.0000},
    {832.0000, 13.0000, 1011.0000},
    {832.0000, 13.0000, 1011.0000},
    {832.0000, 13.0000, 1011.0000},
    {1730.4581, 1135.2139, 2158.9202},
    {1730.4581, 1135.2139, 2158.9202},
    {1730.4581, 1135.2139, 2158.9202},
    {1730.4581, 1135.2139, 2158.9202},
    {1730.4581, 1135.2139, 2158.9202},
    {1730.4581, 1135.2139, 2158.9202},
    {1730.4581, 1135.2139, 2158.9202},
    {1730.4581, 1135.2139, 2158.9202},
    {1730.4581, 1135.2139, 2158.9202},
    {1730.4581, 1135.2139, 2158.9202},
    {1730.4581, 1135.2139, 2158.9202},
    {1730.4581, 1135.2139, 2158.9202},
    {1730.4581, 1135.2139, 2158.9202},
    {1730.4581, 1135.2139, 2158.9202},
    {1715.9343, 1132.8904, 2158.9202},
    {1720.7240, 1132.8904, 2158.9202},
    {1725.5077, 1132.8904, 2158.9202},
    {1735.0743, 1132.8904, 2158.9202},
    {1739.8564, 1132.8904, 2158.9202},
    {1744.6478, 1132.8904, 2158.9202},
    {1744.6478, 1132.8904, 2163.3298},
    {1739.8578, 1132.8904, 2163.3298},
    {1735.0732, 1132.8904, 2163.3298},
    {1730.2699, 1132.8904, 2163.3298},
    {1725.5067, 1132.8904, 2163.3298},
    {1720.7233, 1132.8904, 2163.3298},
    {1715.9336, 1132.8904, 2163.3298},
    {1719.8280, 1153.5054, 2163.3298},
    {1724.6088, 1153.5054, 2163.3298},
    {1729.3933, 1153.5054, 2163.3298},
    {1734.1593, 1153.5054, 2163.3298},
    {1738.9598, 1153.5054, 2163.3298},
    {1743.7433, 1153.5054, 2163.3298},
    {1748.5330, 1153.5054, 2163.3298},
    {1719.8265, 1153.5054, 2158.9194},
    {1724.6088, 1153.5054, 2158.9194},
    {1729.3933, 1153.5054, 2158.9194},
    {1734.1550, 1153.5054, 2158.9194},
    {1738.9598, 1153.5054, 2158.9194},
    {1743.7433, 1153.5054, 2158.9194},
    {1748.5330, 1153.5054, 2158.9194},
    {1719.9498, 1132.8517, 2158.9202},
    {1724.7418, 1132.8517, 2158.9202},
    {1729.5247, 1132.8517, 2158.9202},
    {1739.0907, 1132.8517, 2158.9202},
    {1743.8737, 1132.8517, 2158.9202},
    {1748.6666, 1132.8517, 2158.9202},
    {1744.5170, 1153.5271, 2158.9202},
    {1739.7244, 1153.5271, 2158.9202},
    {1734.9399, 1153.5271, 2158.9202},
    {1730.1403, 1153.5271, 2158.9202},
    {1725.3760, 1153.5271, 2158.9202},
    {1720.5928, 1153.5271, 2158.9202},
    {1715.8102, 1153.5271, 2158.9202},
    {1715.8093, 1153.5271, 2163.3582},
    {1720.5942, 1153.5271, 2163.3582},
    {1725.3774, 1153.5271, 2163.3582},
    {1730.1403, 1153.5271, 2163.3582},
    {1734.9424, 1153.5271, 2163.3582},
    {1739.7262, 1153.5271, 2163.3582},
    {1744.5165, 1153.5271, 2163.3582},
    {1748.6680, 1132.8562, 2163.3582},
    {1743.8772, 1132.8562, 2163.3582},
    {1739.0895, 1132.8562, 2163.3582},
    {1734.2866, 1132.8562, 2163.3582},
    {1729.5231, 1132.8562, 2163.3582},
    {1724.7393, 1132.8562, 2163.3582},
    {1719.9517, 1132.8562, 2163.3582},
    {1716.1754, 1134.8225, 2158.9202},
    {1719.5896, 1134.8225, 2158.9202},
    {1720.9574, 1134.8225, 2158.9202},
    {1724.3716, 1134.8225, 2158.9202},
    {1725.7406, 1134.8225, 2158.9202},
    {1729.1547, 1134.8225, 2158.9202},
    {1735.3123, 1134.8225, 2158.9202},
    {1738.7264, 1134.8225, 2158.9202},
    {1740.0922, 1134.8225, 2158.9202},
    {1743.5062, 1134.8225, 2158.9202},
    {1744.8840, 1134.8225, 2158.9202},
    {1748.2981, 1134.8225, 2158.9202},
    {1744.8840, 1134.8225, 2163.3455},
    {1748.2981, 1134.8225, 2163.3455},
    {1740.0945, 1134.8225, 2163.3455},
    {1743.5087, 1134.8225, 2163.3455},
    {1735.3080, 1134.8225, 2163.3455},
    {1738.7222, 1134.8225, 2163.3455},
    {1730.5116, 1134.8225, 2163.3455},
    {1733.9258, 1134.8225, 2163.3455},
    {1725.7432, 1134.8225, 2163.3455},
    {1729.1572, 1134.8225, 2163.3455},
    {1720.9590, 1134.8225, 2163.3455},
    {1724.3732, 1134.8225, 2163.3455},
    {1716.1740, 1134.8225, 2163.3455},
    {1719.5880, 1134.8225, 2163.3455},
    {1719.5880, 1151.5680, 2163.3455},
    {1716.1740, 1151.5680, 2163.3455},
    {1724.3751, 1151.5680, 2163.3455},
    {1720.9609, 1151.5680, 2163.3455},
    {1729.1510, 1151.5680, 2163.3455},
    {1725.7368, 1151.5680, 2163.3455},
    {1733.9099, 1151.5680, 2163.3455},
    {1730.4957, 1151.5680, 2163.3455},
    {1738.7131, 1151.5680, 2163.3455},
    {1735.2991, 1151.5680, 2163.3455},
    {1743.5020, 1151.5680, 2163.3455},
    {1740.0879, 1151.5680, 2163.3455},
    {1748.2920, 1151.5680, 2163.3455},
    {1744.8779, 1151.5680, 2163.3455},
    {1748.2920, 1151.5680, 2158.9402},
    {1744.8779, 1151.5680, 2158.9402},
    {1743.5075, 1151.5680, 2158.9402},
    {1740.0934, 1151.5680, 2158.9402},
    {1738.7228, 1151.5680, 2158.9402},
    {1735.3087, 1151.5680, 2158.9402},
    {1733.9161, 1151.5680, 2158.9402},
    {1730.5020, 1151.5680, 2158.9402},
    {1729.1514, 1151.5680, 2158.9402},
    {1725.7373, 1151.5680, 2158.9402},
    {1724.3699, 1151.5680, 2158.9402},
    {1720.9557, 1151.5680, 2158.9402},
    {1719.5852, 1151.5680, 2158.9402},
    {1716.1710, 1151.5680, 2158.9402},
    {1730.4581, 1135.2139, 2158.9202},
    {90.0000, 1068.0000, 1011.0000},
    {90.0000, 1068.0000, 1011.0000},
    {90.0000, 1068.0000, 1011.0000},
    {90.0000, 1068.0000, 1011.0000},
    {90.0000, 1068.0000, 1011.0000},
    {90.0000, 1068.0000, 1011.0000},
    {90.0000, 1068.0000, 1011.0000},
    {90.0000, 1068.0000, 1011.0000},
    {90.0000, 1068.0000, 1011.0000},
    {90.0000, 1068.0000, 1011.0000},
    {90.0000, 1068.0000, 1011.0000},
    {90.0000, 1068.0000, 1011.0000},
    {1068.0000, 90.0000, 1011.0000},
    {285.0000, 745.0000, 1011.0000},
    {285.0000, 745.0000, 1011.0000},
    {285.0000, 745.0000, 1011.0000},
    {285.0000, 745.0000, 1011.0000},
    {285.0000, 745.0000, 1011.0000},
    {745.0000, 285.0000, 1011.0000},
    {745.0000, 285.0000, 1011.0000},
    {745.0000, 285.0000, 1011.0000},
    {745.0000, 285.0000, 1011.0000},
    {745.0000, 285.0000, 1011.0000},
    {-1277.0000, -165.0000, 1006.0000},
    {-1277.0000, -165.0000, 1006.0000},
    {-1277.0000, -165.0000, 1006.0000},
    {-1277.0000, -165.0000, 1006.0000},
    {-1277.0000, -165.0000, 1006.0000},
    {-1277.0000, -165.0000, 1006.0000},
    {-1277.0000, -165.0000, 1006.0000},
    {-1277.0000, -165.0000, 1006.0000},
    {-1277.0000, -165.0000, 1006.0000},
    {-1277.0000, -165.0000, 1006.0000},
    {-1277.0000, -165.0000, 1006.0000},
    {-1277.0000, -165.0000, 1006.0000},
    {-1277.0000, -165.0000, 1006.0000},
    {-1277.0000, -165.0000, 1006.0000},
    {-1167.0000, 883.0000, 1006.0000},
    {-1167.0000, 883.0000, 1006.0000},
    {-1167.0000, 883.0000, 1006.0000},
    {-1167.0000, 883.0000, 1006.0000},
    {-1167.0000, 883.0000, 1006.0000},
    {-1167.0000, 883.0000, 1006.0000},
    {-1167.0000, 883.0000, 1006.0000},
    {-1167.0000, 883.0000, 1006.0000},
    {-1167.0000, 883.0000, 1006.0000},
    {-1167.0000, 883.0000, 1006.0000},
    {-1167.0000, 883.0000, 1006.0000},
    {-1167.0000, 883.0000, 1006.0000},
    {-1167.0000, 883.0000, 1006.0000},
    {-1167.0000, 883.0000, 1006.0000},
    {-1167.0000, 883.0000, 1006.0000},
    {-1167.0000, 883.0000, 1006.0000},
    {-1167.0000, 883.0000, 1006.0000},
    {970.0000, -1020.0000, 1006.0000},
    {970.0000, -1020.0000, 1006.0000},
    {970.0000, -1020.0000, 1006.0000},
    {-1169.0000, -1097.0000, 1006.0000},
    {-1169.0000, -1097.0000, 1006.0000},
    {-1169.0000, -1097.0000, 1006.0000},
    {-1169.0000, -1097.0000, 1006.0000},
    {-1169.0000, -1097.0000, 1006.0000},
    {1368.0573, -1120.3018, 1394.0388},
    {1368.0573, -1120.3018, 1394.0388},
    {1368.0573, -1120.3018, 1394.0388},
    {1368.0573, -1120.3018, 1394.0388},
    {1368.0573, -1120.3018, 1394.0388},
    {1368.0573, -1120.3018, 1394.0388},
    {1368.0573, -1120.3018, 1394.0388},
    {1368.0573, -1120.3018, 1394.0388},
    {1368.0573, -1120.3018, 1394.0388},
    {1368.0573, -1120.3018, 1394.0388},
    {1368.0573, -1120.3018, 1394.0388},
    {1368.0573, -1120.3018, 1394.0388},
    {1368.0573, -1120.3018, 1394.0388},
    {1368.0573, -1120.3018, 1394.0388},
    {1368.0573, -1120.3018, 1394.0388},
    {1368.0573, -1120.3018, 1394.0388},
    {1368.0573, -1120.3018, 1394.0388},
    {1368.0573, -1120.3018, 1394.0388},
    {-1543.7618, -362.6338, 1834.8965},
    {-1543.7618, -362.6338, 1834.8965},
    {-1543.7618, -362.6338, 1834.8965},
    {-1543.7618, -362.6338, 1834.8965},
    {-1543.7618, -362.6338, 1834.8965},
    {-1543.7618, -362.6338, 1834.8965},
    {-1543.7618, -362.6338, 1834.8965},
    {-1543.7618, -362.6338, 1834.8965},
    {-1543.7618, -362.6338, 1834.8965},
    {1395.6476, -1340.8782, 1487.0940},
    {1395.6476, -1340.8782, 1487.0940},
    {1395.6476, -1340.8782, 1487.0940},
    {1395.6476, -1340.8782, 1487.0940},
    {1395.6476, -1340.8782, 1487.0940},
    {1395.6476, -1340.8782, 1487.0940},
    {1395.6476, -1340.8782, 1487.0940},
    {-1106.7053, 740.4282, 1925.7508},
    {-1106.7053, 740.4282, 1925.7508},
    {-1106.7053, 740.4282, 1925.7508},
    {-1106.7053, 740.4282, 1925.7508},
    {-1106.7053, 740.4282, 1925.7508},
    {-1106.7053, 740.4282, 1925.7508},
    {-1106.7053, 740.4282, 1925.7508},
    {1593.6426, -897.7100, 2066.1372},
    {1593.6426, -897.7100, 2066.1372},
    {1593.6426, -897.7100, 2066.1372},
    {1593.6426, -897.7100, 2066.1372},
    {1593.6426, -897.7100, 2066.1372},
    {1593.6426, -897.7100, 2066.1372},
    {1284.8749, 899.7666, 1054.0862},
    {1284.8749, 899.7666, 1054.0862},
    {1284.8749, 899.7666, 1054.0862},
    {1284.8749, 899.7666, 1054.0862},
    {1284.8749, 899.7666, 1054.0862},
    {1284.1495, 902.8211, 1054.0862},
    {1284.8749, 899.7666, 1054.0862},
    {235.4516, -1821.3164, 2004.6221},
    {235.4516, -1821.3164, 2004.6221},
    {235.4516, -1821.3164, 2004.6221},
    {235.4516, -1821.3164, 2004.6221},
    {235.4516, -1821.3164, 2004.6221},
    {235.4516, -1821.3164, 2004.6221},
    {235.4516, -1821.3164, 2004.6221},
    {235.4516, -1821.3164, 2004.6221},
    {235.4516, -1821.3164, 2004.6221},
    {235.4516, -1821.3164, 2004.6221},
    {235.4516, -1821.3164, 2004.6221},
    {235.4516, -1821.3164, 2004.6221},
    {235.4516, -1821.3164, 2004.6221},
    {1610.0000, 1084.0000, 1726.0000},
    {1610.0000, 1084.0000, 1726.0000},
    {1610.0000, 1084.0000, 1726.0000},
    {1610.0000, 1084.0000, 1726.0000},
    {1610.0000, 1084.0000, 1726.0000},
    {1610.0000, 1084.0000, 1726.0000},
    {1011.0370, -1598.6777, 1929.8668},
    {1011.0370, -1598.6777, 1929.8668},
    {1011.0370, -1598.6777, 1929.8668},
    {1011.0370, -1598.6777, 1929.8668},
    {1011.0370, -1598.6777, 1929.8668},
    {1011.0370, -1598.6777, 1929.8668},
    {1011.0370, -1598.6777, 1929.8668},
    {1011.0370, -1598.6777, 1929.8668},
    {1011.0370, -1598.6777, 1929.8668},
    {1011.0370, -1598.6777, 1929.8668},
    {1011.0370, -1598.6777, 1929.8668},
    {1011.0370, -1598.6777, 1929.8668},
    {1011.0370, -1598.6777, 1929.8668},
    {1011.0370, -1598.6777, 1929.8668},
    {1011.0370, -1598.6777, 1929.8668},
    {1011.0370, -1598.6777, 1929.8668},
    {1011.0370, -1598.6777, 1929.8668},
    {1011.0370, -1598.6777, 1929.8668},
    {1011.0370, -1598.6777, 1929.8668},
    {1011.0370, -1598.6777, 1929.8668},
    {1011.0370, -1598.6777, 1929.8668},
    {1011.0370, -1598.6777, 1929.8668},
    {-303.4116, 1297.3123, 1866.9639},
    {-303.4116, 1297.3123, 1866.9639},
    {-303.4116, 1297.3123, 1866.9639},
    {-303.4116, 1297.3123, 1866.9639},
    {-303.4116, 1297.3123, 1866.9639},
    {-303.4116, 1297.3123, 1866.9639},
    {-225.5057, 663.6421, 2025.2107},
    {-225.5057, 663.6421, 2025.2107},
    {-225.5057, 663.6421, 2025.2107},
    {-225.5057, 663.6421, 2025.2107},
    {-225.5057, 663.6421, 2025.2107},
    {-225.5057, 663.6421, 2025.2107},
    {-225.5057, 663.6421, 2025.2107},
    {-225.5057, 663.6421, 2025.2107},
    {-225.5057, 663.6421, 2025.2107},
    {-820.7909, -884.5606, 1967.4294},
    {-820.7909, -884.5606, 1967.4294},
    {-820.7909, -884.5606, 1967.4294},
    {-820.7909, -884.5606, 1967.4294},
    {-820.7909, -884.5606, 1967.4294},
    {-820.7909, -884.5606, 1967.4294},
    {-820.7909, -884.5606, 1967.4294},
    {-820.7909, -884.5606, 1967.4294},
    {-820.7909, -884.5606, 1967.4294},
    {71.3198, -1971.4968, 1975.4231},
    {71.3198, -1971.4968, 1975.4231},
    {71.3198, -1971.4968, 1975.4231},
    {71.3198, -1971.4968, 1975.4231},
    {71.3198, -1971.4968, 1975.4231},
    {71.3198, -1971.4968, 1975.4231},
    {71.3198, -1971.4968, 1975.4231},
    {71.3198, -1971.4968, 1975.4231},
    {-1505.0068, -26.8686, 1646.6431},
    {-1505.0068, -26.8686, 1646.6431},
    {-1505.0068, -26.8686, 1646.6431},
    {-1505.0068, -26.8686, 1646.6431},
    {-1505.0068, -26.8686, 1646.6431},
    {-1505.0068, -26.8686, 1646.6431},
    {-1114.7131, 872.9565, 2007.9896},
    {-1114.7131, 872.9565, 2007.9896},
    {-1114.7131, 872.9565, 2007.9896},
    {-1114.7131, 872.9565, 2007.9896},
    {-1114.7131, 872.9565, 2007.9896},
    {-1114.7131, 872.9565, 2007.9896},
    {1198.4902, 1974.5518, 2048.1856},
    {1198.4902, 1974.5518, 2048.1856},
    {1198.4902, 1974.5518, 2048.1856},
    {1198.4902, 1974.5518, 2048.1856},
    {1198.4902, 1974.5518, 2048.1856},
    {-647.6227, -2129.1636, 1958.1145},
    {-647.6227, -2129.1636, 1958.1145},
    {-647.6227, -2129.1636, 1958.1145},
    {-647.6227, -2129.1636, 1958.1145},
    {-647.6227, -2129.1636, 1958.1145},
    {-647.6227, -2129.1636, 1958.1145},
    {-647.6227, -2129.1636, 1958.1145},
    {1628.7778, -1138.9375, 1955.4814},
    {1628.7778, -1138.9375, 1955.4814},
    {1628.7778, -1138.9375, 1955.4814},
    {1628.7778, -1138.9375, 1955.4814},
    {-1072.9993, -1601.4849, 2011.5439},
    {-1072.9993, -1601.4849, 2011.5439},
    {-1072.9993, -1601.4849, 2011.5439},
    {-1072.9993, -1601.4849, 2011.5439},
    {-1072.9993, -1601.4849, 2011.5439},
    {1516.9404, 164.5311, 2147.6001},
    {1516.9404, 164.5311, 2147.6001},
    {1516.9404, 164.5311, 2147.6001},
    {1516.9404, 164.5311, 2147.6001},
    {894.6606, -2390.4639, 2070.8940},
    {894.6606, -2390.4639, 2070.8940},
    {894.6606, -2390.4639, 2070.8940},
    {894.6606, -2390.4639, 2070.8940},
    {894.6606, -2390.4639, 2070.8940},
    {894.6606, -2390.4639, 2070.8940},
    {2068.5781, -1067.0605, 2034.3105},
    {2068.5781, -1067.0605, 2034.3105},
    {2068.5781, -1067.0605, 2034.3105},
    {2068.5781, -1067.0605, 2034.3105},
    {2068.5781, -1067.0605, 2034.3105},
    {2068.5781, -1067.0605, 2034.3105},
    {2068.5781, -1067.0605, 2034.3105},
    {2068.5781, -1067.0605, 2034.3105},
    {2068.5781, -1067.0605, 2034.3105},
    {257.2263, -1155.2058, 2000.9707},
    {257.2263, -1155.2058, 2000.9707},
    {257.2263, -1155.2058, 2000.9707},
    {257.2263, -1155.2058, 2000.9707},
    {257.2263, -1155.2058, 2000.9707},
    {257.2263, -1155.2058, 2000.9707},
    {257.2263, -1155.2058, 2000.9707},
    {257.2263, -1155.2058, 2000.9707},
    {257.2263, -1155.2058, 2000.9707},
    {257.2263, -1155.2058, 2000.9707},
    {257.2263, -1155.2058, 2000.9707},
    {-1946.4634, -1841.3624, 2072.8852},
    {-1946.4634, -1841.3624, 2072.8852},
    {-1946.4634, -1841.3624, 2072.8852},
    {-1946.4634, -1841.3624, 2072.8852},
    {-1946.4634, -1841.3624, 2072.8852},
    {-1946.4634, -1841.3624, 2072.8852},
    {-2087.4936, -264.7634, 2008.0791},
    {-2087.4936, -264.7634, 2008.0791},
    {-2087.4936, -264.7634, 2008.0791},
    {-2087.4936, -264.7634, 2008.0791},
    {-2087.4936, -264.7634, 2008.0791},
    {2054.8369, -1082.5930, 1993.1947},
    {2054.8369, -1082.5930, 1993.1947},
    {2054.8369, -1082.5930, 1993.1947},
    {2054.8369, -1082.5930, 1993.1947},
    {2054.8369, -1082.5930, 1993.1947},
    {2054.8369, -1082.5930, 1993.1947},
    {2054.8369, -1082.5930, 1993.1947},
    {2054.8369, -1082.5930, 1993.1947},
    {2054.8369, -1082.5930, 1993.1947},
    {2054.8369, -1082.5930, 1993.1947},
    {2054.8369, -1082.5930, 1993.1947},
    {2054.8369, -1082.5930, 1993.1947},
    {2054.8369, -1082.5930, 1993.1947},
    {2054.8369, -1082.5930, 1993.1947},
    {2054.8369, -1082.5930, 1993.1947},
    {2054.8369, -1082.5930, 1993.1947},
    {2054.8369, -1082.5930, 1993.1947},
    {2054.8369, -1082.5930, 1993.1947},
    {2054.8369, -1082.5930, 1993.1947},
    {2054.8369, -1082.5930, 1993.1947},
    {2054.8369, -1082.5930, 1993.1947},
    {2054.8369, -1082.5930, 1993.1947},
    {2054.8369, -1082.5930, 1993.1947},
    {2054.8369, -1082.5930, 1993.1947},
    {2054.8369, -1082.5930, 1993.1947},
    {2054.8369, -1082.5930, 1993.1947},
    {2054.8369, -1082.5930, 1993.1947},
    {2054.8369, -1082.5930, 1993.1947},
    {2054.8369, -1082.5930, 1993.1947},
    {2054.8369, -1082.5930, 1993.1947},
    {2054.8369, -1082.5930, 1993.1947},
    {2054.8369, -1082.5930, 1993.1947},
    {1490.9658, 987.1255, 1861.0015},
    {1490.9658, 987.1255, 1861.0015},
    {1490.9658, 987.1255, 1861.0015},
    {1490.9658, 987.1255, 1861.0015},
    {1490.9658, 987.1255, 1861.0015},
    {1490.9658, 987.1255, 1861.0015},
    {1490.9658, 987.1255, 1861.0015},
    {1490.9658, 987.1255, 1861.0015},
    {292.2863, -2499.7112, 2102.2371},
    {292.2863, -2499.7112, 2102.2371},
    {292.2863, -2499.7112, 2102.2371},
    {292.2863, -2499.7112, 2102.2371},
    {745.0000, 285.0000, 1011.0000},
    {2001.0000, 12.0000, 1011.0000},
    {-1169.0000, -1097.0000, 1006.0000},
    {12.0000, 2001.0000, 1011.0000},
    {285.0000, 745.0000, 1011.0000},
    {-1277.0000, -165.0000, 1006.0000},
    {-1277.0000, -165.0000, 1006.0000},
    {-1277.0000, -165.0000, 1006.0000},
    {-1277.0000, -165.0000, 1006.0000},
    {-1167.0000, 883.0000, 1006.0000},
    {-1167.0000, 883.0000, 1006.0000},
    {-1167.0000, 883.0000, 1006.0000},
    {-1167.0000, 883.0000, 1006.0000},
    {1730.4581, 1135.2139, 2158.9202},
    {1730.4581, 1135.2139, 2158.9202},
    {1730.4581, 1135.2139, 2158.9202},
    {1730.4581, 1135.2139, 2158.9202},
    {832.0000, 13.0000, 1011.0000},
    {-1949.3936, -1528.3079, 1795.0376},
    {-1949.3936, -1528.3079, 1795.0376},
    {-1949.3936, -1528.3079, 1795.0376},
    {-1949.3936, -1528.3079, 1795.0376},
    {-1949.3936, -1528.3079, 1795.0376},
    {-1949.3936, -1528.3079, 1795.0376},
    {-1949.3936, -1528.3079, 1795.0376},
    {-1949.3936, -1528.3079, 1795.0376},
    {-1949.3936, -1528.3079, 1795.0376},
    {-1949.3936, -1528.3079, 1795.0376},
    {-1949.3936, -1528.3079, 1795.0376},
    {-1949.3936, -1528.3079, 1795.0376},
    {-1949.3936, -1528.3079, 1795.0376},
    {-1949.3936, -1528.3079, 1795.0376},
    {-1949.3936, -1528.3079, 1795.0376},
    {-1949.3936, -1528.3079, 1795.0376},
    {-1949.3936, -1528.3079, 1795.0376},
    {1069.7436, -348.7156, 1854.5798},
    {1069.7436, -348.7156, 1854.5798},
    {1069.7436, -348.7156, 1854.5798},
    {1069.7436, -348.7156, 1854.5798},
    {1069.7436, -348.7156, 1854.5798},
    {1069.7436, -348.7156, 1854.5798},
    {-287.1455, -1146.4338, 1864.8927},
    {-287.1455, -1146.4338, 1864.8927},
    {-287.1455, -1146.4338, 1864.8927},
    {-287.1455, -1146.4338, 1864.8927},
    {-287.1455, -1146.4338, 1864.8927},
    {-287.1455, -1146.4338, 1864.8927},
    {-287.1455, -1146.4338, 1864.8927},
    {800.1455, -1646.4338, 1898.8927},
    {800.1455, -1646.4338, 1898.8927},
    {800.1455, -1646.4338, 1898.8927},
    {800.1455, -1646.4338, 1898.8927},
    {800.1455, -1646.4338, 1898.8927},
    {800.1455, -1646.4338, 1898.8927},
    {800.1455, -1646.4338, 1898.8927},
    {-465.9565, -1522.5796, 2019.1951},
    {-465.9565, -1522.5796, 2019.1951},
    {-465.9565, -1522.5796, 2019.1951},
    {-465.9565, -1522.5796, 2019.1951},
    {-1751.9541, 322.3633, 1937.6084},
    {-1751.9541, 322.3633, 1937.6084},
    {-1751.9541, 322.3633, 1937.6084},
    {-1751.9541, 322.3633, 1937.6084},
    {-1751.9541, 322.3633, 1937.6084},
    {-1751.9541, 322.3633, 1937.6084},
    {-1751.9541, 322.3633, 1937.6084},
    {-1751.9541, 322.3633, 1937.6084},
    {-1751.9541, 322.3633, 1937.6084},
    {-1751.9541, 322.3633, 1937.6084},
    {-1751.9541, 322.3633, 1937.6084},
    {-1016.3662, -1595.4700, 1725.5627},
    {-1016.3662, -1595.4700, 1725.5627},
    {-1016.3662, -1595.4700, 1725.5627},
    {-1016.3662, -1595.4700, 1725.5627},
    {-1016.3662, -1595.4700, 1725.5627},
    {-1016.3662, -1595.4700, 1725.5627},
    {-1016.3662, -1595.4700, 1725.5627},
    {-1016.3662, -1595.4700, 1725.5627},
    {1710.8192, -307.8477, 1884.0723},
    {1710.8192, -307.8477, 1884.0723},
    {1710.8192, -307.8477, 1884.0723},
    {1710.8192, -307.8477, 1884.0723},
    {1710.8192, -307.8477, 1884.0723},
    {1710.8192, -307.8477, 1884.0723},
    {1710.8192, -307.8477, 1884.0723},
    {1710.8192, -307.8477, 1884.0723},
    {1710.8192, -307.8477, 1884.0723},
    {1710.8192, -307.8477, 1884.0723},
    {1710.8192, -307.8477, 1884.0723},
    {1694.8936, -363.2334, 1622.8452},
    {1694.8936, -363.2334, 1622.8452},
    {1694.8936, -363.2334, 1622.8452},
    {1694.8936, -363.2334, 1622.8452},
    {1694.8936, -363.2334, 1622.8452},
    {1694.8936, -363.2334, 1622.8452},
    {1694.8936, -363.2334, 1622.8452},
    {1694.8936, -363.2334, 1622.8452},
    {1694.8936, -363.2334, 1622.8452},
    {-154.4300, 1827.5689, 2014.1641},
    {-154.4300, 1827.5689, 2014.1641},
    {-154.4300, 1827.5689, 2014.1641},
    {-154.4300, 1827.5689, 2014.1641},
    {-154.4300, 1827.5689, 2014.1641},
    {-154.4300, 1827.5689, 2014.1641},
    {-154.4300, 1827.5689, 2014.1641},
    {-154.4300, 1827.5689, 2014.1641},
    {-154.4300, 1827.5689, 2014.1641},
    {-154.4300, 1827.5689, 2014.1641},
    {-154.4300, 1827.5689, 2014.1641},
    {-154.4300, 1827.5689, 2014.1641},
    {-154.4300, 1827.5689, 2014.1641},
    {-154.4300, 1827.5689, 2014.1641},
    {-154.4300, 1827.5689, 2014.1641},
    {-154.4300, 1827.5689, 2014.1641},
    {-154.4300, 1827.5689, 2014.1641},
    {-154.4300, 1827.5689, 2014.1641},
    {-154.4300, 1827.5689, 2014.1641},
    {-154.4300, 1827.5689, 2014.1641},
    {-154.4300, 1827.5689, 2014.1641},
    {-154.4300, 1827.5689, 2014.1641},
    {-154.4300, 1827.5689, 2014.1641},
    {-154.4300, 1827.5689, 2014.1641},
    {-154.4300, 1827.5689, 2014.1641},
    {-154.4300, 1827.5689, 2014.1641},
    {-154.4300, 1827.5689, 2014.1641},
    {-154.4300, 1827.5689, 2014.1641},
    {-154.4300, 1827.5689, 2014.1641},
    {-154.4300, 1827.5689, 2014.1641},
    {-154.4300, 1827.5689, 2014.1641},
    {-154.4300, 1827.5689, 2014.1641},
    {-154.4300, 1827.5689, 2014.1641},
    {-154.4300, 1827.5689, 2014.1641},
    {-154.4300, 1827.5689, 2014.1641},
    {-154.4300, 1827.5689, 2014.1641},
    {-154.4300, 1827.5689, 2014.1641},
    {-154.4300, 1827.5689, 2014.1641},
    {-154.4300, 1827.5689, 2014.1641},
    {1130.7955, 847.8820, 1795.5933},
    {1130.7955, 847.8820, 1795.5933},
    {1130.7955, 847.8820, 1795.5933},
    {1130.7955, 847.8820, 1795.5933},
    {1130.7955, 847.8820, 1795.5933},
    {1130.7955, 847.8820, 1795.5933},
    {1130.7955, 847.8820, 1795.5933},
    {1130.7955, 847.8820, 1795.5933},
    {1130.7955, 847.8820, 1795.5933},
    {1130.7955, 847.8820, 1795.5933},
    {-1593.6276, 784.1465, 1788.9392},
    {-1593.6276, 784.1465, 1788.9392},
    {-1593.6276, 784.1465, 1788.9392},
    {-1593.6276, 784.1465, 1788.9392},
    {-1593.6276, 784.1465, 1788.9392},
    {-1593.6276, 784.1465, 1788.9392},
    {-1000.7620, -1959.8603, 2005.8906},
    {-1000.7620, -1959.8603, 2005.8906},
    {-1000.7620, -1959.8603, 2005.8906},
    {-1000.7620, -1959.8603, 2005.8906},
    {-1000.7620, -1959.8603, 2005.8906},
    {-1000.7620, -1959.8603, 2005.8906},
    {2104.9932, 123.5713, 1958.8603},
    {2104.9932, 123.5713, 1958.8603},
    {2104.9932, 123.5713, 1958.8603},
    {2104.9932, 123.5713, 1958.8603},
    {2104.9932, 123.5713, 1958.8603},
    {2104.9932, 123.5713, 1958.8603},
    {1389.0000, 402.0000, 19.0000},
    {1389.0000, 394.0000, 20.0000},
    {1216.0000, -228.0000, 12.0000},
    {1399.0000, -260.0000, 14.0000},
    {1536.0000, -180.0000, 8.0000},
    {1858.0000, -148.0000, -16.0000},
    {1926.0000, -134.0000, -18.0000},
    {1212.0000, -3.0000, 27.0000},
    {1395.0000, 36.0000, 33.0000},
    {1609.0000, -3.0000, 25.0000},
    {1819.0000, 3.0000, 13.0000},
    {1965.0000, 9.0000, -12.0000},
    {999.0000, 243.0000, 49.0000},
    {1170.0000, 224.0000, 40.0000},
    {1436.0000, 238.0000, 29.0000},
    {1597.0000, 240.0000, 33.0000},
    {1816.0000, 241.0000, 10.0000},
    {2001.0000, 247.0000, -12.0000},
    {990.0000, 490.0000, -3.0000},
    {1184.0000, 554.0000, -2.0000},
    {1451.0000, 384.0000, 19.0000},
    {1606.0000, 403.0000, -4.0000},
    {1804.0000, 398.0000, -13.0000},
    {2004.0000, 433.0000, -20.0000},
    {1447.0000, 460.0000, -5.0000},
    {1062.0000, 488.0000, 59.0000},
    {1322.0000, 187.0000, 20.0000},
    {1163.0000, -105.0000, 24.0000},
    {1103.0000, -64.0000, 49.0000},
    {931.0000, -106.0000, 15.0000},
    {465.0000, 19.0000, 23.0000},
    {698.0000, -83.0000, 40.0000},
    {917.0000, -61.0000, 52.0000},
    {412.0000, -303.0000, 9.0000},
    {121.0000, -361.0000, 0.0000},
    {23.0000, -218.0000, 3.0000},
    {308.0000, -176.0000, 1.0000},
    {379.0000, 157.0000, -17.0000},
    {600.0000, 170.0000, 28.0000},
    {800.0000, 203.0000, 49.0000},
    {446.0000, 294.0000, -12.0000},
    {599.0000, 324.0000, -3.0000},
    {811.0000, 351.0000, 11.0000},
    {154.0000, 92.0000, -22.0000},
    {76.0000, -59.0000, 2.0000},
    {183.0000, -123.0000, 1.0000},
    {101.0000, -174.0000, 2.0000},
    {-72.0000, -485.0000, -25.0000},
    {-123.0000, -285.0000, 3.0000},
    {3.0000, -332.0000, 3.0000},
    {-283.0000, -285.0000, 0.0000},
    {-450.0000, -429.0000, -21.0000},
    {-455.0000, -184.0000, 20.0000},
    {-368.0000, 75.0000, 31.0000},
    {-156.0000, -31.0000, 3.0000},
    {-100.0000, 169.0000, -17.0000},
    {-713.0000, -272.0000, 8.0000},
    {-716.0000, -138.0000, 60.0000},
    {-877.0000, -167.0000, 5.0000},
    {-792.0000, 66.0000, 13.0000},
    {-580.0000, 64.0000, 39.0000},
    {-593.0000, 111.0000, 40.0000},
    {-635.0000, 248.0000, -12.0000},
    {-354.0000, 258.0000, -16.0000},
    {614.0000, -205.0000, 13.0000},
    {677.0000, -194.0000, 0.0000},
    {786.0000, -160.0000, -1.0000},
    {264.0000, -268.0000, 2.0000},
    {253.0000, -276.0000, 3.0000},
    {267.0000, -287.0000, 3.0000},
    {262.0000, -304.0000, 3.0000},
    {242.0000, -286.0000, 3.0000},
    {255.0000, -290.0000, 3.0000},
    {243.0000, -300.0000, 3.0000},
    {227.0000, -301.0000, 3.0000},
    {236.0000, -310.0000, 3.0000},
    {101.0000, -365.0000, 4.0000},
    {0.0000, 0.0000, -20.0000},
    {-124.0000, -197.0000, 1.0000},
    {-198.0000, -183.0000, 2.0000},
    {-303.0000, -210.0000, 2.0000},
    {-781.0000, -226.0000, 52.0000},
    {-199.0000, 247.0000, 12.0000},
    {1263.0000, 392.0000, 19.0000},
    {1637.0000, 39.0000, 35.0000},
    {-28.0000, 164.0000, 5.0000},
    {-128.0000, -179.0000, 5.0000},
    {1305.0000, 517.0000, -2.0000},
    {1330.0000, 438.0000, 21.0000},
    {1376.0000, 371.0000, 19.0000},
    {1004.0000, 426.0000, 29.0000},
    {1336.0000, 113.0000, 37.0000},
    {1195.0000, 283.0000, 20.0000},
    {785.0000, -95.0000, 30.0000},
    {1496.0000, 412.0000, 20.0000},
    {1685.0000, 375.0000, 19.0000},
    {1379.0000, 243.0000, 20.0000},
    {1242.0000, 122.0000, 26.0000},
    {1610.0000, 121.0000, 28.0000},
    {995.0000, 410.0000, 21.0000},
    {1251.0000, 509.0000, 20.0000},
    {1275.0000, 425.0000, 28.0000},
    {1130.0000, 322.0000, 22.0000},
    {1249.0000, 293.0000, 19.0000},
    {1273.0000, 322.0000, 19.0000},
    {1329.0000, 388.0000, 19.0000},
    {1336.0000, 267.0000, 19.0000},
    {1253.0000, 214.0000, 20.0000},
    {1334.0000, 156.0000, 31.0000},
    {807.0000, -48.0000, 48.0000},
    {442.0000, -133.0000, 19.0000},
    {642.0000, -138.0000, 27.0000},
    {-27.0000, -287.0000, 1.0000},
    {209.0000, -318.0000, 1.0000},
    {208.0000, -246.0000, 1.0000},
    {248.0000, -141.0000, 1.0000},
    {308.0000, -186.0000, 1.0000},
    {308.0000, -106.0000, 1.0000},
    {595.0000, 266.0000, 17.0000},
    {814.0000, 343.0000, 21.0000},
    {352.0000, 122.0000, 5.0000},
    {121.0000, 98.0000, 2.0000},
    {173.0000, -96.0000, 1.0000},
    {208.0000, -11.0000, 1.0000},
    {158.0000, -176.0000, 1.0000},
    {-49.0000, -198.0000, 1.0000},
    {-59.0000, -399.0000, 1.0000},
    {13.0000, -395.0000, 1.0000},
    {-376.0000, -338.0000, 26.0000},
    {-280.0000, -216.0000, 1.0000},
    {-293.0000, -84.0000, 3.0000},
    {-302.0000, -174.0000, 1.0000},
    {-294.0000, -194.0000, 1.0000},
    {-192.0000, -169.0000, 1.0000},
    {-624.0000, -258.0000, 57.0000},
    {-824.0000, -156.0000, 53.0000},
    {-777.0000, 65.0000, 37.0000},
    {-241.0000, 139.0000, 6.0000},
    {-94.0000, 193.0000, 7.0000},
    {1362.0000, -163.0000, 25.0000},
    {293.0000, -354.0000, 1.0000},
    {-650.0000, 238.0000, 2.0000},
    {-456.0000, 281.0000, 2.0000},
    {483.0000, 206.0000, 12.0000},
    {-197.0000, -314.0000, 1.0000},
    {-299.0000, 260.0000, 7.0000},
    {78.0000, -210.0000, 1.0000},
    {121.0000, -355.0000, 1.0000},
    {432.0000, -299.0000, 6.0000},
    {511.0000, 120.0000, 25.0000},
    {533.0000, -43.0000, 40.0000},
    {1076.0000, 529.0000, 21.0000},
    {1106.0000, 368.0000, 26.0000},
    {1143.0000, 387.0000, 38.0000},
    {1085.0000, 436.0000, 48.0000},
    {1162.0000, 448.0000, 42.0000},
    {1775.0000, 164.0000, 23.0000},
    {1794.0000, 306.0000, 18.0000},
    {1647.0000, 26.0000, 26.0000},
    {1520.0000, -120.0000, 20.0000},
    {1447.0000, 185.0000, 23.0000},
    {1364.0000, 20.0000, 32.0000},
    {1228.0000, -15.0000, 37.0000},
    {1193.0000, 295.0000, 19.0000},
    {1100.0000, 516.0000, -155.0000},
    {1098.0000, 518.0000, 126.0000},
    {458.0000, 12.0000, 65.0000},
    {664.0000, 42.0000, 117.0000},
    {865.0000, 72.0000, 153.0000},
    {1068.0000, 57.0000, 155.0000},
    {1342.0000, 52.0000, 101.0000},
    {1438.0000, -54.0000, 88.0000},
    {1104.0000, 507.0000, 72.0000},
    {1227.0000, 490.0000, 51.0000},
    {1399.0000, 413.0000, 22.0000},
    {1391.0000, 389.0000, 23.0000},
    {1354.0000, 343.0000, 24.0000},
    {1380.0000, 350.0000, 22.0000},
    {1374.0000, 334.0000, 21.0000},
    {1385.0000, 305.0000, 23.0000},
    {1419.0000, 248.0000, 22.0000},
    {1327.0000, 272.0000, 28.0000},
    {1373.0000, 251.0000, 26.0000},
    {1272.0000, 293.0000, 23.0000},
    {1291.0000, 295.0000, 24.0000},
    {1242.0000, 309.0000, 24.0000},
    {1253.0000, 228.0000, 25.0000},
    {1317.0000, 214.0000, 23.0000},
    {1355.0000, 196.0000, 23.0000},
    {1306.0000, 346.0000, 22.0000},
    {1263.0000, 370.0000, 24.0000},
    {1319.0000, 395.0000, 24.0000},
    {1381.0000, 421.0000, 24.0000},
    {1209.0000, 247.0000, 22.0000},
    {1410.0000, 310.0000, 21.0000},
    {208.0000, -246.0000, 8.0000},
    {273.0000, -239.0000, 6.0000},
    {257.0000, -166.0000, 6.0000},
    {302.0000, -193.0000, 4.0000},
    {308.0000, -119.0000, 4.0000},
    {308.0000, -94.0000, 4.0000},
    {258.0000, -94.0000, 4.0000},
    {258.0000, -119.0000, 4.0000},
    {322.0000, -34.0000, 5.0000},
    {302.0000, 3.0000, 3.0000},
    {267.0000, 21.0000, 6.0000},
    {286.0000, 34.0000, 4.0000},
    {314.0000, 21.0000, 6.0000},
    {304.0000, 43.0000, 4.0000},
    {324.0000, 53.0000, 5.0000},
    {335.0000, 34.0000, 8.0000},
    {347.0000, 63.0000, 5.0000},
    {166.0000, -35.0000, 7.0000},
    {212.0000, 16.0000, 6.0000},
    {251.0000, -32.0000, 3.0000},
    {271.0000, -49.0000, 4.0000},
    {251.0000, -58.0000, 6.0000},
    {296.0000, -49.0000, 4.0000},
    {202.0000, -107.0000, 5.0000},
    {167.0000, -107.0000, 5.0000},
    {93.0000, -164.0000, 5.0000},
    {94.0000, -188.0000, 4.0000},
    {112.0000, -188.0000, 4.0000},
    {159.0000, -176.0000, 6.0000},
    {76.0000, -303.0000, 15.0000},
    {-132.0000, -93.0000, 7.0000},
    {-85.0000, -102.0000, 7.0000},
    {-91.0000, -38.0000, 8.0000},
    {-96.0000, 4.0000, 7.0000},
    {-61.0000, 47.0000, 7.0000},
    {-43.0000, 42.0000, 8.0000},
    {-61.0000, -37.0000, 14.0000},
    {-120.0000, -77.0000, 15.0000},
    {-15.0000, 69.0000, 7.0000},
    {-69.0000, 87.0000, 7.0000},
    {-59.0000, 111.0000, 14.0000},
    {208.0000, -46.0000, 6.0000},
    {208.0000, -178.0000, 9.0000},
    {-314.0000, -206.0000, 4.0000},
    {361.0000, -96.0000, 4.0000},
    {145.4740, -333.2510, 4.0000},
    {161.6950, -333.2510, 4.0000},
    {178.0580, -333.2510, 4.0000},
    {299.1680, -162.4120, 4.0650},
    {299.1680, -162.4120, 4.0650},
    {316.5450, -162.4120, 4.0650},
    {316.5450, -162.4120, 4.0650},
    {1046.0000, 429.0000, 52.0000},
    {1106.0000, 391.0000, 52.0000},
    {1115.0000, 386.0000, 49.0000},
    {1119.0000, 387.0000, 46.0000},
    {1119.0000, 367.0000, 28.0000},
    {1069.0000, 381.0000, 25.0000},
    {1016.0000, 444.0000, 22.0000},
    {1060.0000, 397.0000, 40.0000},
    {1018.0000, 383.0000, 22.0000},
    {1028.0000, 422.0000, 25.0000},
    {1042.0000, 424.0000, 28.0000},
    {1089.0000, 420.0000, 31.0000},
    {1095.0000, 418.0000, 37.0000},
    {1046.0000, 469.0000, 52.0000},
    {1048.0000, 442.0000, 49.0000},
    {1048.0000, 440.0000, 46.0000},
    {1091.0000, 419.0000, 34.0000},
    {1099.0000, 419.0000, 40.0000},
    {1096.0000, 420.0000, 43.0000},
    {1127.0000, 351.0000, 30.0000},
    {1123.0000, 348.0000, 27.0000},
    {1073.0000, 364.0000, 24.0000},
    {1073.0000, 364.0000, 21.0000},
    {1142.0000, 349.0000, 33.0000},
    {1115.0000, 350.0000, 39.0000},
    {1152.0000, 345.0000, 36.0000},
    {1160.0000, 331.0000, 24.0000},
    {1160.0000, 329.0000, 19.0000},
    {1190.0000, 347.0000, 39.0000},
    {1295.0000, 418.0000, 20.0000},
    {1245.0000, 397.0000, 24.0000},
    {1256.0000, 396.0000, 19.0000},
    {1261.0000, 418.0000, 33.0000},
    {1265.0000, 415.0000, 30.0000},
    {1243.0000, 397.0000, 27.0000},
    {1239.0000, 432.0000, 27.0000},
    {1209.0000, 394.0000, 33.0000},
    {1148.0000, 408.0000, 36.0000},
    {1239.0000, 432.0000, 30.0000},
    {1228.0000, 375.0000, 30.0000},
    {1233.0000, 432.0000, 33.0000},
    {1130.0000, 432.0000, 45.0000},
    {1133.0000, 432.0000, 42.0000},
    {1121.0000, 435.0000, 48.0000},
    {1118.0000, 439.0000, 51.0000},
    {1099.0000, 442.0000, 57.0000},
    {1109.0000, 441.0000, 54.0000},
    {1092.0000, 445.0000, 60.0000},
    {1138.0000, 422.0000, 39.0000},
    {1229.0000, 440.0000, 39.0000},
    {1231.0000, 435.0000, 36.0000},
    {1229.0000, 442.0000, 42.0000},
    {1284.0000, 203.0000, 22.0000},
    {1282.0000, 193.0000, 21.0000},
    {1282.0000, 190.0000, 21.0000},
    {1291.0000, 211.0000, 19.0000},
    {1313.0000, 196.0000, 20.0000},
    {1297.0000, 191.0000, 21.0000},
    {1291.0000, 186.0000, 24.0000},
    {1308.0000, 181.0000, 21.0000},
    {1321.0000, 189.0000, 23.0000},
    {1295.0000, 187.0000, 22.0000},
    {1332.0000, 181.0000, 23.0000},
    {1332.0000, 170.0000, 25.0000},
    {1344.0000, 176.0000, 21.0000},
    {1320.0000, 178.0000, 21.0000},
    {1347.0000, 164.0000, 28.0000},
    {1353.0000, 169.0000, 25.0000},
    {1265.0000, 119.0000, 25.0000},
    {1261.0000, 116.0000, 28.0000},
    {1265.0000, 118.0000, 21.0000},
    {1259.0000, 113.0000, 31.0000},
    {1255.0000, 110.0000, 34.0000},
    {1250.0000, 128.0000, 25.0000},
    {1255.0000, 96.0000, 40.0000},
    {1255.0000, 104.0000, 37.0000},
    {1300.0000, 133.0000, 30.0000},
    {1283.0000, 129.0000, 31.0000},
    {1274.0000, 127.0000, 30.0000},
    {1298.0000, 133.0000, 25.0000},
    {1274.0000, 124.0000, 26.0000},
    {1311.0000, 135.0000, 39.0000},
    {1305.0000, 133.0000, 33.0000},
    {1346.0000, 145.0000, 42.0000},
    {1321.0000, 141.0000, 17.0000},
    {1368.0000, 163.0000, 25.0000},
    {1374.0000, 160.0000, 20.0000},
    {1312.0000, 136.0000, 36.0000},
    {1364.0000, 157.0000, 33.0000},
    {1355.0000, 149.0000, 45.0000},
    {1328.0000, 145.0000, 36.0000},
    {1319.0000, 139.0000, 48.0000},
    {1366.0000, 158.0000, 30.0000},
    {1391.0000, 154.0000, 39.0000},
    {1396.0000, 149.0000, 49.0000},
    {1359.0000, 141.0000, 36.0000},
    {1366.0000, 155.0000, 32.0000},
    {1391.0000, 155.0000, 36.0000},
    {1433.0000, 128.0000, 25.0000},
    {1421.0000, 129.0000, 36.0000},
    {1418.0000, 146.0000, 38.0000},
    {1418.0000, 156.0000, 35.0000},
    {1425.0000, 136.0000, 28.0000},
    {1389.0000, 179.0000, 31.0000},
    {1402.0000, 145.0000, 51.0000},
    {1398.0000, 142.0000, 54.0000},
    {1291.0000, 132.0000, 32.0000},
    {1299.0000, 136.0000, 29.0000},
    {1289.0000, 190.0000, 21.0000},
    {1111.0000, 346.0000, 21.0000},
    {1048.0000, 366.0000, 27.0000},
    {1036.0000, 363.0000, 24.0000},
    {1116.0000, 351.0000, 27.0000},
    {1118.0000, 356.0000, 24.0000},
    {1076.0000, 376.0000, 24.0000},
    {1203.0000, 338.0000, 30.0000},
    {1112.0000, 348.0000, 20.0000},
    {1118.0000, 353.0000, 23.0000},
    {1114.0000, 350.0000, 30.0000},
    {1219.0000, 457.0000, 36.0000},
    {1240.0000, 424.0000, 30.0000},
    {1245.0000, 423.0000, 27.0000},
    {1221.0000, 415.0000, 33.0000},
    {1225.0000, 453.0000, 42.0000},
    {1043.0000, 456.0000, 49.0000},
    {1264.0000, 136.0000, 27.0000},
    {1391.0000, 144.0000, 46.0000},
    {1271.0000, 141.0000, 31.0000},
    {1268.0000, 164.0000, 24.0000},
    {1274.0000, 109.0000, 33.0000},
    {1290.0000, 137.0000, 37.0000},
    {1404.0000, 160.0000, 43.0000},
    {1397.0000, 164.0000, 40.0000},
    {1409.0000, 144.0000, 52.0000},
    {1380.0000, 186.0000, 28.0000},
    {1395.0000, 152.0000, 49.0000},
    {1277.0000, 126.0000, 34.0000},
    {1347.0000, 173.0000, 26.0000},
    {1404.0000, 156.0000, 46.0000},
    {1371.0000, 161.0000, 37.0000},
    {1251.0000, 77.0000, 36.0000},
    {1274.0000, 145.0000, 33.0000},
    {1255.0000, 137.0000, 36.0000},
    {1362.0000, 144.0000, 35.0000},
    {1245.0000, 69.0000, 39.0000},
    {1344.0000, 172.0000, 25.0000},
    {1345.0000, 169.0000, 20.0000},
    {1271.0000, 165.0000, 27.0000},
    {1293.0000, 215.0000, 15.0000},
    {1298.0000, 208.0000, 16.0000},
    {1310.0000, 134.0000, 46.0000},
    {1273.0000, 121.0000, 31.0000},
    {1306.0000, 128.0000, 34.0000},
    {1395.0000, 142.0000, 43.0000},
    {1303.0000, 129.0000, 43.0000},
    {1301.0000, 128.0000, 40.0000},
    {1322.0000, 134.0000, 37.0000},
    {1265.0000, 169.0000, 22.0000},
    {1340.0000, 149.0000, 33.0000},
    {1338.3026, 145.6339, 36.0000},
    {1260.0000, 159.0000, 31.0000},
    {1417.0000, 412.0000, 21.0000},
    {1420.0000, 294.0000, 21.0000},
    {1376.0000, 371.0000, 21.0000},
    {1431.0000, 365.0000, 27.0000},
    {1431.0000, 365.0000, 32.0000},
    {1477.1046, 353.3628, 21.2278},
    {1477.1046, 353.3625, 38.8466},
    {1438.0000, 153.0000, 24.0000},
    {1438.0000, 153.0000, 27.0000},
    {1431.0000, 365.0000, 36.0000},
    {1477.1046, 353.3628, 26.2278},
    {1477.1046, 353.3628, 31.9347},
    {1430.8088, 364.4484, 22.0000},
    {1416.7950, 325.4306, 21.0000},
    {1475.0000, 358.0000, 44.0000},
    {1415.0000, 334.0000, 23.0000},
    {1431.0000, 370.0000, 35.0000},
    {1443.0000, 154.0000, 30.0000},
    {1475.0000, 355.0000, 22.0000},
    {1475.0000, 355.0000, 27.0000},
    {1475.0000, 355.0000, 32.0000},
    {1475.0000, 355.0000, 36.0000},
    {1475.0000, 355.0000, 39.0000},
    {1475.0000, 355.0000, 42.0000},
    {1475.0000, 355.0000, 45.0000},
    {1429.0000, 365.0000, 22.0000},
    {1429.0000, 365.0000, 27.0000},
    {1429.0000, 365.0000, 32.0000},
    {1429.0000, 365.0000, 36.0000},
    {1415.0000, 327.0000, 21.0000},
    {1438.0000, 156.0000, 24.0000},
    {1438.0000, 156.0000, 27.0000},
    {1430.7423, 364.4567, 28.0000},
    {1477.0000, 353.0000, 33.0000},
    {1417.0000, 325.0000, 21.0000},
    {1436.0000, 154.0000, 25.0000},
    {1481.0000, 360.0000, 22.0000},
    {1481.0000, 360.0000, 27.0000},
    {1475.0000, 358.0000, 32.0000},
    {1475.0000, 358.0000, 36.0000},
    {1475.0000, 358.0000, 39.0000},
    {1475.0000, 358.0000, 42.0000},
    {1429.0000, 373.0000, 22.0000},
    {1429.0000, 373.0000, 27.0000},
    {1431.0000, 370.0000, 32.0000},
    {1415.0000, 334.0000, 21.0000},
    {1443.0000, 154.0000, 26.0000},
    {1481.0000, 360.0000, 18.0000},
    {1481.0000, 360.0000, 24.0000},
    {1481.0000, 360.0000, 29.0000},
    {1475.0000, 357.0000, 34.0000},
    {1475.0000, 357.0000, 37.0000},
    {1475.0000, 357.0000, 40.0000},
    {1429.0000, 373.0000, 18.0000},
    {1429.0000, 373.0000, 24.0000},
    {1429.0000, 373.0000, 29.0000},
    {1431.0000, 369.0000, 34.0000},
    {1414.0000, 334.0000, 18.0000},
    {1442.0000, 155.0000, 25.0000},
    {1426.0000, 358.0000, 27.0000},
    {1456.0000, 353.0000, 21.0000},
    {-548.6310, -153.3670, 75.8444},
    {-660.9630, -108.5630, 61.9724},
    {-688.6560, -190.5690, 64.3891},
    {1170.9400, -52.9957, 56.3053},
    {1256.7400, 3.5421, 36.0643},
    {1250.8300, -18.8766, 32.2944},
    {1272.5900, -77.0592, 35.5145},
    {1158.8200, -57.8062, 60.9276},
    {-783.3330, -127.8780, 63.6696},
    {-582.4630, -13.3090, 62.4238},
    {-574.3280, 19.5072, 59.5998},
    {-691.5290, 146.3500, 27.3872},
    {-224.9040, -345.8900, 5.9812},
    {379.6970, 156.8330, 5.2965},
    {-377.7250, -513.8600, 13.8813},
    {-633.5370, 14.6991, 57.1327},
    {-604.1010, -151.3730, 74.4254},
    {679.1280, 187.6640, 40.1375},
    {546.9500, 321.5200, 14.8776},
    {-457.3670, -382.9120, 14.8446},
    {1120.8300, -60.9850, 76.5082},
    {-478.4850, -115.6480, 63.2130},
    {425.3730, 86.4656, 22.8293},
    {304.3600, -327.0820, 2.4912},
    {-63.9840, -291.8940, 5.6319},
    {434.2730, 247.6870, 4.4410},
    {415.4360, 216.1870, 5.2447},
    {-44.9860, -291.8940, 5.6319},
    {-45.7943, -277.5860, 5.6319},
    {-64.7922, -277.5860, 5.6319},
    {953.1490, -80.9918, 69.4183},
    {1043.5500, -74.9598, 81.0324},
    {-594.2460, -122.7620, 68.5981},
    {730.9340, -105.2760, 24.4776},
    {1135.5600, -59.9009, 71.1456},
    {1264.7800, -13.9034, 33.7626},
    {306.9650, 141.6740, 2.1836},
    {322.5740, 107.7580, 2.6373},
    {529.2720, 174.6660, 21.2204},
    {343.5800, 138.6660, 4.0442},
    {-892.1770, -175.9190, 63.3414},
    {-899.0820, -210.6380, 63.5986},
    {427.8790, 198.5600, 8.6500},
    {440.8970, 273.0400, 2.8777},
    {601.6570, 163.1160, 37.7185},
    {-614.0340, -100.9520, 64.1642},
    {664.3890, 356.3750, 18.5240},
    {548.2080, 149.2160, 39.0181},
    {583.2670, 152.2470, 41.0882},
    {412.2880, -69.6598, 19.1402},
    {474.4990, 282.5340, 7.0695},
    {423.8890, -94.4609, 15.1433},
    {686.3670, 279.6970, 16.3195},
    {809.5620, 213.4080, 57.3869},
    {529.5840, 325.7760, 11.9852},
    {490.4470, 249.9440, 11.7609},
    {566.4240, 348.8210, 15.3432},
    {460.0090, 272.4220, 6.5795},
    {757.8740, 158.7400, 46.3708},
    {-391.5770, -352.6710, 6.2073},
    {-742.8720, -269.2130, 56.4929},
    {602.1760, 276.8040, 17.4174},
    {-673.0330, -264.1720, 64.6232},
    {-492.1640, -378.4390, 15.3330},
    {-638.1820, -265.9340, 64.4259},
    {-235.4100, -339.8180, 6.1788},
    {-752.0330, -109.4880, 65.1321},
    {575.4030, 256.7630, 16.0194},
    {-669.7300, -55.4911, 67.7706},
    {-715.7180, -52.9554, 67.7090},
    {-871.8260, -147.5850, 59.3032},
    {556.8770, 243.5710, 15.8464},
    {-415.1440, -378.0620, 11.4320},
    {688.2910, 250.0220, 23.7670},
    {-559.7250, -361.6310, 20.0634},
    {432.9750, -195.1040, 24.7186},
    {-476.9660, -41.9835, 59.1132},
    {-598.7770, 125.2790, 28.6625},
    {1273.1700, -24.1173, 32.6156},
    {-384.8030, -111.1340, 48.7664},
    {1219.6000, -41.2517, 35.2481},
    {534.0360, 133.3930, 32.9967},
    {1205.4900, 26.4301, 44.9804},
    {1207.1700, -9.3081, 39.3492},
    {1052.8200, -60.2029, 85.5618},
    {1254.7100, -88.6835, 36.8317},
    {447.0000, 112.4650, 22.6494},
    {427.9260, -284.4380, 5.3254},
    {734.0280, -127.2290, 21.0273},
    {987.0610, -83.1375, 74.2203},
    {1245.8400, 8.2124, 35.8143},
    {661.9610, -116.0910, 26.2138},
    {374.8550, 23.6247, 10.3844},
    {503.7290, 147.1670, 27.0390},
    {415.6050, 78.1452, 21.5628},
    {478.0120, 103.8750, 36.6898},
    {-247.7720, 220.7930, 11.2967},
    {-274.5780, 221.7950, 10.3076},
    {396.3250, 85.4669, 13.5793},
    {491.2080, 119.6980, 35.3559},
    {-674.0750, 134.8050, 29.3611},
    {-614.0770, 253.9700, 16.7640},
    {-626.2380, 223.2440, 22.0650},
    {-660.6150, 187.4030, 22.2290},
    {-667.9940, 236.9710, 16.2686},
    {390.2230, 54.1718, 16.8314},
    {-411.5920, 146.1160, 14.8931},
    {-494.1840, 178.8320, 6.9120},
    {474.8000, 136.2000, 25.4859},
    {-624.5110, 75.3412, 41.8047},
    {-708.4500, 178.4060, 22.5071},
    {-846.3960, -100.5820, 62.1124},
    {-910.0510, -127.1710, 54.7331},
    {-53.0627, -385.4690, 5.4286},
    {-574.9520, -48.8476, 63.8042},
    {-736.3280, 158.4050, 23.0078},
    {-647.1910, 10.7766, 60.9264},
    {-545.4830, -119.1040, 66.1162},
    {-940.5530, -114.4410, 55.4645},
    {-406.4590, 89.1146, 24.9283},
    {-865.2330, -210.4200, 64.2793},
    {-940.4030, -135.3140, 54.6512},
    {-777.2410, -86.6430, 64.9631},
    {-918.7340, -90.3809, 54.1179},
    {-909.4520, -41.5964, 35.0505},
    {-130.0750, 247.8910, 3.2995},
    {-294.1040, 276.7570, 3.8234},
    {-225.1280, 264.6800, 10.2613},
    {-164.8180, 248.0900, 10.0666},
    {375.8540, -328.3540, 2.8119},
    {337.6330, -327.8790, 1.8916},
    {557.8210, 159.6380, 36.9435},
    {399.1510, -302.5820, 4.9209},
    {-746.8280, -121.7980, 65.1653},
    {-683.6710, -90.1436, 65.4699},
    {-589.8170, 49.8457, 49.2120},
    {-780.6670, -154.2080, 63.8290},
    {-577.1210, -162.8130, 77.4413},
    {-642.5580, -141.2140, 62.8929},
    {-711.3880, -135.8170, 67.4787},
    {-703.7000, 201.0640, 17.6764},
    {473.3740, -102.8670, 22.7745},
    {526.2320, 200.1480, 15.5579},
    {416.6460, 246.9810, 0.7022},
    {394.0550, -106.2120, 4.0388},
    {690.4320, 260.8120, 20.5498},
    {402.3050, 111.8030, 10.1449},
    {425.8370, 138.7300, 9.5755},
    {506.9670, -100.7810, 33.1185},
    {399.0970, -71.9491, 11.3855},
    {595.2580, 251.3830, 17.3311},
    {364.2850, -2.7825, 4.9040},
    {518.8920, 209.5230, 14.1525},
    {569.4260, 246.3290, 16.0303},
    {354.7610, -28.7858, 1.2923},
    {480.8920, 172.0640, 16.1127},
    {538.7610, 158.3010, 31.1740},
    {470.8310, 271.6820, 8.0397},
    {574.3040, 161.8010, 37.1051},
    {341.1320, 154.4370, 3.3121},
    {565.5760, 321.4220, 16.0867},
    {418.8070, 224.6400, 5.4215},
    {364.7920, 181.9240, 3.0757},
    {385.6480, 218.9150, 0.1663},
    {374.9760, 90.2497, 6.3755},
    {454.9480, 156.8310, 13.4616},
    {387.2770, -38.3363, 9.9577},
    {652.1940, 170.8240, 37.7565},
    {368.6420, 64.3822, 3.8616},
    {617.7180, 157.4860, 41.1443},
    {-626.5340, 49.2021, 49.7594},
    {-650.3590, -15.8979, 66.4392},
    {-645.2590, -83.8773, 62.4203},
    {-714.9080, -194.2720, 66.4216},
    {-650.0500, -47.5775, 64.9899},
    {-369.1610, 217.4810, 5.4181},
    {-264.1480, -319.8840, 4.9288},
    {1251.9900, -105.5290, 37.2373},
    {-191.1320, -374.9500, 6.0772},
    {-343.2950, -403.5360, 5.7614},
    {1009.2600, -81.4522, 74.4229},
    {711.5110, 176.9300, 44.9562},
    {-627.4170, -117.3690, 64.2206},
    {396.4610, 186.6670, 5.7914},
    {-568.8680, 54.5177, 51.2207},
    {-667.1430, -187.5940, 63.8665},
    {-378.3050, -76.5770, 43.0264},
    {-653.6880, -200.5560, 68.4290},
    {-888.1200, -203.3680, 65.0622},
    {-566.4770, -381.8400, 20.7347},
    {-382.5210, -477.5610, 12.8417},
    {487.0840, 289.9290, 8.7600},
    {1148.3500, -57.8958, 65.0862},
    {411.0810, -203.8470, 17.1151},
    {1213.7100, -58.0650, 37.2521},
    {-41.5085, -385.6640, 5.4286},
    {1265.6700, -123.0200, 37.4949},
    {-20.0317, -386.6010, 5.4286},
    {1251.8300, 18.5155, 37.5768},
    {1202.8100, -39.2279, 39.7517},
    {-447.3890, -123.0460, 63.2801},
    {-356.4990, -436.0770, 7.3933},
    {-413.5620, -119.9710, 56.4496},
    {-436.8760, 236.7360, 9.0819},
    {-478.6680, -77.2261, 60.0114},
    {-475.4120, -8.4388, 54.1465},
    {697.5060, -107.3020, 25.8890},
    {447.3160, -213.2340, 18.0638},
    {-250.5040, -314.5660, 4.6881},
    {1073.2800, -76.5068, 80.4871},
    {399.2820, -187.5370, 16.2459},
    {627.2510, -116.7100, 29.0844},
    {468.0930, -186.1220, 27.6592},
    {-822.1730, -205.0660, 64.5507},
    {-874.1460, -176.1410, 65.1060},
    {-752.4000, -194.8320, 67.1450},
    {-315.4750, 43.7695, 28.4618},
    {-344.8510, 27.1254, 32.8117},
    {233.5700, -333.7920, 1.0183},
    {-616.4720, -218.9980, 65.3175},
    {1201.0100, -72.8180, 36.9026},
    {1258.3300, -27.3365, 31.5161},
    {1210.0400, -22.5413, 38.2249},
    {-685.6270, -220.1760, 63.3591},
    {1145.7000, -41.7883, 65.1124},
    {-402.4700, 227.4660, 8.5020},
    {-205.9690, -361.0500, 6.1440},
    {-542.3810, -55.2069, 62.2614},
    {-534.7110, 187.8830, 11.1844},
    {-533.6740, 134.8610, 19.4545},
    {-526.3310, -375.9470, 18.4321},
    {-716.7480, -105.1030, 67.8787},
    {-478.7600, 147.3090, 11.8080},
    {-580.5880, 187.2310, 16.7774},
    {-623.4290, 153.1400, 25.5814},
    {-553.8460, 75.0569, 45.1509},
    {-580.0640, 98.9518, 35.5150},
    {-524.9170, 12.5512, 56.4397},
    {446.3280, -253.1150, 9.0433},
    {389.6990, -3.9031, 18.6327},
    {-557.5620, -122.8830, 68.0265},
    {602.7150, 363.1300, 16.3397},
    {-602.8500, -268.6960, 63.8334},
    {985.1220, -104.3230, 63.4613},
    {1016.1400, -62.0145, 83.9775},
    {1085.3400, -57.9563, 81.5082},
    {673.5800, 172.0250, 45.4806},
    {-399.8610, -449.2180, 15.8278},
    {-639.3830, 115.9590, 37.0483},
    {-724.7980, 156.3200, 23.5123},
    {-707.8430, -272.2230, 59.0212},
    {632.2410, 166.1450, 40.4625},
    {515.9610, 308.5640, 11.3136},
    {-362.1280, 3.6481, 37.9450},
    {-585.5020, 255.0350, 16.8661},
    {-466.2540, 114.1700, 18.8227},
    {-480.8910, 237.7710, 9.4968},
    {-269.8040, 154.6390, 4.4528},
    {-266.6060, 118.8780, 3.0259},
    {-73.4105, -482.6110, 13.9371},
    {-340.5300, -146.3310, 55.2800},
    {-347.4020, -196.0940, 57.2399},
    {-413.1480, 229.1270, 9.9574},
    {-321.3690, 112.1150, 7.9353},
    {-343.3920, 207.7180, 7.8738},
    {-477.5070, -158.2680, 75.6882},
    {-256.9230, 187.9040, 6.7880},
    {-374.7690, 87.6957, 21.9191},
    {-453.1880, -14.6474, 54.4007},
    {-442.2810, -156.4960, 73.4525},
    {-379.3270, -135.3590, 52.2545},
    {-429.9700, 48.9970, 40.7295},
    {-396.8250, -70.7568, 43.3288},
    {-469.5860, -82.0733, 59.8536},
    {270.0940, -338.7690, 1.0418},
    {-4.3790, -386.6520, 5.4286},
    {-60.7532, -493.8830, 15.5711},
    {-72.2193, -386.6520, 5.4286},
    {-29.5755, -504.6980, 7.5498},
    {-354.2420, -30.6889, 40.8891},
    {-343.2200, -98.6178, 49.1574},
    {-32.7915, -386.6520, 5.4286},
    {-391.4160, -214.8930, 58.7923},
    {-548.4740, -214.2710, 75.3157},
    {-458.2370, -210.4200, 75.1442},
    {915.5515, 12.0000, 74.0000},
    {927.1508, 29.2579, 73.9819},
    {862.3230, 34.1641, 72.4543},
    {892.0000, 22.0000, 81.0000},
    {900.0000, 21.0000, 79.0000},
    {870.6505, 18.1850, 64.9331},
    {864.6484, 18.2100, 64.9331},
    {895.0839, 18.1850, 64.9331},
    {863.7999, 47.0353, 64.9331},
    {902.9470, 44.7880, 64.9331},
    {858.6036, 17.8649, 64.9331},
    {937.2647, 43.4305, 64.9331},
    {876.8329, 18.2085, 64.9331},
    {898.0922, 13.5642, 64.9331},
    {906.7967, 5.3304, 64.9331},
    {902.6332, 10.1298, 64.9331},
    {888.9755, 18.1850, 64.9331},
    {882.9099, 18.2100, 64.9331},
    {907.3326, -0.6822, 64.9331},
    {902.9628, 44.7900, 85.0000},
    {902.6493, 10.1568, 85.0000},
    {858.6195, 17.8669, 85.0000},
    {937.2805, 43.4325, 85.0000},
    {907.3337, -0.6822, 85.0000},
    {906.8082, 5.3031, 85.0000},
    {876.8385, 18.2120, 85.0000},
    {882.9257, 18.2120, 85.0000},
    {864.6642, 18.2120, 85.0000},
    {870.7513, 18.2120, 85.0000},
    {863.8157, 47.0373, 85.0000},
    {898.1083, 13.5912, 85.0000},
    {889.0128, 18.2120, 85.0000},
    {895.1000, 18.2120, 85.0000},
    {632.5127, 205.3161, 19.3396},
    {564.4759, 187.7902, 27.5216},
    {542.2587, 221.8654, 18.6606},
    {611.2557, 237.0968, 26.9443},
    {759.4831, 207.4064, 50.0399},
    {762.9441, 223.2344, 45.1172},
    {741.3652, 201.6608, 50.8918},
    {700.6360, 205.2888, 45.0617},
    {776.8398, 212.8353, 48.1092},
    {709.0521, 205.9885, 47.8816},
    {756.9087, 222.4552, 50.1919},
    {748.0054, 219.3099, 48.8918},
    {727.0873, 210.6627, 48.9267},
    {747.9692, 216.0072, 44.8918},
    {719.4425, 206.3805, 44.8918},
    {717.1782, 207.1219, 50.1514},
    {739.9588, 221.0903, 42.0493},
    {710.1866, 267.8948, 20.4757},
    {-829.8866, 131.1663, 11.2102},
    {-693.6992, 51.6475, 38.7240},
    {-722.5883, 44.1235, 35.1653},
    {-751.5987, 63.5414, 27.9665},
    {-724.5369, 94.5804, 18.4193},
    {-750.7503, 40.9778, 33.7207},
    {-748.9356, 76.8033, 23.7669},
    {-750.1016, 94.1523, 17.6996},
    {-777.2123, 41.5707, 32.7139},
    {-703.5005, 95.4765, 19.6486},
    {-884.2427, 35.2644, 30.7155},
    {-879.9976, 57.6026, 28.2480},
    {-872.7536, 77.4912, 19.9059},
    {-857.4488, 99.8982, 16.0944},
    {-801.7861, 79.2170, 24.0922},
    {-839.1177, 118.8957, 8.9676},
    {-836.6083, 118.9594, 12.6919},
    {-819.7156, 91.6368, 16.4378},
    {-835.9587, 72.8076, 22.2657},
    {-841.6731, 49.2735, 26.1342},
    {-851.1594, 24.8585, 33.5054},
    {-796.7645, 106.8389, 14.7915},
    {-817.2681, 37.1990, 32.8704},
    {-812.4725, 62.7235, 30.0899},
    {-770.4293, 74.1571, 21.8576},
    {-717.7259, 68.8548, 28.0568},
    {-687.8634, 77.3903, 27.1605},
    {-689.6108, 51.5782, 34.1683},
    {-805.7799, 136.3171, 12.0822},
    {-755.0661, 525.0218, 9.4184},
    {-771.2113, 506.8701, 5.9220},
    {-756.4493, 532.4282, 35.3919},
    {-817.8653, 219.5172, -22.1750},
    {-817.4567, 450.0469, -22.3244},
    {-826.6478, 415.5105, -0.4614},
    {-765.2718, 528.8970, -16.2160},
    {-882.7133, 358.4624, 2.9850},
    {-850.7244, 436.2492, 2.9850},
    {-780.9293, 476.4923, 2.9850},
    {-782.0292, 507.7456, 5.8864},
    {-761.1285, 509.8728, 8.3310},
    {1336.0000, 113.0000, 37.0000},
    {1195.0000, 283.0000, 20.0000},
    {1216.0000, -228.0000, 12.0000},
    {1399.0000, -260.0000, 14.0000},
    {1536.0000, -180.0000, 8.0000},
    {1858.0000, -148.0000, -16.0000},
    {1926.0000, -134.0000, -18.0000},
    {1212.0000, -3.0000, 27.0000},
    {1395.0000, 36.0000, 33.0000},
    {1609.0000, -3.0000, 25.0000},
    {1819.0000, 3.0000, 13.0000},
    {1965.0000, 9.0000, -12.0000},
    {999.0000, 243.0000, 49.0000},
    {1170.0000, 224.0000, 40.0000},
    {1436.0000, 238.0000, 29.0000},
    {1597.0000, 240.0000, 33.0000},
    {1816.0000, 241.0000, 10.0000},
    {2001.0000, 247.0000, -12.0000},
    {990.0000, 490.0000, -3.0000},
    {1184.0000, 554.0000, -2.0000},
    {1451.0000, 384.0000, 19.0000},
    {1606.0000, 403.0000, -4.0000},
    {1804.0000, 398.0000, -13.0000},
    {2004.0000, 433.0000, -20.0000},
    {1447.0000, 460.0000, -5.0000},
    {1389.0000, 402.0000, 19.0000},
    {1389.0000, 394.0000, 20.0000},
    {1062.0000, 488.0000, 59.0000},
    {1322.0000, 187.0000, 20.0000},
    {1163.0000, -105.0000, 24.0000},
    {1103.0000, -64.0000, 49.0000},
    {931.0000, -106.0000, 15.0000},
    {465.0000, 19.0000, 23.0000},
    {698.0000, -83.0000, 40.0000},
    {917.0000, -61.0000, 52.0000},
    {412.0000, -303.0000, 9.0000},
    {121.0000, -361.0000, 0.0000},
    {23.0000, -218.0000, 3.0000},
    {308.0000, -176.0000, 1.0000},
    {379.0000, 157.0000, -17.0000},
    {600.0000, 170.0000, 28.0000},
    {800.0000, 203.0000, 49.0000},
    {446.0000, 294.0000, -12.0000},
    {599.0000, 324.0000, -3.0000},
    {811.0000, 351.0000, 11.0000},
    {154.0000, 92.0000, -22.0000},
    {76.0000, -59.0000, 2.0000},
    {183.0000, -123.0000, 1.0000},
    {101.0000, -174.0000, 2.0000},
    {-72.0000, -485.0000, -25.0000},
    {-123.0000, -285.0000, 3.0000},
    {3.0000, -332.0000, 3.0000},
    {-283.0000, -285.0000, 0.0000},
    {-450.0000, -429.0000, -21.0000},
    {-455.0000, -184.0000, 20.0000},
    {-368.0000, 75.0000, 31.0000},
    {-156.0000, -31.0000, 3.0000},
    {-100.0000, 169.0000, -17.0000},
    {-713.0000, -272.0000, 8.0000},
    {-716.0000, -138.0000, 60.0000},
    {-877.0000, -167.0000, 5.0000},
    {-792.0000, 66.0000, 13.0000},
    {-580.0000, 64.0000, 39.0000},
    {-800.0000, 87.0000, 10.0000},
    {-593.0000, 111.0000, 40.0000},
    {-635.0000, 248.0000, -12.0000},
    {-354.0000, 258.0000, -16.0000},
    {614.0000, -205.0000, 13.0000},
    {677.0000, -194.0000, 0.0000},
    {786.0000, -160.0000, -1.0000},
    {264.0000, -268.0000, 2.0000},
    {253.0000, -276.0000, 3.0000},
    {267.0000, -287.0000, 3.0000},
    {262.0000, -304.0000, 3.0000},
    {242.0000, -286.0000, 3.0000},
    {255.0000, -290.0000, 3.0000},
    {243.0000, -300.0000, 3.0000},
    {227.0000, -301.0000, 3.0000},
    {236.0000, -310.0000, 3.0000},
    {101.0000, -365.0000, 4.0000},
    {0.0000, 0.0000, -20.0000},
    {-124.0000, -197.0000, 1.0000},
    {-198.0000, -183.0000, 2.0000},
    {-303.0000, -210.0000, 2.0000},
    {-781.0000, -226.0000, 52.0000},
    {-199.0000, 247.0000, 12.0000},
    {1263.0000, 392.0000, 19.0000},
    {1637.0000, 39.0000, 35.0000},
    {-28.0000, 164.0000, 5.0000},
    {-128.0000, -179.0000, 5.0000},
    {1305.0000, 517.0000, -2.0000},
    {1330.0000, 438.0000, 21.0000},
    {1376.0000, 371.0000, 19.0000},
    {1004.0000, 426.0000, 29.0000},
    {785.0000, -95.0000, 30.0000},
    {1496.0000, 412.0000, 20.0000},
    {1685.0000, 375.0000, 19.0000},
    {1379.0000, 243.0000, 20.0000},
    {1242.0000, 122.0000, 26.0000},
    {1610.0000, 121.0000, 28.0000},
    {995.0000, 410.0000, 21.0000},
    {1251.0000, 509.0000, 20.0000},
    {1275.0000, 425.0000, 28.0000},
    {1130.0000, 322.0000, 22.0000},
    {1249.0000, 293.0000, 19.0000},
    {1273.0000, 322.0000, 19.0000},
    {1329.0000, 388.0000, 19.0000},
    {1336.0000, 267.0000, 19.0000},
    {1253.0000, 214.0000, 20.0000},
    {1334.0000, 156.0000, 31.0000},
    {807.0000, -48.0000, 48.0000},
    {442.0000, -133.0000, 19.0000},
    {642.0000, -138.0000, 27.0000},
    {-27.0000, -287.0000, 1.0000},
    {209.0000, -318.0000, 1.0000},
    {208.0000, -246.0000, 1.0000},
    {248.0000, -141.0000, 1.0000},
    {308.0000, -186.0000, 1.0000},
    {308.0000, -106.0000, 1.0000},
    {595.0000, 266.0000, 17.0000},
    {814.0000, 343.0000, 21.0000},
    {352.0000, 122.0000, 5.0000},
    {121.0000, 98.0000, 2.0000},
    {173.0000, -96.0000, 1.0000},
    {208.0000, -11.0000, 1.0000},
    {158.0000, -176.0000, 1.0000},
    {-49.0000, -198.0000, 1.0000},
    {-59.0000, -399.0000, 1.0000},
    {13.0000, -395.0000, 1.0000},
    {-376.0000, -338.0000, 26.0000},
    {-280.0000, -216.0000, 1.0000},
    {-293.0000, -84.0000, 3.0000},
    {-302.0000, -174.0000, 1.0000},
    {-294.0000, -194.0000, 1.0000},
    {-192.0000, -169.0000, 1.0000},
    {-624.0000, -258.0000, 57.0000},
    {-824.0000, -156.0000, 53.0000},
    {-777.0000, 65.0000, 37.0000},
    {-241.0000, 139.0000, 6.0000},
    {-94.0000, 193.0000, 7.0000},
    {1362.0000, -163.0000, 25.0000},
    {293.0000, -354.0000, 1.0000},
    {-650.0000, 238.0000, 2.0000},
    {-456.0000, 281.0000, 2.0000},
    {483.0000, 206.0000, 12.0000},
    {-197.0000, -314.0000, 1.0000},
    {-299.0000, 260.0000, 7.0000},
    {78.0000, -210.0000, 1.0000},
    {121.0000, -355.0000, 1.0000},
    {432.0000, -299.0000, 6.0000},
    {511.0000, 120.0000, 25.0000},
    {533.0000, -43.0000, 40.0000},
    {1076.0000, 529.0000, 21.0000},
    {1106.0000, 368.0000, 26.0000},
    {1143.0000, 387.0000, 38.0000},
    {1085.0000, 436.0000, 48.0000},
    {1162.0000, 448.0000, 42.0000},
    {1775.0000, 164.0000, 23.0000},
    {1794.0000, 306.0000, 18.0000},
    {1647.0000, 26.0000, 26.0000},
    {1520.0000, -120.0000, 20.0000},
    {1447.0000, 185.0000, 23.0000},
    {1364.0000, 20.0000, 32.0000},
    {1228.0000, -15.0000, 37.0000},
    {1193.0000, 295.0000, 19.0000},
    {1100.0000, 516.0000, 145.0000},
    {1098.0000, 518.0000, 126.0000},
    {458.0000, 12.0000, 65.0000},
    {664.0000, 42.0000, 117.0000},
    {865.0000, 72.0000, 153.0000},
    {1068.0000, 57.0000, 155.0000},
    {1342.0000, 52.0000, 101.0000},
    {1438.0000, -54.0000, 88.0000},
    {1104.0000, 507.0000, 72.0000},
    {1227.0000, 490.0000, 51.0000},
    {1399.0000, 413.0000, 22.0000},
    {1391.0000, 389.0000, 23.0000},
    {1354.0000, 343.0000, 24.0000},
    {1380.0000, 350.0000, 22.0000},
    {1374.0000, 334.0000, 21.0000},
    {1385.0000, 305.0000, 23.0000},
    {1419.0000, 248.0000, 22.0000},
    {1327.0000, 272.0000, 28.0000},
    {1373.0000, 251.0000, 26.0000},
    {1272.0000, 293.0000, 23.0000},
    {1291.0000, 295.0000, 24.0000},
    {1242.0000, 309.0000, 24.0000},
    {1253.0000, 228.0000, 25.0000},
    {1317.0000, 214.0000, 23.0000},
    {1355.0000, 196.0000, 23.0000},
    {1306.0000, 346.0000, 22.0000},
    {1263.0000, 370.0000, 24.0000},
    {1319.0000, 395.0000, 24.0000},
    {1381.0000, 421.0000, 24.0000},
    {1209.0000, 247.0000, 22.0000},
    {1410.0000, 310.0000, 21.0000},
    {208.0000, -246.0000, 8.0000},
    {273.0000, -239.0000, 6.0000},
    {257.0000, -166.0000, 6.0000},
    {302.0000, -193.0000, 4.0000},
    {308.0000, -119.0000, 4.0000},
    {308.0000, -94.0000, 4.0000},
    {258.0000, -94.0000, 4.0000},
    {258.0000, -119.0000, 4.0000},
    {322.0000, -34.0000, 5.0000},
    {302.0000, 3.0000, 3.0000},
    {267.0000, 21.0000, 6.0000},
    {286.0000, 34.0000, 4.0000},
    {314.0000, 21.0000, 6.0000},
    {304.0000, 43.0000, 4.0000},
    {324.0000, 53.0000, 5.0000},
    {335.0000, 34.0000, 8.0000},
    {347.0000, 63.0000, 5.0000},
    {166.0000, -35.0000, 7.0000},
    {212.0000, 16.0000, 6.0000},
    {251.0000, -32.0000, 3.0000},
    {271.0000, -49.0000, 4.0000},
    {251.0000, -58.0000, 6.0000},
    {296.0000, -49.0000, 4.0000},
    {202.0000, -107.0000, 5.0000},
    {167.0000, -107.0000, 5.0000},
    {93.0000, -164.0000, 5.0000},
    {94.0000, -188.0000, 4.0000},
    {112.0000, -188.0000, 4.0000},
    {159.0000, -176.0000, 6.0000},
    {76.0000, -303.0000, 15.0000},
    {-132.0000, -93.0000, 7.0000},
    {-85.0000, -102.0000, 7.0000},
    {-91.0000, -38.0000, 8.0000},
    {-96.0000, 4.0000, 7.0000},
    {-61.0000, 47.0000, 7.0000},
    {-43.0000, 42.0000, 8.0000},
    {-61.0000, -37.0000, 14.0000},
    {-120.0000, -77.0000, 15.0000},
    {-15.0000, 69.0000, 7.0000},
    {-69.0000, 87.0000, 7.0000},
    {-59.0000, 111.0000, 14.0000},
    {208.0000, -46.0000, 6.0000},
    {208.0000, -178.0000, 9.0000},
    {-314.0000, -206.0000, 4.0000},
    {361.0000, -96.0000, 4.0000},
    {145.4740, -333.2510, 4.0000},
    {178.0580, -333.2510, 4.0000},
    {161.6950, -333.2510, 4.0000},
    {1046.0000, 429.0000, 52.0000},
    {1106.0000, 391.0000, 52.0000},
    {1115.0000, 386.0000, 49.0000},
    {1119.0000, 387.0000, 46.0000},
    {1119.0000, 367.0000, 28.0000},
    {1069.0000, 381.0000, 25.0000},
    {1016.0000, 444.0000, 22.0000},
    {1060.0000, 397.0000, 40.0000},
    {1018.0000, 383.0000, 22.0000},
    {1028.0000, 422.0000, 25.0000},
    {1042.0000, 424.0000, 28.0000},
    {1089.0000, 420.0000, 31.0000},
    {1095.0000, 418.0000, 37.0000},
    {1046.0000, 469.0000, 52.0000},
    {1048.0000, 442.0000, 49.0000},
    {1048.0000, 440.0000, 46.0000},
    {1091.0000, 419.0000, 34.0000},
    {1099.0000, 419.0000, 40.0000},
    {1096.0000, 420.0000, 43.0000},
    {1127.0000, 351.0000, 30.0000},
    {1123.0000, 348.0000, 27.0000},
    {1073.0000, 364.0000, 24.0000},
    {1073.0000, 364.0000, 21.0000},
    {1142.0000, 349.0000, 33.0000},
    {1115.0000, 350.0000, 39.0000},
    {1152.0000, 345.0000, 36.0000},
    {1160.0000, 331.0000, 24.0000},
    {1160.0000, 329.0000, 19.0000},
    {1190.0000, 347.0000, 39.0000},
    {1295.0000, 418.0000, 20.0000},
    {1245.0000, 397.0000, 24.0000},
    {1256.0000, 396.0000, 19.0000},
    {1261.0000, 418.0000, 33.0000},
    {1265.0000, 415.0000, 30.0000},
    {1243.0000, 397.0000, 27.0000},
    {1239.0000, 432.0000, 27.0000},
    {1209.0000, 394.0000, 33.0000},
    {1148.0000, 408.0000, 36.0000},
    {1239.0000, 432.0000, 30.0000},
    {1228.0000, 375.0000, 30.0000},
    {1233.0000, 432.0000, 33.0000},
    {1130.0000, 432.0000, 45.0000},
    {1133.0000, 432.0000, 42.0000},
    {1121.0000, 435.0000, 48.0000},
    {1118.0000, 439.0000, 51.0000},
    {1099.0000, 442.0000, 57.0000},
    {1109.0000, 441.0000, 54.0000},
    {1092.0000, 445.0000, 60.0000},
    {1138.0000, 422.0000, 39.0000},
    {1229.0000, 440.0000, 39.0000},
    {1231.0000, 435.0000, 36.0000},
    {1229.0000, 442.0000, 42.0000},
    {1284.0000, 203.0000, 22.0000},
    {1282.0000, 193.0000, 21.0000},
    {1282.0000, 190.0000, 21.0000},
    {1291.0000, 211.0000, 19.0000},
    {1313.0000, 196.0000, 20.0000},
    {1297.0000, 191.0000, 21.0000},
    {1291.0000, 186.0000, 24.0000},
    {1308.0000, 181.0000, 21.0000},
    {1321.0000, 189.0000, 23.0000},
    {1295.0000, 187.0000, 22.0000},
    {1332.0000, 181.0000, 23.0000},
    {1332.0000, 170.0000, 25.0000},
    {1344.0000, 176.0000, 21.0000},
    {1320.0000, 178.0000, 21.0000},
    {1347.0000, 164.0000, 28.0000},
    {1353.0000, 169.0000, 25.0000},
    {1265.0000, 119.0000, 25.0000},
    {1261.0000, 116.0000, 28.0000},
    {1265.0000, 118.0000, 21.0000},
    {1259.0000, 113.0000, 31.0000},
    {1255.0000, 110.0000, 34.0000},
    {1250.0000, 128.0000, 25.0000},
    {1255.0000, 96.0000, 40.0000},
    {1255.0000, 104.0000, 37.0000},
    {1300.0000, 133.0000, 30.0000},
    {1283.0000, 129.0000, 31.0000},
    {1274.0000, 127.0000, 30.0000},
    {1298.0000, 133.0000, 25.0000},
    {1274.0000, 124.0000, 26.0000},
    {1311.0000, 135.0000, 39.0000},
    {1305.0000, 133.0000, 33.0000},
    {1346.0000, 145.0000, 42.0000},
    {1321.0000, 141.0000, 17.0000},
    {1368.0000, 163.0000, 25.0000},
    {1374.0000, 160.0000, 20.0000},
    {1312.0000, 136.0000, 36.0000},
    {1364.0000, 157.0000, 33.0000},
    {1355.0000, 149.0000, 45.0000},
    {1328.0000, 145.0000, 36.0000},
    {1319.0000, 139.0000, 48.0000},
    {1366.0000, 158.0000, 30.0000},
    {1391.0000, 154.0000, 39.0000},
    {1396.0000, 149.0000, 49.0000},
    {1359.0000, 141.0000, 36.0000},
    {1366.0000, 155.0000, 32.0000},
    {1391.0000, 155.0000, 36.0000},
    {1433.0000, 128.0000, 25.0000},
    {1421.0000, 129.0000, 36.0000},
    {1418.0000, 146.0000, 38.0000},
    {1418.0000, 156.0000, 35.0000},
    {1425.0000, 136.0000, 28.0000},
    {1389.0000, 179.0000, 31.0000},
    {1402.0000, 145.0000, 51.0000},
    {1398.0000, 142.0000, 54.0000},
    {1291.0000, 132.0000, 32.0000},
    {1299.0000, 136.0000, 29.0000},
    {1289.0000, 190.0000, 21.0000},
    {1111.0000, 346.0000, 21.0000},
    {1048.0000, 366.0000, 27.0000},
    {1036.0000, 363.0000, 24.0000},
    {1116.0000, 351.0000, 27.0000},
    {1118.0000, 356.0000, 24.0000},
    {1076.0000, 376.0000, 24.0000},
    {1203.0000, 338.0000, 30.0000},
    {1112.0000, 348.0000, 20.0000},
    {1118.0000, 353.0000, 23.0000},
    {1114.0000, 350.0000, 30.0000},
    {1219.0000, 457.0000, 36.0000},
    {1240.0000, 424.0000, 30.0000},
    {1245.0000, 423.0000, 27.0000},
    {1221.0000, 415.0000, 33.0000},
    {1225.0000, 453.0000, 42.0000},
    {1043.0000, 456.0000, 49.0000},
    {1264.0000, 136.0000, 27.0000},
    {1391.0000, 144.0000, 46.0000},
    {1271.0000, 141.0000, 31.0000},
    {1268.0000, 164.0000, 24.0000},
    {1274.0000, 109.0000, 33.0000},
    {1290.0000, 137.0000, 37.0000},
    {1404.0000, 160.0000, 43.0000},
    {1397.0000, 164.0000, 40.0000},
    {1409.0000, 144.0000, 52.0000},
    {1380.0000, 186.0000, 28.0000},
    {1395.0000, 152.0000, 49.0000},
    {1277.0000, 126.0000, 34.0000},
    {1347.0000, 173.0000, 26.0000},
    {1404.0000, 156.0000, 46.0000},
    {1371.0000, 161.0000, 37.0000},
    {1251.0000, 77.0000, 36.0000},
    {1274.0000, 145.0000, 33.0000},
    {1255.0000, 137.0000, 36.0000},
    {1362.0000, 144.0000, 35.0000},
    {1245.0000, 69.0000, 39.0000},
    {1344.0000, 172.0000, 25.0000},
    {1345.0000, 169.0000, 20.0000},
    {1271.0000, 165.0000, 27.0000},
    {1293.0000, 215.0000, 15.0000},
    {1298.0000, 208.0000, 16.0000},
    {1310.0000, 134.0000, 46.0000},
    {1273.0000, 121.0000, 31.0000},
    {1306.0000, 128.0000, 34.0000},
    {1395.0000, 142.0000, 43.0000},
    {1303.0000, 129.0000, 43.0000},
    {1301.0000, 128.0000, 40.0000},
    {1322.0000, 134.0000, 37.0000},
    {1265.0000, 169.0000, 22.0000},
    {1340.0000, 149.0000, 33.0000},
    {1339.0000, 146.0000, 36.0000},
    {1260.0000, 159.0000, 31.0000},
    {1417.0000, 412.0000, 21.0000},
    {1420.0000, 294.0000, 21.0000},
    {1376.0000, 371.0000, 21.0000},
    {1431.0000, 365.0000, 27.0000},
    {1431.0000, 365.0000, 32.0000},
    {1477.1046, 353.3628, 21.2278},
    {1477.1046, 353.3625, 38.8466},
    {1438.0000, 153.0000, 24.0000},
    {1438.0000, 153.0000, 27.0000},
    {1431.0000, 365.0000, 36.0000},
    {1477.1046, 353.3628, 26.2278},
    {1477.1046, 353.3628, 31.9347},
    {1430.8088, 364.4484, 22.0000},
    {1416.7950, 325.4306, 21.0000},
    {1475.0000, 358.0000, 44.0000},
    {1415.0000, 334.0000, 23.0000},
    {1431.0000, 370.0000, 35.0000},
    {1443.0000, 154.0000, 30.0000},
    {1475.0000, 355.0000, 22.0000},
    {1475.0000, 355.0000, 27.0000},
    {1475.0000, 355.0000, 32.0000},
    {1475.0000, 355.0000, 36.0000},
    {1475.0000, 355.0000, 39.0000},
    {1475.0000, 355.0000, 42.0000},
    {1475.0000, 355.0000, 45.0000},
    {1429.0000, 365.0000, 22.0000},
    {1429.0000, 365.0000, 27.0000},
    {1429.0000, 365.0000, 32.0000},
    {1429.0000, 365.0000, 36.0000},
    {1415.0000, 327.0000, 21.0000},
    {1438.0000, 156.0000, 24.0000},
    {1438.0000, 156.0000, 27.0000},
    {1430.7423, 364.4567, 28.0000},
    {1477.0000, 353.0000, 33.0000},
    {1417.0000, 325.0000, 21.0000},
    {1436.0000, 154.0000, 25.0000},
    {1481.0000, 360.0000, 22.0000},
    {1481.0000, 360.0000, 27.0000},
    {1475.0000, 358.0000, 32.0000},
    {1475.0000, 358.0000, 36.0000},
    {1475.0000, 358.0000, 39.0000},
    {1475.0000, 358.0000, 42.0000},
    {1429.0000, 373.0000, 22.0000},
    {1429.0000, 373.0000, 27.0000},
    {1431.0000, 370.0000, 32.0000},
    {1415.0000, 334.0000, 21.0000},
    {1443.0000, 154.0000, 26.0000},
    {1481.0000, 360.0000, 18.0000},
    {1481.0000, 360.0000, 24.0000},
    {1481.0000, 360.0000, 29.0000},
    {1475.0000, 357.0000, 34.0000},
    {1475.0000, 357.0000, 37.0000},
    {1475.0000, 357.0000, 40.0000},
    {1429.0000, 373.0000, 18.0000},
    {1429.0000, 373.0000, 24.0000},
    {1429.0000, 373.0000, 29.0000},
    {1431.0000, 369.0000, 34.0000},
    {1414.0000, 334.0000, 18.0000},
    {1442.0000, 155.0000, 25.0000},
    {1426.0000, 358.0000, 27.0000},
    {1456.0000, 353.0000, 21.0000},
    {-457.3670, -382.9120, 14.8446},
    {953.1490, -80.9918, 69.4183},
    {730.9340, -105.2760, 24.4776},
    {-224.9040, -345.8900, 5.9812},
    {1256.7400, 3.5421, 36.0643},
    {-574.3280, 19.5072, 59.5998},
    {1158.8200, -57.8062, 60.9276},
    {-594.2460, -122.7620, 68.5981},
    {-660.9630, -108.5630, 61.9724},
    {1120.8300, -60.9850, 76.5082},
    {-691.5290, 146.3500, 27.3872},
    {-633.5370, 14.6991, 57.1327},
    {1250.8300, -18.8766, 32.2944},
    {1135.5600, -59.9009, 71.1456},
    {1170.9400, -52.9957, 56.3053},
    {-478.4850, -115.6480, 63.2130},
    {-582.4630, -13.3090, 62.4238},
    {1272.5900, -77.0592, 35.5145},
    {-377.7250, -513.8600, 13.8813},
    {1264.7800, -13.9034, 33.7626},
    {-548.6310, -153.3670, 75.8444},
    {1043.5500, -74.9598, 81.0324},
    {304.3600, -327.0820, 2.4912},
    {425.3730, 86.4656, 22.8293},
    {679.1280, 187.6640, 40.1375},
    {-45.7943, -277.5860, 5.6319},
    {-64.7922, -277.5860, 5.6319},
    {-44.9860, -291.8940, 5.6319},
    {-63.9840, -291.8940, 5.6319},
    {-783.3330, -127.8780, 63.6696},
    {-688.6560, -190.5690, 64.3891},
    {546.9500, 321.5200, 14.8776},
    {434.2730, 247.6870, 4.4410},
    {379.6970, 156.8330, 5.2965},
    {-604.1010, -151.3730, 74.4254},
    {415.4360, 216.1870, 5.2447},
    {-669.7300, -55.4911, 67.7706},
    {652.1940, 170.8240, 37.7565},
    {-545.4830, -119.1040, 66.1162},
    {-871.8260, -147.5850, 59.3032},
    {490.4470, 249.9440, 11.7609},
    {569.4260, 246.3290, 16.0303},
    {664.3890, 356.3750, 18.5240},
    {470.8310, 271.6820, 8.0397},
    {583.2670, 152.2470, 41.0882},
    {440.8970, 273.0400, 2.8777},
    {416.6460, 246.9810, 0.7022},
    {548.2080, 149.2160, 39.0181},
    {-715.7180, -52.9554, 67.7090},
    {-777.2410, -86.6430, 64.9631},
    {-667.9940, 236.9710, 16.2686},
    {-614.0340, -100.9520, 64.1642},
    {575.4030, 256.7630, 16.0194},
    {-910.0510, -127.1710, 54.7331},
    {-626.2380, 223.2440, 22.0650},
    {-674.0750, 134.8050, 29.3611},
    {-660.6150, 187.4030, 22.2290},
    {-909.4520, -41.5964, 35.0505},
    {-940.4030, -135.3140, 54.6512},
    {-614.0770, 253.9700, 16.7640},
    {-918.7340, -90.3809, 54.1179},
    {364.7920, 181.9240, 3.0757},
    {529.5840, 325.7760, 11.9852},
    {534.0360, 133.3930, 32.9967},
    {565.5760, 321.4220, 16.0867},
    {306.9650, 141.6740, 2.1836},
    {418.8070, 224.6400, 5.4215},
    {617.7180, 157.4860, 41.1443},
    {341.1320, 154.4370, 3.3121},
    {385.6480, 218.9150, 0.1663},
    {1273.1700, -24.1173, 32.6156},
    {1205.4900, 26.4301, 44.9804},
    {661.9610, -116.0910, 26.2138},
    {-638.1820, -265.9340, 64.4259},
    {-559.7250, -361.6310, 20.0634},
    {-742.8720, -269.2130, 56.4929},
    {-673.0330, -264.1720, 64.6232},
    {-492.1640, -378.4390, 15.3330},
    {-235.4100, -339.8180, 6.1788},
    {432.9750, -195.1040, 24.7186},
    {-415.1440, -378.0620, 11.4320},
    {-391.5770, -352.6710, 6.2073},
    {-384.8030, -111.1340, 48.7664},
    {399.1510, -302.5820, 4.9209},
    {375.8540, -328.3540, 2.8119},
    {447.0000, 112.4650, 22.6494},
    {-598.7770, 125.2790, 28.6625},
    {337.6330, -327.8790, 1.8916},
    {474.8000, 136.2000, 25.4859},
    {-624.5110, 75.3412, 41.8047},
    {427.9260, -284.4380, 5.3254},
    {1219.6000, -41.2517, 35.2481},
    {474.4990, 282.5340, 7.0695},
    {-574.9520, -48.8476, 63.8042},
    {-589.8170, 49.8457, 49.2120},
    {-476.9660, -41.9835, 59.1132},
    {460.0090, 272.4220, 6.5795},
    {-865.2330, -210.4200, 64.2793},
    {-752.0330, -109.4880, 65.1321},
    {557.8210, 159.6380, 36.9435},
    {-647.1910, 10.7766, 60.9264},
    {566.4240, 348.8210, 15.3432},
    {757.8740, 158.7400, 46.3708},
    {529.2720, 174.6660, 21.2204},
    {526.2320, 200.1480, 15.5579},
    {538.7610, 158.3010, 31.1740},
    {686.3670, 279.6970, 16.3195},
    {-53.0627, -385.4690, 5.4286},
    {602.1760, 276.8040, 17.4174},
    {809.5620, 213.4080, 57.3869},
    {688.2910, 250.0220, 23.7670},
    {454.9480, 156.8310, 13.4616},
    {387.2770, -38.3363, 9.9577},
    {354.7610, -28.7858, 1.2923},
    {425.8370, 138.7300, 9.5755},
    {595.2580, 251.3830, 17.3311},
    {574.3040, 161.8010, 37.1051},
    {368.6420, 64.3822, 3.8616},
    {364.2850, -2.7825, 4.9040},
    {601.6570, 163.1160, 37.7185},
    {415.6050, 78.1452, 21.5628},
    {478.0120, 103.8750, 36.6898},
    {-494.1840, 178.8320, 6.9120},
    {396.3250, 85.4669, 13.5793},
    {480.8920, 172.0640, 16.1127},
    {503.7290, 147.1670, 27.0390},
    {374.8550, 23.6247, 10.3844},
    {491.2080, 119.6980, 35.3559},
    {390.2230, 54.1718, 16.8314},
    {-274.5780, 221.7950, 10.3076},
    {518.8920, 209.5230, 14.1525},
    {556.8770, 243.5710, 15.8464},
    {-225.1280, 264.6800, 10.2613},
    {-411.5920, 146.1160, 14.8931},
    {-406.4590, 89.1146, 24.9283},
    {-130.0750, 247.8910, 3.2995},
    {-708.4500, 178.4060, 22.5071},
    {-711.3880, -135.8170, 67.4787},
    {-780.6670, -154.2080, 63.8290},
    {-846.3960, -100.5820, 62.1124},
    {-683.6710, -90.1436, 65.4699},
    {322.5740, 107.7580, 2.6373},
    {343.5800, 138.6660, 4.0442},
    {690.4320, 260.8120, 20.5498},
    {412.2880, -69.6598, 19.1402},
    {-642.5580, -141.2140, 62.8929},
    {-577.1210, -162.8130, 77.4413},
    {-940.5530, -114.4410, 55.4645},
    {-736.3280, 158.4050, 23.0078},
    {-703.7000, 201.0640, 17.6764},
    {-746.8280, -121.7980, 65.1653},
    {-892.1770, -175.9190, 63.3414},
    {-899.0820, -210.6380, 63.5986},
    {402.3050, 111.8030, 10.1449},
    {734.0280, -127.2290, 21.0273},
    {1254.7100, -88.6835, 36.8317},
    {399.0970, -71.9491, 11.3855},
    {374.9760, 90.2497, 6.3755},
    {1245.8400, 8.2124, 35.8143},
    {987.0610, -83.1375, 74.2203},
    {1052.8200, -60.2029, 85.5618},
    {1207.1700, -9.3081, 39.3492},
    {394.0550, -106.2120, 4.0388},
    {-294.1040, 276.7570, 3.8234},
    {506.9670, -100.7810, 33.1185},
    {427.8790, 198.5600, 8.6500},
    {473.3740, -102.8670, 22.7745},
    {423.8890, -94.4609, 15.1433},
    {-247.7720, 220.7930, 11.2967},
    {-164.8180, 248.0900, 10.0666},
    {1265.6700, -123.0200, 37.4949},
    {1251.9900, -105.5290, 37.2373},
    {1009.2600, -81.4522, 74.4229},
    {1251.8300, 18.5155, 37.5768},
    {1148.3500, -57.8958, 65.0862},
    {1213.7100, -58.0650, 37.2521},
    {1202.8100, -39.2279, 39.7517},
    {411.0810, -203.8470, 17.1151},
    {-566.4770, -381.8400, 20.7347},
    {-41.5085, -385.6640, 5.4286},
    {-20.0317, -386.6010, 5.4286},
    {-382.5210, -477.5610, 12.8417},
    {-191.1320, -374.9500, 6.0772},
    {-264.1480, -319.8840, 4.9288},
    {-343.2950, -403.5360, 5.7614},
    {-714.9080, -194.2720, 66.4216},
    {-653.6880, -200.5560, 68.4290},
    {-888.1200, -203.3680, 65.0622},
    {-667.1430, -187.5940, 63.8665},
    {711.5110, 176.9300, 44.9562},
    {487.0840, 289.9290, 8.7600},
    {396.4610, 186.6670, 5.7914},
    {-626.5340, 49.2021, 49.7594},
    {-627.4170, -117.3690, 64.2206},
    {-378.3050, -76.5770, 43.0264},
    {-369.1610, 217.4810, 5.4181},
    {-568.8680, 54.5177, 51.2207},
    {-650.3590, -15.8979, 66.4392},
    {-650.0500, -47.5775, 64.9899},
    {-645.2590, -83.8773, 62.4203},
    {-413.5620, -119.9710, 56.4496},
    {-478.6680, -77.2261, 60.0114},
    {-557.5620, -122.8830, 68.0265},
    {-475.4120, -8.4388, 54.1465},
    {1201.0100, -72.8180, 36.9026},
    {1210.0400, -22.5413, 38.2249},
    {1145.7000, -41.7883, 65.1124},
    {-436.8760, 236.7360, 9.0819},
    {-402.4700, 227.4660, 8.5020},
    {-639.3830, 115.9590, 37.0483},
    {389.6990, -3.9031, 18.6327},
    {632.2410, 166.1450, 40.4625},
    {446.3280, -253.1150, 9.0433},
    {233.5700, -333.7920, 1.0183},
    {270.0940, -338.7690, 1.0418},
    {-716.7480, -105.1030, 67.8787},
    {-724.7980, 156.3200, 23.5123},
    {515.9610, 308.5640, 11.3136},
    {673.5800, 172.0250, 45.4806},
    {602.7150, 363.1300, 16.3397},
    {1258.3300, -27.3365, 31.5161},
    {-343.2200, -98.6178, 49.1574},
    {-752.4000, -194.8320, 67.1450},
    {-362.1280, 3.6481, 37.9450},
    {-354.2420, -30.6889, 40.8891},
    {-391.4160, -214.8930, 58.7923},
    {-822.1730, -205.0660, 64.5507},
    {-347.4020, -196.0940, 57.2399},
    {-685.6270, -220.1760, 63.3591},
    {-266.6060, 118.8780, 3.0259},
    {-442.2810, -156.4960, 73.4525},
    {-321.3690, 112.1150, 7.9353},
    {-477.5070, -158.2680, 75.6882},
    {-315.4750, 43.7695, 28.4618},
    {-344.8510, 27.1254, 32.8117},
    {-256.9230, 187.9040, 6.7880},
    {-269.8040, 154.6390, 4.4528},
    {-32.7915, -386.6520, 5.4286},
    {-29.5755, -504.6980, 7.5498},
    {-356.4990, -436.0770, 7.3933},
    {-4.3790, -386.6520, 5.4286},
    {-340.5300, -146.3310, 55.2800},
    {-73.4105, -482.6110, 13.9371},
    {-60.7532, -493.8830, 15.5711},
    {-874.1460, -176.1410, 65.1060},
    {-458.2370, -210.4200, 75.1442},
    {-707.8430, -272.2230, 59.0212},
    {-548.4740, -214.2710, 75.3157},
    {-585.5020, 255.0350, 16.8661},
    {-526.3310, -375.9470, 18.4321},
    {-399.8610, -449.2180, 15.8278},
    {-602.8500, -268.6960, 63.8334},
    {-72.2193, -386.6520, 5.4286},
    {-205.9690, -361.0500, 6.1440},
    {-623.4290, 153.1400, 25.5814},
    {399.2820, -187.5370, 16.2459},
    {-250.5040, -314.5660, 4.6881},
    {-524.9170, 12.5512, 56.4397},
    {-542.3810, -55.2069, 62.2614},
    {-580.0640, 98.9518, 35.5150},
    {-553.8460, 75.0569, 45.1509},
    {1085.3400, -57.9563, 81.5082},
    {1016.1400, -62.0145, 83.9775},
    {1073.2800, -76.5068, 80.4871},
    {985.1220, -104.3230, 63.4613},
    {447.3160, -213.2340, 18.0638},
    {468.0930, -186.1220, 27.6592},
    {697.5060, -107.3020, 25.8890},
    {627.2510, -116.7100, 29.0844},
    {-343.3920, 207.7180, 7.8738},
    {-453.1880, -14.6474, 54.4007},
    {-480.8910, 237.7710, 9.4968},
    {-374.7690, 87.6957, 21.9191},
    {-379.3270, -135.3590, 52.2545},
    {-469.5860, -82.0733, 59.8536},
    {-616.4720, -218.9980, 65.3175},
    {-429.9700, 48.9970, 40.7295},
    {-396.8250, -70.7568, 43.3288},
    {-580.5880, 187.2310, 16.7774},
    {-534.7110, 187.8830, 11.1844},
    {-478.7600, 147.3090, 11.8080},
    {-533.6740, 134.8610, 19.4545},
    {-447.3890, -123.0460, 63.2801},
    {-466.2540, 114.1700, 18.8227},
    {-413.1480, 229.1270, 9.9574},
    {892.0000, 22.0000, 81.0000},
    {900.0000, 21.0000, 79.0000},
    {632.5127, 205.3161, 19.3396},
    {564.4759, 187.7902, 27.5216},
    {542.2587, 221.8654, 18.6606},
    {611.2557, 237.0968, 26.9443},
    {762.9441, 223.2344, 45.1172},
    {741.3652, 201.6608, 50.8918},
    {759.4831, 207.4064, 50.0399},
    {776.8398, 212.8353, 48.1092},
    {700.6360, 205.2888, 45.0617},
    {709.0521, 205.9885, 47.8816},
    {756.9087, 222.4552, 50.1919},
    {748.0054, 219.3099, 48.8918},
    {727.0873, 210.6627, 48.9267},
    {747.9692, 216.0072, 44.8918},
    {719.4425, 206.3805, 44.8918},
    {717.1782, 207.1219, 50.1514},
    {739.9588, 221.0903, 42.0493},
    {710.1866, 267.8948, 20.4757},
    {-829.8866, 131.1663, 11.2102},
    {-693.6992, 51.6475, 38.7240},
    {-722.5883, 44.1235, 35.1653},
    {-751.5987, 63.5414, 27.9665},
    {-724.5369, 94.5804, 18.4193},
    {-750.7503, 40.9778, 33.7207},
    {-748.9356, 76.8033, 23.7669},
    {-750.1016, 94.1523, 17.6996},
    {-777.2123, 41.5707, 32.7139},
    {-703.5005, 95.4765, 19.6486},
    {-884.2427, 35.2644, 30.7155},
    {-879.9976, 57.6026, 28.2480},
    {-872.7536, 77.4912, 19.9059},
    {-857.4488, 99.8982, 16.0944},
    {-801.7861, 79.2170, 24.0922},
    {-839.1177, 118.8957, 8.9676},
    {-836.6083, 118.9594, 12.6919},
    {-819.7156, 91.6368, 16.4378},
    {-835.9587, 72.8076, 22.2657},
    {-841.6731, 49.2735, 26.1342},
    {-851.1594, 24.8585, 33.5054},
    {-796.7645, 106.8389, 14.7915},
    {-817.2681, 37.1990, 32.8704},
    {-812.4725, 62.7235, 30.0899},
    {-770.4293, 74.1571, 21.8576},
    {-717.7259, 68.8548, 28.0568},
    {-687.8634, 77.3903, 27.1605},
    {-689.6108, 51.5782, 34.1683},
    {-805.7799, 136.3171, 12.0822},
    {-755.0661, 525.0218, 9.4184},
    {-771.2113, 506.8701, 5.9220},
    {-756.4493, 532.4282, 35.3919},
    {-817.8653, 219.5172, -22.1750},
    {-817.4567, 450.0469, -22.3244},
    {-826.6478, 415.5105, -0.4614},
    {-765.2718, 528.8970, -16.2160},
    {-882.7133, 358.4624, 2.9850},
    {-850.7244, 436.2492, 2.9850},
    {-780.9293, 476.4923, 2.9850},
    {-782.0292, 507.7456, 5.8864},
    {-761.1285, 509.8728, 8.3310},
    {-498.2941, -202.9970, 86.9816},
    {-498.2941, -202.9970, 86.9816},
    {256.0000, -199.0000, 4.0000},
    {243.0000, -55.0000, 3.0000},
    {276.0000, -221.0000, 4.0000},
    {197.0000, -31.0000, 5.0000},
    {163.0000, -125.0000, 2.0000},
    {-85.0000, -329.0000, 3.0000},
    {158.0000, -98.0000, 2.0000},
    {148.0000, -151.0000, 3.0000},
    {158.0000, -58.0000, 5.0000},
    {211.0000, 38.0000, 7.0000},
    {345.0000, -74.0000, 3.0000},
    {244.0000, -238.0000, 2.0000},
    {249.0000, -189.0000, 5.0000},
    {263.0000, 36.0000, 5.0000},
    {31.0000, -311.0000, 9.0000},
    {206.0000, -94.0000, 2.0000},
    {219.0000, -31.0000, 5.0000},
    {250.0000, -222.0000, 4.0000},
    {223.0000, -226.0000, 3.0000},
    {216.0000, 33.0000, 5.0000},
    {112.0000, -196.0000, 2.0000},
    {315.0000, -129.0000, 3.0000},
    {288.0000, -48.0000, 2.0000},
    {-318.0000, -192.0000, 2.0000},
    {252.0000, -88.0000, 4.0000},
    {248.0000, -164.0000, 5.0000},
    {252.0000, -84.0000, 4.0000},
    {293.0000, -130.0000, 3.0000},
    {53.0000, -331.0000, 8.0000},
    {174.0000, -126.0000, 2.0000},
    {173.0000, -175.0000, 4.0000},
    {315.0000, -84.0000, 3.0000},
    {257.0000, -61.0000, 2.0000},
    {216.0000, 0.0000, 5.0000},
    {172.0000, -221.0000, 3.0000},
    {1243.0000, 65.0000, 36.0000},
    {1235.0000, 66.0000, 36.0000},
    {1239.0000, 66.0000, 37.0000},
    {1315.0000, 279.0000, 32.0000},
    {1314.0000, 275.0000, 32.0000},
    {1425.0000, 358.0000, 21.0000},
    {1355.0000, 354.0000, 22.0000},
    {1365.0000, 304.0000, 23.0000},
    {1215.0000, 361.0000, 31.0000},
    {1216.0000, 356.0000, 30.0000},
    {1342.0000, 324.0000, 23.0000},
    {1303.0000, 320.0000, 22.0000},
    {1346.0000, 332.0000, 23.0000},
    {1358.0000, 151.0000, 25.0000},
    {1217.0000, 358.0000, 24.0000},
    {1425.0000, 294.0000, 20.0000},
    {1293.0000, 325.0000, 17.0000},
    {1290.0000, 326.0000, 17.0000},
    {1319.0000, 340.0000, 21.0000},
    {1274.0000, 246.0000, 22.0000},
    {1270.0000, 172.0000, 21.0000},
    {1321.0000, 288.0000, 21.0000},
    {1295.0000, 354.0000, 21.0000},
    {1238.0000, 221.0000, 23.0000},
    {1278.0000, 338.0000, 17.0000},
    {1347.0000, 317.0000, 25.0000},
    {1273.0000, 340.0000, 17.0000},
    {1246.0000, 422.0000, 31.0000},
    {1259.0000, 344.0000, 17.0000},
    {1211.0000, 271.0000, 22.0000},
    {1282.0000, 264.0000, 21.0000},
    {1276.0000, 189.0000, 23.0000},
    {1295.0000, 390.0000, 20.0000},
    {1238.0000, 328.0000, 20.0000},
    {1363.0000, 203.0000, 21.0000},
    {1250.0000, 243.0000, 22.0000},
    {1252.0000, 201.0000, 22.0000},
    {1359.0000, 362.0000, 23.0000},
    {1314.0000, 277.0000, 32.0000},
    {1103.0000, 342.0000, 19.0000},
    {1106.0000, 352.0000, 21.0000},
    {1234.0000, 71.0000, 34.0000},
    {1416.0000, 323.0000, 21.0000},
    {1244.0000, 417.0000, 30.0000},
    {1243.0000, 419.0000, 30.0000},
    {1273.0000, 163.0000, 28.0000},
    {1269.0000, 167.0000, 27.0000},
    {1193.0000, 301.0000, 21.0000},
    {1218.0000, 271.0000, 22.0000},
    {1194.0000, 304.0000, 21.0000},
    {1426.0000, 357.0000, 29.0000},
    {1228.0000, 332.0000, 20.0000},
    {1193.0000, 304.0000, 21.0000},
    {1101.0000, 345.0000, 22.0000},
    {1266.0000, 341.0000, 17.0000},
    {1264.0000, 342.0000, 17.0000},
    {1029.0000, 361.0000, 22.0000},
    {1308.0000, 267.0000, 21.0000},
    {1262.0000, 343.0000, 17.0000},
    {1382.0000, 362.0000, 19.9043},
    {1477.1573, 350.1654, 20.0778},
    {1406.0000, 306.0000, 21.0000},
    {1374.0000, 360.0000, 20.0000},
    {1367.0000, 345.0000, 20.0000},
    {1411.0000, 374.0000, 30.0000},
    {1480.0000, 356.0000, 41.0000},
    {1368.0000, 347.0000, 20.0000},
    {1435.0000, 305.0000, 20.0000},
    {1371.0000, 326.0000, 21.0000},
    {1429.0000, 296.0000, 22.0000},
    {1431.0000, 301.0000, 22.0000},
    {1472.4014, 353.5856, 20.0000},
    {1374.0000, 340.0000, 19.2208},
    {1413.0000, 298.0000, 20.0000},
    {1485.0000, 366.0000, 30.0000},
    {1434.0000, 361.0000, 20.0000},
    {1412.0000, 301.0000, 20.0000},
    {1464.0000, 377.0000, 19.0000},
    {1373.0000, 358.0000, 20.0000},
    {1403.0000, 312.0000, 19.0000},
    {1456.0000, 353.0000, 19.0000},
    {1466.0000, 378.0000, 17.0000},
    {1378.0000, 355.0000, 19.0000},
    {1432.0000, 305.0000, 19.0000},
    {1396.0000, 336.0000, 19.0000},
    {1436.0000, 361.0000, 25.0000},
    {1419.0000, 328.0000, 19.0000},
    {1421.0000, 361.0000, 34.0000},
    {1380.0000, 357.0000, 19.0000},
    {1379.0000, 356.0000, 19.0000},
    {1434.0000, 367.0000, 19.0000},
    {1379.0000, 357.0000, 19.0000},
    {1380.0000, 356.0000, 19.0000},
    {1379.0000, 355.0000, 19.0000},
    {1453.0000, 349.0000, 19.0000},
    {1376.0000, 338.0000, 19.0000},
    {1434.0000, 307.0000, 19.0000},
    {1369.0000, 346.0000, 20.0000},
    {1377.0000, 340.0000, 20.0000},
    {1488.0000, 365.0000, 31.0000},
    {1451.0000, 369.0000, 20.0000},
    {1409.0000, 329.0000, 21.0000},
    {1479.0000, 357.0000, 21.0000},
    {1404.0000, 312.0000, 19.0000},
    {1482.0000, 348.0000, 19.0000},
    {1433.0000, 304.0000, 19.0000},
    {1377.0000, 365.0000, 23.0000},
    {1409.0000, 369.0000, 31.0000},
    {1418.0000, 301.0000, 21.0000},
    {1422.0000, 408.0000, 21.0000},
    {1379.0000, 364.0000, 21.0000},
    {1417.0000, 329.0000, 20.0000},
    {1377.0000, 340.0000, 20.0000},
    {1454.0000, 348.0000, 19.0000},
    {1488.0000, 365.0000, 32.0000},
    {1491.0000, 364.0000, 30.0000},
    {1379.0000, 339.0000, 20.0000},
    {1454.0000, 350.0000, 19.0000},
    {1412.0000, 333.0000, 21.0000},
    {1389.0000, 316.0000, 20.0000},
    {-85.8008, -201.5559, 9.9122},
    {246.6836, -47.2487, 6.1005},
    {183.2436, -255.5306, 5.2527},
    {426.1227, -143.5791, 27.5438},
    {487.2984, 195.4127, 20.7724},
    {772.5889, 303.8462, 36.5050},
    {956.4882, 416.8612, 42.4168},
    {640.0576, 300.8836, 28.7479},
    {634.4662, -143.8863, 36.9283},
    {802.1915, -92.5354, 49.8852},
    {1130.3748, 409.7022, 43.6111},
    {1550.2338, 140.7657, 36.8961},
    {1464.1074, 370.3283, 23.7977},
    {-297.6221, -202.3549, 5.7041},
    {1364.4609, 281.1328, 18.4766},
    {1329.7734, 314.5391, 18.4766},
    {1270.9062, 345.2344, 18.4766},
    {1227.1719, 341.6094, 18.4766},
    {1305.9297, 312.2656, 18.4766},
    {1318.7344, 301.2656, 18.4766},
    {1334.1484, 240.6797, 18.4766},
    {1316.6719, 325.0703, 18.4766},
    {238.5000, -222.2344, 0.4609},
    {126.6172, -201.0625, 0.4609},
    {276.7422, -201.0625, 0.4609},
    {226.6172, -201.0625, 0.4609},
    {214.0703, -292.0703, 0.4609},
    {1376.7734, 432.8047, 18.8723},
    {176.7734, -201.0625, 0.4609},
    {188.6562, -222.2344, 0.4609},
    {221.5156, -77.5234, 0.4609},
    {321.9375, -147.6406, 0.4609},
    {243.6875, -66.1641, 0.4609},
    {176.7734, -60.9609, 0.4609},
    {1248.7969, 184.3203, 18.4766},
    {343.4141, -136.1016, 0.4609},
    {293.6406, -136.1016, 0.4609},
    {143.1953, -136.0938, 0.4609},
    {1288.2500, 261.0078, 18.4766},
    {1277.5000, 248.2031, 18.4766},
    {1301.3516, 250.4688, 18.4766},
    {1290.3125, 237.1953, 18.4766},
    {221.5156, -27.6953, 0.4609},
    {288.5469, -82.4453, 0.4609},
    {1244.6875, 257.5156, 18.4766},
    {237.9170, 33.6639, 1.5804},
    {1325.9297, 358.0781, 18.4766},
    {1380.2266, 220.3125, 18.4766},
    {-33.4062, -348.7500, 10.3828},
    {-66.9613, -344.4798, 10.3589},
    {-68.2891, -361.6797, 10.3828},
    {-50.9490, -336.1016, 10.4414},
    {-291.8827, -216.5680, 6.4482},
    {-308.7706, -181.0382, 6.4482},
    {-42.3943, -316.8047, 10.5703},
    {-24.7075, -316.6484, 10.3828},
    {1457.6403, 173.7801, 27.4231},
    {1378.8047, 452.4141, 23.2812},
    {1329.4297, 317.6094, 23.0078},
    {1354.6562, 211.0859, 23.0078},
    {1262.8171, 172.6594, 23.0078},
    {1379.5859, 432.0469, 23.4777},
    {1351.8281, 288.3828, 23.0078},
    {1306.1641, 308.9062, 23.0078},
    {1311.3359, 277.7734, 23.0234},
    {1415.2650, 417.8363, 24.0177},
    {-289.1582, -181.5304, 5.4657},
    {1330.6328, 240.5781, 23.0078},
    {-267.4312, -224.1336, 5.7488},
    {1256.5078, 197.1172, 23.0078},
    {1504.5000, 385.6328, 23.4922},
    {1234.7958, 88.5742, 27.6020},
    {1232.3828, 125.7109, 26.3487},
    {1333.5625, 370.5234, 23.0234},
    {1117.6680, 357.6765, 31.0724},
    {1296.8047, 367.4062, 23.0234},
    {141.1953, -107.0078, 5.0312},
    {1267.7891, 344.8438, 23.0078},
    {1397.4375, 268.0625, 23.0078},
    {1387.5156, 291.5156, 23.0078},
    {1386.4062, 238.8984, 23.0078},
    {1222.8143, 359.6843, 23.0078},
    {1230.8516, 341.9219, 23.0078},
    {1247.6405, 413.8363, 30.6978},
    {1351.5859, 410.1172, 23.0234},
    {1301.0781, 253.9297, 23.0078},
    {241.7031, -80.7109, 5.0312},
    {274.6250, -151.7188, 5.0312},
    {1185.3583, 289.7420, 23.0078},
    {291.6797, -132.9766, 5.0312},
    {262.4375, -63.4141, 5.0312},
    {291.6797, -80.7109, 5.0312},
    {274.4141, -106.8672, 5.0312},
    {224.4062, -112.0000, 5.0312},
    {241.2188, -46.8281, 5.0312},
    {208.0547, -80.2109, 5.0312},
    {1133.2844, 315.0193, 21.8422},
    {1074.9207, 334.2767, 23.0078},
    {166.4297, -80.2109, 5.0312},
    {1017.4942, 348.6518, 24.0993},
    {221.8359, -63.4688, 5.0312},
    {291.1562, -171.5000, 5.0312},
    {129.7188, -68.8906, 5.0312},
    {173.9219, -62.9844, 5.0312},
    {241.2422, -146.6016, 5.0312},
    {1248.1484, 257.5000, 23.0078},
    {1278.2031, 244.4766, 23.0078},
    {174.7969, -170.1406, 5.0312},
    {-235.2422, -175.5078, 5.7488},
    {1209.9766, 294.0547, 23.0078},
    {1386.7031, 197.6641, 23.0078},
    {1427.6906, 198.5507, 24.7551},
    {1204.4297, 325.0000, 23.0078},
    {1284.8953, 219.0251, 23.0078},
    {934.4495, 360.0183, 24.6380},
    {203.8750, -13.4609, 5.0312},
    {224.4219, -173.9453, 5.0312},
    {191.1719, -32.7969, 5.0312},
    {185.7969, -138.8359, 5.0312},
    {224.4062, 38.1016, 6.0469},
    {124.4141, -147.1875, 5.0312},
    {157.6016, -149.8828, 5.0312},
    {241.1562, 13.1094, 5.9688},
    {-12.9766, -198.0312, 5.1094},
    {217.6745, -347.0840, 4.5734},
    {1227.2344, 209.8047, 23.0078},
    {1221.7109, 270.0391, 23.0078},
    {223.9375, -220.6953, 5.0312},
    {1274.6094, 323.1875, 23.0078},
    {324.4141, -94.3906, 5.0312},
    {341.6875, -132.9609, 5.0312},
    {191.1328, -246.8984, 5.0312},
    {241.7031, -202.9453, 5.0312},
    {1354.7422, 375.8984, 23.0234},
    {1225.7188, 238.8594, 23.2344},
    {216.4219, -298.9531, 4.9141},
    {182.1797, -286.3125, 5.0312},
    {274.1406, -203.1875, 5.0312},
    {223.9219, -272.9922, 5.0312},
    {201.0000, -328.4844, 5.2578},
    {282.7969, -220.2422, 5.0312},
    {241.1719, -247.5469, 5.0312},
    {329.7812, -64.8047, 5.0312},
    {1339.1094, 457.8594, 23.6641},
    {173.9453, -220.6953, 5.0312},
    {323.7109, -203.1484, 5.0312},
    {1321.9141, 343.2344, 23.0234},
    {1462.8359, 410.5312, 24.1126},
    {47.0625, -218.2266, 5.0312},
    {132.8047, -220.2109, 5.0312},
    {1316.6250, 481.9453, 23.6641},
    {198.5547, -205.6953, 5.0312},
    {-57.7969, -208.8594, 5.1094},
    {-186.9062, -186.6328, 5.1094},
    {188.7188, -194.6016, 5.0312},
    {101.8281, -203.3047, 5.0312},
    {141.2891, -186.8359, 5.0312},
    {323.8828, -150.7734, 5.0312},
    {-116.8750, -183.2656, 5.1094},
    {375.8672, -151.4062, 6.8438},
    {-60.3226, -296.9617, 5.5960},
    {-60.3226, -275.7914, 5.5960},
    {-60.3226, -286.3766, 5.5960},
    {-49.6168, -296.9617, 5.5960},
    {-49.6168, -275.7914, 5.5960},
    {-49.6168, -286.3766, 5.5960},
    {-112.8672, -388.8516, 0.3609},
    {0.5546, -371.5234, 19.5542},
    {1419.2194, 403.6987, 32.8587},
    {-74.5469, -366.1641, 18.4688},
    {1463.8828, 388.1216, 32.8587},
    {1526.5563, 370.9858, 32.4152},
    {-238.6172, -244.0156, 15.1094},
    {-187.4766, -320.2734, 14.2578},
    {1.0127, -287.1016, 18.9844},
    {-221.5781, -160.4297, 1.3359},
    {759.1276, -151.9968, 19.2574},
    {122.3594, -176.7500, 0.7031},
    {-169.5625, -172.0000, 0.7031},
    {776.0187, 339.5645, 19.2656},
    {222.4766, -137.1250, 0.6172},
    {613.1462, -144.3925, 31.7119},
    {322.3125, -188.9141, 0.7031},
    {1508.0234, 150.5443, 26.7855},
    {322.4062, -131.1094, 0.7031},
    {322.3359, -82.5078, 0.7031},
    {342.4531, -105.6094, 0.7031},
    {242.7500, -163.7344, 0.7734},
    {143.4531, -125.6562, 0.7031},
    {143.1953, -152.2109, 0.7031},
    {342.7891, -151.8438, 0.7031},
    {193.1172, -153.0000, 0.7031},
    {377.1719, -145.9682, 1.8669},
    {293.6250, -152.4844, 0.7031},
    {1632.3948, 114.7593, 31.1553},
    {1104.1852, 421.6385, 49.0870},
    {739.3984, 278.3750, 21.4592},
    {1062.2157, 444.3994, 48.2689},
    {1022.0680, 462.1205, 22.7892},
    {755.5312, 258.1406, 38.6694},
    {1300.2129, 148.0095, 22.3037},
    {1243.0938, 174.6328, 19.4531},
    {1256.0781, 144.9531, 18.8203},
    {728.8125, 293.5547, 14.6501},
    {1248.1875, 109.9531, 19.7266},
    {1002.4905, 423.0762, 21.7738},
    {792.3750, 353.8906, 19.7299},
    {790.3594, 371.4453, 19.4405},
    {744.4844, 347.3438, 19.5859},
    {736.3867, 313.9732, 19.0781},
    {822.8685, 347.7900, 20.2896},
    {925.5113, 379.4630, 20.4088},
    {972.1665, 383.2377, 20.7170},
    {875.3350, 361.3745, 20.3135},
    {670.5938, 303.7109, 19.3672},
    {756.8125, 367.1328, 20.9968},
    {509.7891, -134.9465, 35.0200},
    {469.2109, -135.9855, 24.0319},
    {547.2180, -138.7529, 35.2570},
    {1274.1875, 191.4609, 18.8203},
    {325.5938, 19.9531, 4.4062},
    {1550.0089, 134.4221, 27.3109},
    {1592.7422, 119.2344, 28.7266},
    {1210.2500, 203.0547, 18.8203},
    {1376.7188, 199.3203, 18.8203},
    {421.3906, -136.1813, 11.7618},
    {337.0295, 47.3687, 3.1641},
    {1299.8319, 168.1301, 18.8203},
    {501.8984, 213.3281, 12.5580},
    {562.3438, 264.8750, 17.1822},
    {609.6797, 297.2266, 18.9375},
    {1280.2642, 169.5247, 19.7325},
    {397.5570, 121.2125, 6.2213},
    {364.7083, 92.9526, 3.4581},
    {1469.4163, 166.3924, 23.6734},
    {1420.1484, 181.4609, 20.1172},
    {456.1406, 173.1016, 9.4289},
    {1280.1719, 485.9531, 19.2422},
    {1370.5156, 457.4766, 19.1406},
    {1334.4531, 474.0938, 19.2344},
    {1375.9242, 420.5802, 18.8203},
    {1414.6406, 434.4766, 19.9740},
    {242.5960, -361.7276, -0.0942},
    {173.1484, -271.8828, 0.7031},
    {223.4453, -246.8281, 0.6172},
    {219.0078, -326.9609, 1.0061},
    {296.4531, -372.6484, 2.8638},
    {218.6328, -292.1562, 0.6172},
    {1149.8401, 405.2289, 40.0276},
    {1359.1016, 382.1172, 18.8203},
    {1418.4292, 304.9863, 18.0156},
    {1324.8594, 353.7422, 18.8203},
    {1184.6956, 363.2200, 32.1350},
    {1296.2656, 388.3750, 18.8203},
    {1378.9453, 323.9435, 18.0156},
    {1384.8788, 358.8111, 18.0156},
    {1552.9062, 377.1875, 19.9432},
    {1489.1172, 387.6875, 19.9640},
    {1447.2722, 402.8398, 19.8011},
    {1437.8441, 337.5704, 18.0156},
    {273.3906, -189.6094, 0.7031},
    {-238.3594, -182.5078, 0.7031},
    {225.8516, -195.8125, 0.6172},
    {292.6641, -201.9922, 0.7031},
    {23.7578, -198.5625, 0.7031},
    {172.9688, -179.5547, 0.7031},
    {-389.8281, -517.2109, 19.0288},
    {-445.5553, -409.8347, 15.7313},
    {-406.7500, -462.7500, 17.8984},
    {-588.3672, -384.7578, 21.6250},
    {-509.9375, -388.3516, 15.9220},
    {242.7109, -221.6016, 0.6172},
    {-248.6328, -244.2969, 0.7031},
    {-251.2578, -213.4141, 0.7031},
    {257.2188, -280.9453, 0.6172},
    {247.4844, -298.5312, 0.6172},
    {242.4062, -271.9688, 0.6172},
    {-39.0547, -212.3906, 0.7031},
    {145.3672, -202.0391, 0.7031},
    {79.2969, -200.9297, 0.7031},
    {157.7734, -221.5547, 0.7578},
    {-106.9844, -203.3594, 0.7031},
    {108.2734, -221.3359, 0.7031},
    {243.7656, 0.8906, 1.6016},
    {221.3594, 38.8125, 1.7109},
    {222.7031, -12.0391, 0.7031},
    {192.3047, -31.1562, 0.7031},
    {-316.6404, -160.4457, 0.6687},
    {-296.9660, -206.4674, 0.5907},
    {678.7601, -152.0865, 27.1773},
    {1230.3125, 264.4922, 18.8203},
    {316.6107, 53.5685, 2.3743},
    {253.7422, 37.2105, 1.6016},
    {305.0469, 24.1641, 2.8906},
    {223.3984, -31.1094, 0.7188},
    {157.7109, -62.0156, 0.7031},
    {242.7578, -106.8906, 0.6172},
    {194.1250, -62.3203, 0.7031},
    {222.8359, -86.1016, 0.7031},
    {148.0469, -82.2422, 0.7031},
    {272.4922, -82.3984, 0.7031},
    {1039.0512, 471.8441, 46.8880},
    {308.5547, -62.1953, 0.7031},
    {292.7344, -106.8984, 0.6172},
    {242.6719, -61.9141, 0.7031},
    {1205.4376, 388.8637, 37.0642},
    {1322.8672, 300.0312, 18.8203},
    {1347.6875, 212.3984, 18.8203},
    {1338.2500, 259.7734, 18.8203},
    {1312.1797, 326.4766, 18.8203},
    {1272.9141, 360.0781, 18.8203},
    {1362.2188, 303.9531, 18.8203},
    {1410.6484, 281.1172, 18.8203},
    {1229.9688, 362.8281, 18.8203},
    {1411.1797, 252.5859, 18.8203},
    {1378.9766, 226.2891, 18.8203},
    {1368.6641, 279.5703, 18.8203},
    {1229.3750, 286.6094, 18.8203},
    {1198.0938, 314.1172, 18.8203},
    {1260.5391, 251.4922, 18.8203},
    {1233.8281, 221.8281, 18.8203},
    {-278.9025, -242.3170, 0.8197},
    {1272.3359, 322.4297, 18.8203},
    {1290.4922, 226.5703, 18.8203},
    {1316.3906, 247.8672, 18.8203},
    {1290.5547, 336.1406, 18.8203},
    {1284.4844, 262.1172, 18.8203},
    {1229.6797, 336.6328, 18.8203},
    {790.1202, -121.1636, 21.0835},
    {805.0359, -55.8494, 46.3802},
    {845.4229, -32.8072, 61.1648},
    {-3.2370, -5.0000, 1011.9179},
    {-3.2370, 11.0000, 1011.9179},
    {-3.2370, 14.0000, 1011.9179},
    {-0.2369, 27.0000, 1012.9179},
    {-2.2370, 26.0000, 1011.9179},
    {-3.2370, 27.0000, 1010.9179},
    {-5.2370, 26.0000, 1009.9179},
    {0.7631, 25.0000, 1006.9179},
    {-1.2369, 25.0000, 1007.9179},
    {-2.2370, 25.0000, 1008.9179},
    {-4.2370, 25.0000, 1009.9179},
    {-13.2370, -14.0000, 1007.9179},
    {-13.2370, 41.0000, 1005.9179},
    {-13.2370, -14.0000, 1005.9179},
    {1.7631, 15.0000, 1011.9179},
    {-4.2370, 27.0000, 1003.9179},
    {-2.2370, 26.0000, 1003.9179},
    {-4.2370, 27.0000, 1006.9179},
    {-2.2370, 26.0000, 1006.9179},
    {-4.2370, 27.0000, 1008.9179},
    {-2.2370, 26.0000, 1008.9179},
    {1.7631, 3.0000, 1011.9179},
    {-4.2370, 0.0000, 1011.9179},
    {-7.2370, 3.0000, 1011.9179},
    {-7.2370, 15.0000, 1011.9179},
    {-1.2369, 18.0000, 1011.9179},
    {-4.2370, 26.0000, 1011.9179},
    {4.7630, 16.0000, 1011.9179},
    {4.7630, 9.0000, 1011.9179},
    {4.7630, 16.0000, 1011.9179},
    {4.7630, 12.0000, 1011.9179},
    {4.7630, 12.0000, 1011.9179},
    {4.7630, 7.0000, 1011.9179},
    {4.7630, 7.0000, 1011.9179},
    {4.7630, 1.0000, 1011.9179},
    {4.7630, 1.0000, 1011.9179},
    {-2.2370, 26.0000, 1007.9179},
    {-3.2370, 26.0000, 1005.9179},
    {-7.2370, 26.0000, 1006.9179},
    {-0.2369, 0.0000, 1011.9179},
    {-2.2370, 24.0000, 1003.9179},
    {-7.2370, 27.0000, 1011.9179},
    {-7.2370, 7.0000, 1011.9179},
    {1.7631, 29.0000, 1011.9179},
    {1.7631, 10.0000, 1011.9179},
    {-0.2369, 26.0000, 1011.9179},
    {1.7631, 7.0000, 1011.9179},
    {-7.2370, 10.0000, 1011.9179},
    {-0.2369, 27.0000, 1008.9179},
    {-5.2370, 18.0000, 1011.9179},
    {-0.2369, 27.0000, 1003.9179},
    {-7.2370, 26.0000, 1008.9179},
    {-5.2370, 24.0000, 1008.9179},
    {-2.2370, 24.0000, 1008.9179},
    {-5.2370, 24.0000, 1006.9179},
    {-2.2370, 24.0000, 1006.9179},
    {-7.2370, 26.0000, 1003.9179},
    {-5.2370, 24.0000, 1003.9179},
    {-0.2369, 27.0000, 1006.9179},
    {-11.2164, 0.3314, 1010.4694},
    {-11.2164, 5.8486, 1010.4694},
    {-11.2164, 11.3658, 1010.4694},
    {-11.2164, 16.8831, 1010.4694},
    {662.1423, 247.8209, 20.7332},
    {656.9613, 246.7763, 20.7331},
    {606.0761, 236.5176, 20.7329},
    {651.7842, 245.7326, 20.7331},
    {641.4299, 243.6451, 20.7331},
    {631.0757, 241.5577, 20.7330},
    {646.6071, 244.6889, 20.7331},
    {636.2528, 242.6014, 20.7331},
    {667.3129, 248.8633, 20.7332},
    {776.9128, 244.3571, 45.1529},
    {778.1842, 239.2196, 45.1529},
    {707.5570, 221.2439, 44.6255},
    {712.7825, 221.2148, 44.6255},
    {619.6350, 239.5160, 20.7330},
    {611.2532, 237.5614, 20.7330},
    {707.5570, 221.2439, 42.0671},
    {616.4303, 238.6051, 20.7330},
    {691.6628, 213.9345, 37.2075},
    {602.5489, 241.1675, 20.7330},
    {603.1576, 237.7154, 20.7330},
    {774.0632, 249.5605, 45.1675},
    {678.3646, 216.6324, 27.5397},
    {632.5158, 214.6459, 25.5177},
    {639.4739, 215.8728, 25.5177},
    {625.5577, 213.4190, 25.5177},
    {587.9344, 199.6000, 25.2972},
    {590.4039, 185.5948, 25.2972},
    {589.1691, 192.5974, 25.2972},
    {569.7109, 226.4957, 23.3419},
    {557.4430, 224.3955, 23.3419},
    {563.5770, 225.4456, 23.3419},
    {641.0645, 282.4282, 17.2111},
    {638.2510, 273.9322, 26.1778},
    {662.7202, 255.6415, 26.1778},
    {665.8765, 290.1937, 26.1778},
    {609.2034, 246.7909, 26.1778},
    {642.6393, 293.9668, 26.1778},
    {640.5565, 250.0354, 26.1778},
    {617.4997, 288.4540, 26.1778},
    {661.1479, 273.0590, 26.1778},
    {610.8866, 267.4904, 26.1778},
    {727.7060, 215.0847, 53.9393},
    {752.8084, 228.1009, 57.1903},
    {724.7909, 215.3606, 53.5926},
    {761.9730, 222.4520, 52.1401},
    {779.7309, 225.4804, 48.4126},
    {775.6542, 243.0395, 48.4126},
    {777.7823, 234.3168, 48.4126},
    {805.0000, 358.0000, 21.0000},
    {763.0000, 375.0000, 22.8098},
    {775.0000, 349.0000, 22.0000},
    {787.0000, 351.0000, 22.0000},
    {747.3546, 225.1599, 54.8982},
    {726.8849, 215.7315, 54.1784},
    {752.2355, 227.2266, 57.4294},
    {724.7840, 215.3695, 54.9877},
    {726.8849, 215.7315, 52.9480},
    {724.7840, 215.3695, 53.7573},
    {752.2355, 227.2266, 56.1990},
    {699.4831, 222.4236, 36.2324},
    {707.6324, 220.4042, 40.9749},
    {698.4901, 219.5906, 37.9021},
    {1368.0316, 230.3248, 19.5708},
    {1249.3097, 325.7366, 20.1028},
    {172.9586, -168.5856, 2.0968},
    {251.0025, -26.0120, 1.5389},
    {-839.4610, 182.0160, 4.7405},
    {-810.1120, 204.2860, 4.7405},
    {-816.8520, 210.6560, 4.7405},
    {-824.9920, 217.7160, 4.7405},
    {-832.9620, 225.2660, 4.7405},
    {-840.3220, 230.5060, 4.7405},
    {-847.8020, 234.0560, 4.7405},
    {-854.0420, 241.1160, 4.7405},
    {-861.0220, 249.6460, 4.7405},
    {-868.0920, 248.0960, 4.7405},
    {-864.6920, 238.5660, 4.7405},
    {-861.5330, 225.5360, 4.7405},
    {-859.4730, 213.9560, 4.7405},
    {-857.7870, 201.9770, 4.7405},
    {-856.2580, 190.9740, 4.7405},
    {-820.2790, 205.2910, 12.0483},
    {-847.9300, 205.2910, 12.0483},
    {-850.3710, 225.5870, 12.0483},
    {-819.4620, 196.5860, 4.7405},
    {-830.5520, 189.7960, 4.7405},
    {-843.3720, 165.1460, 4.7405},
    {-853.1820, 175.4860, 4.7405},
    {-830.6280, 202.7790, 5.5023},
    {-848.8860, 218.5070, 5.5023},
    {-852.2490, 157.4870, 5.5023},
    {-849.4110, 184.6560, 5.3423},
    {-852.1780, 201.1670, 5.3423},
    {-858.5340, 233.1790, 5.3423},
    {-839.7140, 195.4940, 3.1242},
    {-834.5870, 217.1150, 5.5023},
    {-820.2670, 207.2100, 5.5023},
    {-834.2450, 213.9230, 3.4346},
    {-869.0540, 153.6340, 6.6232},
    {-868.2340, 162.8640, 6.6232},
    {-868.2340, 170.8340, 6.6232},
    {-868.2340, 179.2040, 6.6232},
    {-868.3740, 186.7740, 6.6232},
    {-868.8240, 194.7340, 6.6232},
    {-870.1450, 205.1240, 6.6232},
    {-871.8350, 215.1240, 6.6232},
    {-874.7460, 227.9040, 6.6232},
    {-878.1560, 238.7440, 6.6232},
    {-881.6570, 248.7240, 6.6232},
    {-886.1190, 258.8990, 6.6232},
    {-890.4690, 268.3360, 6.6232},
    {-894.3910, 277.0270, 6.6232},
    {-899.0280, 289.9570, 6.6232},
    {-903.1160, 303.2020, 6.6232},
    {-905.4430, 313.0570, 6.6232},
    {-907.1570, 323.3540, 6.6232},
    {-908.7700, 335.6930, 6.6232},
    {-909.3990, 345.5670, 6.6232},
    {-909.2760, 357.3270, 6.6232},
    {-908.4980, 368.6900, 6.6232},
    {-907.6430, 381.4570, 6.6232},
    {-905.6000, 392.1720, 6.6232},
    {-902.9860, 402.8840, 6.6232},
    {-900.7970, 412.4370, 6.6232},
    {-897.0530, 422.1970, 6.6232},
    {-893.4700, 429.9160, 6.6232},
    {-890.2780, 436.7910, 6.6232},
    {-886.7750, 444.3370, 6.6232},
    {-882.4890, 453.0210, 6.6232},
    {-876.9570, 461.9270, 6.6232},
    {-866.7230, 475.5590, 6.6232},
    {-813.7490, 231.1720, 7.7892},
    {-823.1100, 237.0920, 7.7892},
    {-834.0210, 244.0850, 7.7892},
    {-844.7140, 253.0960, 7.7892},
    {-853.3830, 261.7180, 7.7892},
    {-861.7550, 271.4520, 7.7892},
    {-869.3870, 283.2010, 7.7892},
    {-875.8510, 295.9410, 7.7892},
    {-880.3770, 307.5660, 7.7892},
    {-885.2230, 320.6670, 7.7892},
    {-886.8270, 333.6470, 7.7892},
    {-888.1200, 344.4880, 7.7892},
    {-888.6500, 354.8400, 7.7892},
    {-887.7620, 366.5870, 7.7892},
    {-886.3950, 376.9880, 7.7892},
    {-883.7030, 387.4760, 7.7892},
    {-879.9190, 399.1080, 7.7892},
    {-874.7550, 410.3960, 7.7892},
    {-869.2930, 419.7100, 7.7892},
    {-862.9940, 429.5540, 7.7892},
    {-856.3810, 438.3110, 7.7892},
    {-848.7920, 445.7590, 7.7892},
    {-840.7140, 453.6490, 7.7892},
    {-830.8120, 461.2530, 7.7892},
    {-819.8920, 468.2000, 7.7892},
    {-809.2670, 473.4490, 7.7892},
    {-798.0260, 477.7070, 7.7892},
    {-787.2660, 480.9950, 7.7892},
    {-880.9870, 365.5740, 2.5800},
    {-880.2910, 370.8590, 2.5800},
    {-872.6790, 399.9260, 2.6100},
    {-871.1290, 403.6680, 2.6100},
    {-867.5650, 410.0520, 2.9400},
    {-821.2150, 458.4840, 3.3454},
    {-819.6590, 455.7680, 3.3454},
    {-830.1500, 453.7500, 2.9400},
    {-851.9170, 485.0410, 12.1537},
    {-837.1670, 501.1610, 12.1537},
    {-816.6680, 514.7210, 12.1537},
    {-855.2440, 484.1130, 4.5247},
    {-847.2340, 493.4930, 4.5247},
    {-833.2340, 506.2930, 4.5247},
    {-820.1830, 513.9830, 4.5247},
    {-808.6830, 519.6530, 4.5247},
    {-799.2330, 526.0830, 4.5247},
    {-851.0110, 490.1210, 5.1123},
    {-840.7480, 500.6250, 5.1123},
    {-826.5720, 512.7510, 5.1123},
    {-812.8560, 521.7960, 5.1123},
    {-802.1470, 523.0910, 12.1537},
    {-736.0120, 523.9680, 3.7836},
    {-803.6259, 201.6260, 3.9100},
    {-812.4460, 213.0361, 3.9100},
    {-822.8465, 222.3360, 3.9100},
    {-834.1569, 229.8561, 3.9100},
    {-845.9673, 237.3661, 3.9100},
    {-856.1374, 247.1560, 3.9100},
    {-866.9370, 258.0359, 3.9100},
    {-877.3381, 268.5060, 3.9100},
    {-884.5582, 280.8758, 3.9100},
    {-891.0186, 293.9057, 3.9100},
    {-895.8574, 309.0458, 3.9100},
    {-899.0177, 324.6058, 3.9100},
    {-901.7278, 340.8859, 3.9100},
    {-901.7278, 358.9058, 3.9100},
    {-901.2175, 372.0257, 3.9100},
    {-899.5978, 385.3058, 3.9100},
    {-895.6775, 396.8659, 3.9100},
    {-889.8500, 412.0764, 3.9100},
    {-882.2515, 425.5606, 3.9100},
    {-873.8237, 438.3904, 3.9100},
    {-865.1057, 449.7492, 3.9100},
    {-857.6331, 459.6735, 3.9100},
    {-813.8964, 196.1860, 3.9100},
    {-823.4269, 189.5959, 3.9100},
    {-832.2767, 179.5659, 3.9100},
    {-839.5476, 168.1560, 3.9100},
    {-844.5576, 156.2660, 3.9100},
    {-854.8574, 147.2660, 3.9100},
    {-858.3273, 158.6160, 3.9100},
    {-858.3273, 172.0258, 3.9100},
    {-858.0070, 184.5559, 3.9100},
    {-858.8375, 195.1759, 3.9100},
    {-859.6373, 206.2758, 3.9100},
    {-862.4090, 219.2558, 3.9100},
    {-864.8296, 230.1258, 3.9100},
    {-868.5995, 242.6157, 3.9100},
    {-871.8999, 252.0056, 3.9100},
    {-873.2819, 261.6040, 4.6503},
    {-881.8697, 274.1457, 4.6503},
    {-888.5573, 287.1159, 4.6503},
    {-894.4755, 300.8553, 4.6503},
    {-898.5896, 316.8919, 4.6503},
    {-900.7063, 332.1698, 4.6503},
    {-903.0570, 349.3676, 4.6503},
    {-901.9825, 365.5201, 4.6503},
    {-901.1975, 378.7368, 4.6503},
    {-897.5577, 391.2302, 4.6503},
    {-892.9613, 404.8875, 4.6503},
    {-886.5917, 419.4249, 4.6503},
    {-877.9951, 432.2967, 4.6503},
    {-870.1036, 444.1653, 4.6503},
    {-861.7157, 454.6045, 4.6503},
    {-874.0411, 113.4160, 6.5856},
    {-860.5335, 123.9962, 6.5856},
    {-877.2096, 353.4143, 2.7200},
    {-879.5537, 353.8293, 2.4300},
    {-880.9013, 353.9141, 2.4300},
    {-880.8679, 361.9047, 3.4400},
    {-879.2020, 374.7396, 3.4400},
    {-877.9131, 379.9078, 2.4600},
    {-878.6893, 377.0095, 2.4600},
    {-876.5312, 385.0659, 2.4600},
    {-876.4213, 388.0348, 2.7300},
    {-873.9133, 392.9038, 3.4400},
    {-872.5662, 395.6291, 3.4400},
    {-863.3956, 417.0444, 2.7300},
    {-861.5383, 419.4130, 2.7300},
    {-859.8587, 422.1875, 2.7300},
    {-792.2568, 469.7438, 1.7848},
    {-836.4570, 448.1778, 2.7300},
    {-843.2355, 442.4629, 2.7300},
    {-807.8350, 154.7970, 7.3380},
    {-825.1750, 135.9570, 8.0752},
    {-845.6350, 111.1570, 9.3452},
    {-868.7160, 95.2374, 12.3152},
    {-868.7160, 66.8974, 19.4752},
    {-883.9760, 45.5655, 26.0952},
    {-882.4980, 23.8689, 28.4752},
    {-830.8550, 50.4925, 24.5909},
    {-810.7140, 75.4623, 21.7352},
    {-802.2550, 94.7574, 13.4352},
    {-782.1210, 112.3590, 11.6352},
    {-751.4960, 71.6601, 21.6351},
    {-762.8730, 51.0516, 29.5351},
    {-707.7500, 57.0485, 30.2651},
    {-695.9710, 92.9121, 19.4251},
    {-710.8710, 101.1380, 15.8151},
    {-836.3380, 88.3265, 13.0140},
    {-866.3450, 87.6956, 11.9530},
    {-842.9850, 61.7659, 18.1408},
    {-874.9060, 63.2371, 18.8808},
    {-882.3870, 65.5313, 19.3408},
    {-764.1770, 92.1014, 24.1649},
    {-780.3640, 57.1024, 36.2963},
    {-698.9470, 69.6307, 35.6243},
    {-855.5950, 39.2755, 26.1802},
    {-723.4600, 56.6776, 28.3236},
    {-768.1200, 56.6776, 29.0636},
    {-828.8010, 91.9777, 12.2836},
    {-817.9150, 128.8780, 9.9397},
    {-780.3890, 35.7196, 35.2162},
    {-800.5090, 84.7305, 21.9428},
    {-855.1190, 57.3923, 23.5532},
    {-801.3770, 133.5110, 9.0757},
    {-801.2150, 134.6140, 8.3530},
    {-794.5110, 118.7050, 10.1950},
    {-792.1170, 114.5130, 10.8357},
    {-790.8530, 112.3160, 11.1006},
    {-803.0950, 114.6670, 11.1058},
    {-812.5980, 119.7690, 9.7687},
    {-792.9590, 117.5720, 10.2011},
    {-828.6630, 116.4170, 10.2765},
    {-796.6280, 115.8460, 10.5716},
    {-796.6280, 116.7350, 10.4324},
    {-797.2090, 116.1420, 10.5252},
    {-808.2220, 132.8890, 9.8865},
    {-823.2260, 127.5880, 9.6065},
    {-805.5090, 130.8690, 9.1136},
    {-833.8610, 142.4580, 10.7296},
    {-831.4590, 123.8630, 9.9730},
    {-831.4590, 125.2330, 9.9361},
    {-829.9690, 124.6030, 10.0165},
    {-826.4180, 121.4860, 9.6816},
    {-832.9020, 122.5020, 9.6548},
    {-837.4810, 117.7520, 11.3378},
    {-837.7660, 113.3400, 10.8377},
    {-812.8510, 97.6130, 13.3019},
    {-809.5390, 98.7442, 12.9458},
    {-811.3560, 101.4490, 12.4359},
    {-818.6820, 100.0580, 12.7719},
    {-823.4370, 101.1530, 11.6384},
    {-832.9940, 84.1142, 14.9711},
    {-829.0290, 84.9136, 14.6155},
    {-828.0100, 89.5319, 14.3979},
    {-845.5250, 102.3920, 12.2339},
    {-856.4760, 100.4490, 13.0939},
    {-848.2730, 36.0200, 30.0403},
    {-809.7480, 127.0100, 12.5250},
    {-825.3920, 104.6260, 14.9752},
    {-851.7270, 89.6317, 17.9266},
    {-822.2740, 50.1999, 38.2678},
    {-774.4270, 80.1816, 19.0168},
    {-772.8170, 83.5691, 18.6272},
    {-776.6060, 81.9991, 18.9872},
    {-763.1970, 85.6124, 18.5313},
    {-768.9130, 81.3621, 18.4135},
    {-768.6260, 84.5686, 18.2682},
    {-772.4100, 81.9188, 21.7660},
    {-707.8260, 59.2492, 32.1050},
    {-708.0200, 59.9530, 28.7350},
    {-818.9520, 133.8320, 10.2133},
    {-812.0420, 103.4820, 12.1933},
    {-849.0720, 107.2420, 11.2133},
    {-841.5120, 80.8724, 15.7033},
    {-871.0920, 57.6945, 24.3308},
    {-876.9320, 27.8856, 29.6545},
    {-807.7420, 28.0744, 32.2877},
    {-806.6420, 42.8558, 31.6392},
    {-786.0500, 52.1129, 30.0051},
    {-796.9130, 77.0901, 23.1379},
    {-817.3430, 132.8990, 10.0102},
    {-809.5270, 103.2250, 12.0902},
    {-832.6310, 85.5695, 14.0702},
    {-847.4630, 104.3050, 11.5101},
    {-859.1080, 87.4977, 15.0385},
    {-870.2840, 66.4970, 20.5548},
    {-857.3460, 46.6926, 26.2137},
    {-880.3940, 24.9413, 30.6351},
    {-877.3240, 46.2177, 26.2777},
    {-810.1150, 43.4460, 31.8514},
    {-784.7240, 55.9675, 29.1236},
    {-767.1800, 94.7425, 16.7382},
    {-727.2590, 49.7110, 29.9474},
    {-747.0320, 49.4313, 28.5703},
    {-745.9670, 67.7247, 23.5557},
    {-768.8980, 41.6036, 31.9245},
    {-805.7420, 73.2995, 23.9486},
    {-839.8170, 29.4225, 30.6029},
    {-745.2450, 57.9526, 27.2632},
    {-724.8350, 67.7581, 27.3864},
    {-749.9430, 36.3699, 32.7668},
    {-752.6150, 40.0132, 32.7771},
    {-697.4770, -8.0234, 63.7813},
    {-727.3430, 92.9791, 19.4705},
    {-516.9510, -208.3820, 78.1089},
    {-519.4730, -200.0250, 78.1089},
    {-509.4800, -211.0130, 78.0991},
    {-519.9140, -212.0200, 78.0074},
    {-484.5340, -197.6030, 78.1089},
    {-1308.4040, -432.1200, 34.7570},
    {-944.3100, -229.7000, 38.3300},
    {-934.4220, -242.2600, 37.6850},
    {-926.7510, -234.2810, 40.5510},
    {-935.8720, -213.6810, 42.4170},
    {-949.4240, -221.1770, 38.9330},
    {-950.4650, -209.8520, 40.1550},
    {-952.9000, -233.4740, 37.8430},
    {-948.5250, -240.3280, 37.2610},
    {-944.2510, -248.1540, 39.3010},
    {-620.3770, -41.2920, 62.6080},
    {-629.3830, -50.3100, 63.8090},
    {-620.3720, -51.1260, 64.1020},
    {-630.3520, -41.6010, 65.2900},
    {-615.5550, -37.9560, 62.1620},
    {-624.0550, -33.6240, 62.6210},
    {-486.7040, 211.0790, 8.3340},
    {-484.3210, 212.4220, 8.7630},
    {-478.2430, 200.6670, 8.4120},
    {-484.0670, 226.3290, 9.7040},
    {-471.8690, 220.1120, 8.3190},
    {-487.8380, 203.0320, 8.1680},
    {-475.8340, 213.5210, 7.5310},
    {-484.8230, 218.0450, 7.9670},
    {-199.4080, -112.4640, 2.5770},
    {-209.0920, -119.7550, 2.5770},
    {-211.5130, -107.0440, 4.4670},
    {-200.1430, -124.4540, 2.3970},
    {-206.7460, -130.6730, 2.3370},
    {-189.2800, -110.1090, 2.3970},
    {-186.8540, -123.2770, 2.6070},
    {868.8670, -25.6770, 62.8100},
    {878.1540, -15.2760, 62.6900},
    {864.2220, -10.8060, 65.8900},
    {857.5760, -27.1460, 62.5910},
    {861.7650, -35.0420, 62.4240},
    {871.7950, -36.0270, 62.5100},
    {881.0280, -32.4560, 64.8800},
    {-915.4451, -1313.2291, 33.5589},
    {-900.4342, -1356.6012, 29.7425},
    {-930.6902, -1309.0784, 29.0488},
    {-896.7971, -1319.9719, 29.1580},
    {-881.3439, -1328.0632, 29.1580},
    {-865.3467, -1385.9111, 35.7927},
    {-861.4698, -1331.0774, 33.5589},
    {-856.8988, -1365.7450, 30.7595},
    {-926.1252, -1361.1040, 35.6417},
    {-891.3315, -1328.7151, 29.1580},
    {-1693.6759, -919.4173, 67.2546},
    {-1678.4725, -929.2863, 67.7433},
    {-1671.1068, -939.2732, 67.2546},
    {-1680.3185, -940.8723, 67.7433},
    {-1684.3221, -938.6208, 67.7433},
    {-1671.7428, -921.4080, 67.2546},
    {-1680.2865, -951.2863, 67.2546},
    {-1682.0559, -917.7612, 67.2546},
    {-1686.9179, -929.6555, 69.4484},
    {-1695.6177, -941.9116, 67.7433},
    {-1682.9474, -908.0847, 67.2546},
    {-1669.7570, -929.3994, 67.2546},
    {-536.5005, -1766.1883, 30.6620},
    {-506.6656, -1804.7018, 26.5027},
    {-552.5988, -1787.3355, 26.5027},
    {-581.9849, -1735.4833, 26.5027},
    {-527.7784, -1727.7114, 26.5027},
    {-486.5343, -1738.8607, 26.5027},
    {-553.6705, -1746.6440, 30.5280},
    {-499.2874, -1757.0098, 29.5270},
    {-526.0103, -1788.0222, 30.3669},
    {-491.0873, -1774.3518, 26.5027},
    {-545.2204, -1810.5179, 26.5027},
    {-514.2208, -1758.8848, 26.5027},
    {-584.4037, -1775.1796, 30.8909},
    {-482.8692, -1791.9863, 30.5909},
    {-507.0002, -1735.9478, 30.8626},
    {-170.9966, -1698.1508, 84.4779},
    {-174.7302, -1710.3166, 85.1205},
    {-168.9028, -1701.8822, 84.3887},
    {-175.4011, -1691.8073, 84.4347},
    {-151.0040, -1693.3877, 86.3213},
    {-163.8546, -1724.8378, 89.4979},
    {186.4456, -1673.0646, 106.5080},
    {200.4163, -1657.8562, 110.2229},
    {184.1523, -1691.2953, 110.2229},
    {206.0095, -1682.5115, 109.2848},
    {614.7160, -1742.4860, 1.7230},
    {614.3740, -1830.3670, 1.9030},
    {586.8840, -1842.1940, 1.9030},
    {579.4960, -1871.9580, 1.9030},
    {564.5000, -1901.6710, 1.9050},
    {592.0330, -1907.1770, 1.8990},
    {619.2410, -1912.8380, 1.8990},
    {656.5670, -1827.2340, 1.9030},
    {580.8800, -1811.2090, 1.9050},
    {606.8170, -1779.4730, 1.8210},
    {595.2780, -1756.0830, 1.9540},
    {603.1850, -1718.3190, 1.7970},
    {593.8110, -1690.6810, 2.1930},
    {593.4220, -1668.8890, 2.2550},
    {593.0370, -1647.0740, 2.3050},
    {592.7360, -1620.3180, 2.3340},
    {606.8930, -1593.2500, 2.1440},
    {648.6640, -1599.1330, 2.0150},
    {642.9280, -1612.9200, 1.9900},
    {681.7340, -1606.1290, 2.3930},
    {709.0360, -1624.2510, 2.5110},
    {718.9520, -1654.1220, 2.5440},
    {727.9110, -1681.6420, 2.5690},
    {740.5070, -1680.3630, 2.6510},
    {692.1060, -1683.3040, 2.3340},
    {719.7310, -1655.7170, 2.5260},
    {727.6080, -1681.1840, 2.5720},
    {762.7210, -1743.3750, 2.8100},
    {758.2790, -1774.7690, 2.8830},
    {732.9980, -1792.1280, 2.6120},
    {686.9360, -1801.8150, 2.3440},
    {739.0210, -1824.4330, 2.6680},
    {766.6340, -1654.1770, 2.7470},
    {779.2680, -1672.0230, 2.7370},
    {749.0040, -1707.0290, 2.7050},
    {800.7560, -1382.5810, 2.7800},
    {827.3520, -1365.5160, 2.5000},
    {850.1840, -1371.1690, 2.2510},
    {875.5770, -1377.7190, 1.9700},
    {900.4090, -1384.5000, 1.7510},
    {930.1870, -1393.2890, 1.6010},
    {956.0000, -1401.1210, 1.5540},
    {983.5890, -1409.7240, 1.7470},
    {1012.4520, -1419.5890, 1.6310},
    {1043.1420, -1430.5990, 1.7560},
    {1071.3510, -1442.1570, 1.7950},
    {1096.9330, -1454.7260, 1.7720},
    {1135.1890, -1490.2650, 1.6720},
    {1142.6210, -1516.0810, 1.6250},
    {1140.9270, -1543.6920, 1.4770},
    {1126.8150, -1573.4550, 1.4440},
    {1112.7610, -1590.1660, 1.4650},
    {1088.2110, -1607.5410, 1.4330},
    {1060.9120, -1619.3540, 1.5890},
    {1036.7040, -1622.6800, 1.6220},
    {1008.5620, -1610.9580, 1.6190},
    {981.1240, -1592.9070, 1.6230},
    {955.9520, -1587.3860, 1.6700},
    {923.4670, -1577.1910, 1.8460},
    {900.8770, -1599.3420, 1.9620},
    {889.4170, -1626.0570, 2.0100},
    {918.5650, -1562.2040, 1.9090},
    {867.0560, -1589.5830, 2.2540},
    {858.0540, -1582.7380, 2.4370},
    {835.0710, -1554.9950, 2.8000},
    {835.7610, -1526.3950, 2.8550},
    {814.3640, -1515.6920, 3.0190},
    {795.7950, -1494.2930, 3.0290},
    {816.8340, -1391.5400, 2.7410},
    {829.0050, -1420.0770, 2.7140},
    {820.5350, -1432.4520, 2.8040},
    {798.7760, -1427.0880, 2.8330},
    {784.6830, -1432.1250, 2.8870},
    {842.5950, -1393.0680, 2.5030},
    {869.0500, -1400.0390, 2.2560},
    {890.8850, -1407.9980, 2.0690},
    {888.0680, -1427.9700, 2.1420},
    {851.1610, -1427.0660, 2.4890},
    {869.4320, -1432.9980, 2.3500},
    {849.7090, -1446.0930, 2.5730},
    {862.8080, -1463.3530, 2.5120},
    {839.7280, -1464.5830, 2.7520},
    {806.4700, -1466.1840, 2.9640},
    {824.2280, -1473.1930, 2.9210},
    {855.6910, -1483.4050, 2.6650},
    {850.9610, -1516.5460, 2.7040},
    {873.0480, -1522.5510, 2.4750},
    {887.4340, -1556.5350, 2.2060},
    {880.1670, -1568.4640, 2.2460},
    {856.2440, -1561.7780, 2.5070},
    {834.4110, -1538.1650, 2.8150},
    {800.0200, -1514.6750, 3.0690},
    {807.2290, -1543.9170, 3.0220},
    {797.3710, -1556.3110, 2.9950},
    {939.3010, -1551.3350, 1.8230},
    {957.6330, -1545.0760, 1.7570},
    {967.5410, -1551.2680, 1.7130},
    {988.4910, -1544.0020, 1.6840},
    {998.3260, -1552.2330, 1.6460},
    {1018.8610, -1569.4770, 1.5530},
    {1045.2390, -1584.1460, 1.5810},
    {1105.5230, -1544.2260, 1.5090},
    {1069.6850, -1528.6560, 1.5910},
    {1048.2080, -1515.4220, 1.6610},
    {1025.6560, -1504.2050, 1.7020},
    {989.0210, -1490.7390, 1.7710},
    {965.3930, -1484.3790, 1.8230},
    {947.2060, -1479.5150, 1.8930},
    {915.8200, -1471.3000, 2.0680},
    {896.1760, -1469.9660, 2.2170},
    {868.8460, -1471.1800, 2.4880},
    {896.1060, -1461.6490, 2.1870},
    {917.7730, -1463.6480, 2.0380},
    {957.8940, -1473.9520, 1.8480},
    {1037.7660, -1501.2440, 1.7370},
    {1058.1410, -1510.2310, 1.6610},
    {1084.1540, -1524.2290, 1.5820},
    {1116.4620, -1537.4140, 1.5220},
    {839.5680, -1422.7730, 2.5680},
    {895.6620, -1554.4150, 2.0980},
    {880.7770, -1520.3000, 2.3450},
    {872.9320, -1500.9440, 2.4450},
    {864.6980, -1504.2900, 2.5750},
    {862.5760, -1478.3350, 2.5280},
    {799.6000, -1475.2100, 3.0120},
    {897.2250, -1437.6180, 2.1170},
    {909.9250, -1437.4640, 2.0250},
    {911.3620, -1432.6540, 1.9770},
    {926.9670, -1442.9790, 1.9380},
    {945.1880, -1443.6710, 1.8620},
    {960.7090, -1453.3760, 1.8260},
    {977.4900, -1454.3280, 1.8000},
    {994.5000, -1464.2740, 1.7930},
    {924.0380, -1415.3530, 1.8950},
    {949.8140, -1423.4720, 1.8580},
    {975.4410, -1432.1780, 1.7960},
    {1003.2580, -1441.4140, 1.7890},
    {1033.0840, -1452.4710, 1.7620},
    {1061.3590, -1463.5290, 1.7600},
    {1083.9590, -1474.3200, 1.6710},
    {1068.2800, -1507.0920, 1.6160},
    {1069.4600, -1478.8790, 1.7310},
    {914.5260, -1514.7760, 2.0780},
    {915.6410, -1498.9700, 2.0500},
    {925.1720, -1506.1640, 2.0000},
    {948.3740, -1507.4220, 1.8660},
    {937.9240, -1511.5790, 1.9120},
    {920.0950, -1518.5210, 1.9950},
    {921.5420, -1545.6560, 1.9520},
    {893.5940, -1507.8300, 2.2590},
    {809.1640, -1576.2110, 2.8720},
    {801.6280, -1566.9630, 2.9650},
    {528.5440, -1318.2710, 3.1750},
    {525.3390, -1344.3380, 2.8710},
    {555.1240, -1319.8250, 2.3820},
    {557.7640, -1345.1430, 2.4800},
    {578.0520, -1346.8130, 2.3210},
    {581.0030, -1322.2840, 2.0990},
    {611.4990, -1325.2660, 1.9550},
    {606.9940, -1349.2000, 2.1240},
    {631.9350, -1352.6580, 2.0140},
    {637.1610, -1329.1220, 1.9910},
    {650.2800, -1329.9700, 1.9160},
    {654.2640, -1355.2500, 1.9590},
    {679.8900, -1359.4260, 2.4220},
    {684.6340, -1336.4960, 2.1180},
    {705.7040, -1340.1080, 2.2760},
    {701.8750, -1362.8950, 2.4630},
    {710.8200, -1370.7070, 2.4400},
    {730.6170, -1344.6510, 2.4880},
    {730.4430, -1379.4570, 2.5730},
    {752.1780, -1372.3020, 2.7040},
    {755.4550, -1349.4900, 2.7000},
    {780.0820, -1354.6220, 2.7690},
    {775.6680, -1376.9080, 2.7900},
    {799.1730, -1382.0960, 2.7790},
    {804.7740, -1360.3210, 2.6540},
    {707.4230, -1384.1860, 2.4640},
    {688.0400, -1400.0120, 2.2810},
    {657.3670, -1376.7160, 1.9780},
    {658.6560, -1399.6870, 1.9550},
    {665.4480, -1421.6030, 2.0280},
    {667.6730, -1448.4680, 1.8910},
    {548.3190, -1362.9550, 2.7430},
    {555.5510, -1390.7390, 2.4450},
    {547.7900, -1418.1760, 2.6670},
    {555.0220, -1447.5880, 2.3870},
    {551.3360, -1472.6780, 2.5210},
    {573.4270, -1467.7530, 2.2340},
    {592.6240, -1476.2300, 2.1230},
    {622.0640, -1468.1490, 1.8920},
    {648.6250, -1475.7690, 1.9720},
    {669.9420, -1475.9410, 2.1050},
    {695.5440, -1468.7450, 2.2950},
    {719.2820, -1476.4380, 2.5610},
    {696.7500, -1413.4730, 2.2490},
    {743.2490, -1405.1160, 2.6620},
    {752.5030, -1422.8200, 2.7470},
    {761.5120, -1439.8330, 2.8310},
    {748.4850, -1460.0790, 2.7640},
    {741.2260, -1477.8750, 2.7480},
    {750.8640, -1491.5310, 2.8510},
    {773.6470, -1497.6740, 3.0250},
    {750.8520, -1532.4150, 2.9210},
    {737.1070, -1547.3510, 2.7730},
    {726.9550, -1574.7210, 2.6960},
    {761.1220, -1558.7480, 2.9440},
    {782.6200, -1555.1380, 3.0120},
    {719.1590, -1553.8180, 2.6820},
    {526.8630, -1318.8830, 2.8370},
    {678.1060, -1555.4950, 2.3490},
    {651.4830, -1536.7790, 2.1150},
    {642.6620, -1561.7490, 2.1190},
    {601.6280, -1496.0860, 1.9850},
    {594.9210, -1521.9320, 2.1890},
    {619.4350, -1539.7790, 2.0560},
    {603.1140, -1551.0800, 2.0870},
    {596.5000, -1577.9910, 2.2910},
    {645.9410, -1577.0190, 2.1430},
    {858.5310, -1582.7380, 2.4260},
    {878.3490, -1577.5520, 2.1870},
    {859.4280, -1612.8410, 2.2630},
    {839.4390, -1631.8890, 2.4330},
    {811.7800, -1639.1380, 2.6750},
    {860.5230, -1646.9940, 2.2240},
    {885.7230, -1637.3490, 2.0220},
    {897.1500, -1646.9470, 1.9280},
    {888.1690, -1684.1810, 2.1020},
    {859.0710, -1694.0100, 2.3480},
    {848.0810, -1668.5670, 2.3460},
    {828.6410, -1668.2080, 2.5300},
    {802.9800, -1676.1520, 2.6990},
    {799.6300, -1664.6700, 2.7140},
    {818.3530, -1697.3960, 2.6270},
    {819.3950, -1725.2200, 2.7300},
    {846.5870, -1720.6370, 2.5050},
    {878.8680, -1720.8870, 2.3250},
    {891.4720, -1740.7620, 2.2730},
    {918.7380, -1695.2220, 1.8230},
    {937.3890, -1723.5210, 1.9910},
    {925.5010, -1745.9370, 2.1280},
    {930.0710, -1782.1070, 2.1770},
    {908.3760, -1767.9290, 2.1060},
    {880.9090, -1779.5070, 2.4640},
    {852.2960, -1762.9010, 2.6070},
    {823.5470, -1768.8540, 2.8480},
    {823.3110, -1791.0780, 2.8810},
    {794.3540, -1834.3520, 2.8780},
    {821.8710, -1826.0560, 2.9380},
    {860.3840, -1828.3940, 2.6520},
    {877.2790, -1809.7380, 2.5310},
    {897.4640, -1830.8210, 2.2530},
    {929.1680, -1823.7840, 2.2370},
    {916.3370, -1875.0230, 2.2910},
    {914.3200, -1908.6940, 2.2950},
    {911.5000, -1955.5740, 2.2970},
    {878.8340, -1957.2230, 2.2950},
    {856.4770, -1955.8640, 2.2950},
    {826.8940, -1950.6920, 2.2960},
    {829.7420, -1903.7600, 2.2960},
    {831.7340, -1870.2050, 2.2940},
    {863.4860, -1874.3820, 2.5620},
    {884.4730, -1875.8710, 2.5620},
    {887.6390, -1910.7210, 2.2950},
    {857.0520, -1908.8850, 2.2950},
    {655.3140, -1805.4990, 2.1590},
    {621.4660, -1797.4370, 1.8990},
    {520.8670, -2011.7040, 2.5990},
    {517.7720, -1968.7900, 2.0180},
    {586.0030, -1975.2570, 1.8770},
    {563.6840, -1996.9340, 1.9380},
    {605.4820, -1995.1540, 1.9080},
    {1028.4660, -1473.1220, 1.5980},
    {1054.6390, -1484.1060, 1.7460},
    {1112.1400, -1496.0200, 1.6190},
    {1097.7250, -1572.7420, 1.5050},
    {1081.6740, -1584.4820, 1.5330},
    {1018.5240, -1526.1880, 1.6850},
    {1038.8200, -1539.8380, 1.5320},
    {794.9250, -1597.4210, 2.8810},
    {798.7020, -1622.0090, 2.7700},
    {787.1270, -1639.1400, 2.7760},
    {767.5760, -1620.1190, 2.8290},
    {739.4470, -1615.6130, 2.7460},
    {722.9010, -1602.8550, 2.6790},
    {697.8370, -1589.3560, 2.4880},
    {677.3700, -1586.0880, 2.3270},
    {783.8900, -1699.7930, 2.7530},
    {792.7510, -1724.2010, 2.7950},
    {684.4950, -1664.6030, 2.2770},
    {655.4510, -1646.8950, 2.1470},
    {629.4520, -1650.2260, 2.1300},
    {671.1040, -1630.3940, 2.2580},
    {641.5470, -1738.3390, 1.9550},
    {673.6550, -1749.7800, 2.1770},
    {700.2400, -1746.2420, 2.4120},
    {734.4880, -1757.8470, 2.6850},
    {701.7080, -1826.5310, 2.6680},
    {726.3700, -1833.4860, 2.6680},
    {717.7980, -1868.3310, 2.6680},
    {641.9230, -2001.8890, 1.9960},
    {683.4750, -1994.1210, 2.2000},
    {715.0090, -2020.1570, 2.3110},
    {755.9430, -2022.4980, 2.4880},
    {798.4540, -2047.6090, 3.3020},
    {834.2900, -2018.2350, 2.7380},
    {881.9640, -2026.0360, 3.9840},
    {904.5030, -1987.5690, 2.4350},
    {954.2370, -1989.6810, 3.4480},
    {980.7860, -1956.6900, 3.2410},
    {1010.7660, -1938.0340, 3.1400},
    {1046.9020, -1915.3330, 2.6130},
    {1049.9670, -1869.4770, 1.5040},
    {1087.8800, -1866.4620, 2.2730},
    {1085.6850, -1829.3830, 1.8210},
    {1110.5480, -1802.4170, 1.7450},
    {1081.8800, -1787.9480, 1.9300},
    {1085.4740, -1757.8960, 1.8390},
    {1049.1080, -1761.1940, 1.9520},
    {1031.4420, -1735.4970, 1.8620},
    {1004.7750, -1754.9660, 1.9580},
    {983.1040, -1729.9740, 1.9110},
    {952.4480, -1743.2600, 2.0380},
    {957.9490, -1785.5470, 2.2680},
    {993.9140, -1775.2390, 2.2680},
    {1016.8890, -1800.5400, 2.2690},
    {1054.6690, -1789.4820, 2.2680},
    {1034.9890, -1832.2250, 1.8690},
    {1007.7750, -1823.7910, 2.0430},
    {988.2370, -1837.5470, 1.9510},
    {959.0540, -1829.2110, 2.1560},
    {939.2210, -1841.6750, 2.0820},
    {626.3500, -1690.8690, 1.9820},
    {653.3600, -1685.7370, 2.2010},
    {-818.8517, -1051.4871, 30.7779},
    {-810.3369, -1054.5862, 30.7779},
    {-827.1781, -1048.4565, 30.7779},
    {-830.0013, -1082.1760, 30.7779},
    {-821.5044, -1085.2686, 30.7779},
    {-838.2734, -1079.1650, 30.7779},
    {-885.6177, -1054.0798, 30.7779},
    {-837.8756, -1125.3022, 30.7779},
    {-860.6140, -983.5056, 30.7778},
    {-892.9605, -1009.9741, 35.5675},
    {-824.2576, -1066.9724, 33.4026},
    {-932.5305, -1149.7661, 32.7040},
    {-952.5361, -1142.4846, 32.7040},
    {-826.8018, -1188.2483, 32.7040},
    {-846.8071, -1180.9668, 32.7040},
    {-919.0767, -1092.2029, 30.6513},
    {-847.0271, -1186.0098, 30.6487},
    {-928.2455, -1156.4487, 30.6487},
    {-945.5886, -1098.8152, 37.2070},
    {-945.5889, -1098.8152, 39.6065},
    {-922.2052, -1032.2808, 39.6064},
    {-922.2053, -1032.2810, 37.2070},
    {-895.6083, -957.8020, 39.6064},
    {-895.6084, -957.8022, 37.2070},
    {-761.5273, -1096.7512, 39.6065},
    {-761.5272, -1096.7510, 37.2070},
    {-780.1268, -1149.9011, 39.6065},
    {-780.1267, -1149.9009, 37.2070},
    {-825.7800, -1227.2436, 39.6064},
    {-825.7800, -1227.2434, 37.2070},
    {-968.4252, -1175.6751, 39.6064},
    {-968.4253, -1175.6753, 37.2070},
    {-896.7157, -1172.6682, 33.9009},
    {-896.9667, -1114.9260, 38.6478},
    {-896.9672, -1114.9258, 39.6804},
    {-730.1409, -1020.0142, 37.2070},
    {-730.1409, -1020.0144, 39.6064},
    {-763.7618, -1064.5772, 35.5675},
    {-918.6937, -1091.1511, 30.2518},
    {-620.3143, -1491.3046, -3.1663},
    {-889.1332, -1101.5315, 32.0517},
    {-831.5566, -984.7907, 30.3962},
    {-812.3732, -1105.7811, 30.4045},
    {-794.6527, -1111.1936, 31.3238},
    {-820.5873, -976.9819, 29.2225},
    {881.3503, -1448.4022, 7.3399},
    {881.3500, -1448.4000, 7.3399},
    {742.1084, -1381.5291, 3.6557},
    {742.1080, -1381.5300, 3.6557},
    {961.0848, -1463.5553, 6.9656},
    {961.0850, -1463.5600, 6.9656},
    {613.7582, -1875.4910, 9.9389},
    {613.7580, -1875.4900, 9.9389},
    {607.5709, -1857.3485, 11.4150},
    {607.5710, -1857.3500, 11.4150},
    {619.9136, -1862.4132, 11.4026},
    {619.9140, -1862.4100, 11.4026},
    {884.4221, -1926.6211, 12.0309},
    {884.4220, -1926.6200, 12.0309},
    {858.1667, -1924.8855, 12.0309},
    {858.1670, -1924.8900, 12.0309},
    {1054.0000, -1556.0000, 40.0000},
    {1054.0000, -1556.0000, 40.0000},
    {1090.3793, -1512.0540, 4.2972},
    {1090.3800, -1512.0500, 4.2972},
    {1037.8761, -1486.6763, 5.4945},
    {1037.8800, -1486.6800, 5.4945},
    {981.5579, -1470.1249, 6.9656},
    {981.5580, -1470.1200, 6.9656},
    {975.5244, -1532.8022, 12.5100},
    {975.5240, -1532.8000, 12.5100},
    {937.1197, -1492.7286, 12.5100},
    {937.1200, -1492.7300, 12.5100},
    {601.8287, -1410.1597, 28.3853},
    {601.8290, -1410.1600, 28.3853},
    {784.3376, -1404.4658, 6.7736},
    {784.3380, -1404.4700, 6.7736},
    {874.3752, -1448.4022, 7.3399},
    {874.3750, -1448.4000, 7.3399},
    {812.9731, -1446.7964, 8.9579},
    {812.9730, -1446.8000, 8.9579},
    {827.7180, -1500.0192, 7.2501},
    {827.7180, -1500.0200, 7.2501},
    {894.4892, -1599.0637, 18.1707},
    {894.4890, -1599.0600, 18.1707},
    {829.0075, -1589.3275, 8.2353},
    {829.0080, -1589.3300, 8.2353},
    {779.9255, -1590.1952, 6.4686},
    {779.9260, -1590.2000, 6.4686},
    {778.7374, -1526.9246, 9.7027},
    {778.7370, -1526.9200, 9.7027},
    {633.4990, -1506.9620, 7.7991},
    {633.4990, -1506.9600, 7.7991},
    {688.7447, -1572.4640, 11.7355},
    {688.7450, -1572.4600, 11.7355},
    {620.0159, -1627.1656, 8.5290},
    {620.0160, -1627.1700, 8.5290},
    {690.5310, -1639.5467, 6.8909},
    {690.5310, -1639.5500, 6.8909},
    {837.2553, -1693.9147, 14.5846},
    {837.2550, -1693.9100, 14.5846},
    {780.2120, -1653.0878, 6.1108},
    {780.2120, -1653.0900, 6.1108},
    {696.4191, -1660.6374, 6.8909},
    {696.4190, -1660.6400, 6.8909},
    {637.7022, -1629.2150, 8.5290},
    {637.7020, -1629.2100, 8.5290},
    {639.1504, -1755.8645, 4.0715},
    {639.1500, -1755.8600, 4.0715},
    {689.8920, -1721.2585, 8.5706},
    {689.8920, -1721.2600, 8.5706},
    {775.4470, -1794.3081, 15.5079},
    {775.4470, -1794.3100, 15.5079},
    {852.2100, -1798.7601, 39.5844},
    {852.2100, -1798.7600, 39.5844},
    {865.4753, -1732.3374, 19.0863},
    {865.4750, -1732.3400, 19.0863},
    {977.8450, -1502.9241, 6.2053},
    {977.8450, -1502.9200, 6.2053},
    {734.6679, -1848.7258, 3.6556},
    {734.6680, -1848.7300, 3.6556},
    {696.5574, -1848.7004, 5.1301},
    {696.5570, -1848.7000, 5.1301},
    {-1447.5461, -1521.6874, 58.3503},
    {-1447.5500, -1521.6900, 58.3503},
    {-1110.0237, -1715.6334, 56.4491},
    {-1110.0200, -1715.6300, 56.4491},
    {750.8124, -1049.1824, 6.0147},
    {750.8120, -1049.1800, 6.0147},
    {1286.9919, -1200.3202, 11.8225},
    {1286.9900, -1200.3200, 11.8225},
    {1303.3225, -1202.7701, 11.8225},
    {1303.3200, -1202.7700, 11.8225},
    {1302.8512, -1202.6317, 11.8225},
    {1302.8500, -1202.6300, 11.8225},
    {-96.8354, -1599.6517, 65.3754},
    {-96.8354, -1599.6500, 65.3754},
    {-85.1296, -1541.9893, 64.1376},
    {-85.1296, -1541.9900, 64.1376},
    {-100.3503, -1580.6968, 75.4513},
    {-100.3500, -1580.7000, 75.4512},
    {-271.8985, -1088.0714, 31.6522},
    {-271.8980, -1088.0700, 31.6522},
    {-699.5358, -670.6283, -11.9660},
    {-699.5360, -670.6280, -11.9660},
    {-524.8633, -495.1066, -19.8679},
    {-524.8630, -495.1070, -19.8679},
    {-1123.1934, -2614.6089, 34.2323},
    {-1123.1900, -2614.6100, 34.2323},
    {-1218.1014, -2708.9026, 37.2910},
    {-1218.1000, -2708.9000, 37.2910},
    {-1133.6553, -2699.1226, 37.2910},
    {-1133.6600, -2699.1200, 37.2910},
    {-1154.4170, -2610.7039, 36.8110},
    {-1154.4200, -2610.7000, 36.8110},
    {-1008.7580, -2692.9038, 35.9492},
    {-1008.7600, -2692.9000, 35.9492},
    {-1227.0338, -2636.6435, 40.0490},
    {-1227.0300, -2636.6400, 40.0490},
    {-1295.9409, -2680.7617, 40.1386},
    {-1295.9400, -2680.7600, 40.1386},
    {-1192.9735, -2619.8457, 39.9742},
    {-1192.9700, -2619.8500, 39.9742},
    {-1258.8917, -2614.4907, 40.4201},
    {-1258.8900, -2614.4900, 40.4201},
    {-1178.7649, -2727.3879, 37.2910},
    {-1178.7600, -2727.3900, 37.2910},
    {-1317.4513, -2727.0327, 34.1933},
    {-1317.4500, -2727.0300, 34.1933},
    {-1392.3069, -2789.6951, 42.3423},
    {-1392.3100, -2789.7000, 42.3423},
    {-1457.6014, -2144.8130, 50.0335},
    {-1457.6000, -2144.8100, 50.0335},
    {-305.2288, -2242.3538, 39.6968},
    {-305.2290, -2242.3500, 39.6968},
    {-310.7443, -2245.6719, 35.6098},
    {-310.7440, -2245.6700, 35.6098},
    {-337.7134, -2232.1541, 52.6037},
    {-337.7130, -2232.1500, 52.6037},
    {-295.1221, -2261.1804, 39.3551},
    {-295.1220, -2261.1800, 39.3551},
    {-335.7340, -2258.4595, 33.9191},
    {-335.7340, -2258.4600, 33.9191},
    {-368.3314, -2171.1963, 33.1022},
    {-368.3310, -2171.2000, 33.1022},
    {-293.7358, -2274.3430, 46.3082},
    {-293.7360, -2274.3400, 46.3082},
    {-271.6578, -2238.8232, 48.3113},
    {-271.6580, -2238.8200, 48.3112},
    {-283.1523, -2206.5471, 34.3388},
    {-283.1520, -2206.5500, 34.3388},
    {-340.7422, -2215.1975, 34.3924},
    {-340.7420, -2215.2000, 34.3924},
    {-282.6674, -2228.5759, 39.3551},
    {-282.6670, -2228.5800, 39.3551},
    {-320.9112, -2237.0461, 39.3551},
    {-320.9110, -2237.0500, 39.3551},
    {-330.7826, -2161.2349, 33.8035},
    {-330.7830, -2161.2300, 33.8035},
    {-1280.2352, -2557.0374, 34.8070},
    {-1280.2400, -2557.0400, 34.8070},
    {-1206.4811, -2546.7395, 35.1844},
    {-1206.4800, -2546.7400, 35.1844},
    {-1098.5084, -2698.1899, 37.2910},
    {-1098.5100, -2698.1900, 37.2910},
    {-1307.1566, -396.7233, 37.8784},
    {-1307.1600, -396.7230, 37.8784},
    {-1309.8552, -380.2056, 37.0508},
    {-1309.8600, -380.2060, 37.0508},
    {-1309.7725, -380.3908, 38.9787},
    {-1309.7700, -380.3910, 38.9787},
    {-1339.1952, -380.8825, 36.3765},
    {-1339.2000, -380.8830, 36.3765},
    {-211.4684, -1215.2537, 34.2770},
    {-211.4680, -1215.2500, 34.2770},
    {-211.4684, -1239.3862, 34.2770},
    {-211.4680, -1239.3900, 34.2770},
    {-179.3788, -1203.2867, 34.7463},
    {-179.3790, -1203.2900, 34.7463},
    {-151.1090, -1203.2867, 34.7463},
    {-151.1090, -1203.2900, 34.7463},
    {-126.9659, -1239.4099, 34.4559},
    {-126.9660, -1239.4100, 34.4559},
    {-126.9659, -1215.8503, 34.4559},
    {-126.9660, -1215.8500, 34.4559},
    {-262.7477, -1249.7413, 34.2770},
    {-262.7480, -1249.7400, 34.2770},
    {-293.1501, -1249.6342, 34.7464},
    {-293.1500, -1249.6300, 34.7464},
    {-322.2486, -1249.7413, 34.2770},
    {-322.2490, -1249.7400, 34.2770},
    {-1177.4281, -2126.1020, 49.4259},
    {-1177.4300, -2126.1000, 49.4259},
    {-1164.1499, -2106.1587, 48.5316},
    {-1164.1500, -2106.1600, 48.5315},
    {-1147.6124, -2119.0147, 54.1606},
    {-1147.6100, -2119.0100, 54.1606},
    {-1167.3796, -2105.0962, 48.7157},
    {-1167.3800, -2105.1000, 48.7157},
    {-1310.4330, -2054.4033, 50.7461},
    {-1310.4300, -2054.4000, 50.7461},
    {-1133.2449, -2137.7756, 47.6167},
    {-1133.2400, -2137.7800, 47.6167},
    {-1102.5879, -2148.0815, 50.4347},
    {-1102.5900, -2148.0800, 50.4347},
    {-1102.4238, -2157.0215, 49.3383},
    {-1102.4200, -2157.0200, 49.3383},
    {-1106.2825, -2117.9890, 50.5062},
    {-1106.2800, -2117.9900, 50.5062},
    {-1319.2977, -2053.9932, 47.6713},
    {-1319.3000, -2053.9900, 47.6713},
    {-72.1856, -1223.3861, 31.4801},
    {-72.1856, -1223.3900, 31.4801},
    {-1826.4138, -1199.9698, 77.4738},
    {-1826.4100, -1199.9700, 77.4738},
    {-1764.8202, -1200.7670, 77.4738},
    {-1764.8200, -1200.7700, 77.4738},
    {-1645.6637, -1198.4407, 70.5154},
    {-1645.6600, -1198.4400, 70.5154},
    {-1858.6392, -1245.7064, 70.6503},
    {-1858.6400, -1245.7100, 70.6503},
    {-1758.5881, -1248.3315, 74.2027},
    {-1758.5900, -1248.3300, 74.2027},
    {-1711.5652, -1199.5363, 77.2199},
    {-1711.5700, -1199.5400, 77.2199},
    {-1829.7360, -1279.7200, 77.2199},
    {-1829.7400, -1279.7200, 77.2199},
    {-1644.8861, -1249.9974, 70.2781},
    {-1644.8900, -1250.0000, 70.2782},
    {-1639.1291, -948.3057, 71.9565},
    {-1639.1300, -948.3060, 71.9565},
    {-1630.5466, -985.3514, 69.6043},
    {-1630.5500, -985.3510, 69.6043},
    {-1707.7754, -893.1396, 69.4112},
    {-1707.7800, -893.1400, 69.4112},
    {-1642.7899, -928.5323, 71.0160},
    {-1642.7900, -928.5320, 71.0160},
    {-1721.8005, -898.3067, 69.1985},
    {-1721.8000, -898.3070, 69.1985},
    {-1647.1580, -905.7952, 72.0225},
    {-1647.1600, -905.7950, 72.0225},
    {-1728.8214, -900.7752, 69.3209},
    {-1728.8200, -900.7750, 69.3209},
    {-1715.5294, -895.2390, 69.4073},
    {-1715.5300, -895.2390, 69.4073},
    {-1620.0575, -987.6606, 71.9544},
    {-1620.0600, -987.6610, 71.9544},
    {-243.3968, -1231.7070, 31.3422},
    {-243.3970, -1231.7100, 31.3423},
    {-1685.3628, -1245.8079, 68.9979},
    {-1685.3600, -1245.8100, 68.9979},
    {-1231.0574, -2106.8560, 48.6481},
    {-1231.0600, -2106.8600, 48.6481},
    {-151.0315, -1247.0680, 32.6469},
    {-151.0320, -1247.0700, 32.6469},
    {-183.0666, -1247.4746, 32.6653},
    {-183.0670, -1247.4700, 32.6653},
    {-259.9902, -1225.0869, 32.7023},
    {-259.9900, -1225.0900, 32.7023},
    {-285.1051, -1225.0870, 32.7024},
    {-285.1050, -1225.0900, 32.7024},
    {-294.1921, -1307.7405, 34.2599},
    {-294.1920, -1307.7400, 34.2599},
    {-1294.7322, -362.9466, 42.0029},
    {-1294.7300, -362.9470, 42.0029},
    {-1309.7976, -380.5696, 41.7763},
    {-1309.8000, -380.5700, 41.7763},
    {-1345.7526, -415.9880, 39.1755},
    {-1345.7500, -415.9880, 39.1755},
    {-1321.3427, -383.4319, 39.3285},
    {-1321.3400, -383.4320, 39.3285},
    {364.2777, -988.4755, 25.6230},
    {364.2780, -988.4750, 25.6230},
    {390.3551, -986.6790, 26.0749},
    {390.3550, -986.6790, 26.0749},
    {326.0131, -939.2745, 26.6282},
    {326.0130, -939.2750, 26.6282},
    {390.4056, -929.4344, 26.9599},
    {390.4060, -929.4340, 26.9599},
    {458.3539, -922.2080, 26.2361},
    {458.3540, -922.2080, 26.2361},
    {425.4772, -986.3171, 26.0689},
    {425.4770, -986.3170, 26.0689},
    {460.6948, -981.7371, 26.1710},
    {460.6950, -981.7370, 26.1710},
    {490.9371, -974.8247, 25.2217},
    {490.9370, -974.8250, 25.2217},
    {486.6035, -922.6878, 25.2217},
    {486.6030, -922.6880, 25.2217},
    {353.0735, -936.2901, 25.2217},
    {353.0740, -936.2900, 25.2217},
    {258.5534, -942.8657, 26.9599},
    {258.5530, -942.8660, 26.9599},
    {138.1133, -954.8301, 26.2361},
    {138.1130, -954.8300, 26.2361},
    {287.1629, -943.0043, 25.2217},
    {287.1630, -943.0040, 25.2217},
    {223.8232, -949.4566, 25.2217},
    {223.8230, -949.4570, 25.2217},
    {200.7959, -952.0300, 26.6282},
    {200.7960, -952.0300, 26.6282},
    {262.4632, -1000.9296, 26.0689},
    {262.4630, -1000.9300, 26.0689},
    {292.0134, -995.4167, 26.1710},
    {292.0130, -995.4170, 26.1710},
    {324.5010, -990.8502, 25.2217},
    {324.5010, -990.8500, 25.2217},
    {419.1033, -929.1393, 25.2217},
    {419.1030, -929.1390, 25.2217},
    {165.4997, -954.9733, 25.2217},
    {165.5000, -954.9730, 25.2217},
    {98.1452, -961.8345, 25.2217},
    {98.1452, -961.8350, 25.2217},
    {32.7822, -968.4930, 25.2217},
    {32.7822, -968.4930, 25.2217},
    {122.0039, -1010.1638, 26.6282},
    {122.0040, -1010.1600, 26.6282},
    {154.3476, -1011.7401, 26.2361},
    {154.3480, -1011.7400, 26.2361},
    {69.2515, -961.8448, 26.2361},
    {69.2515, -961.8450, 26.2361},
    {223.6270, -1003.6631, 26.0749},
    {223.6270, -1003.6600, 26.0749},
    {194.4417, -1005.7763, 25.6230},
    {194.4420, -1005.7800, 25.6230},
    {53.2056, -1019.7432, 26.1710},
    {53.2056, -1019.7400, 26.1710},
    {81.9715, -1015.5560, 25.2217},
    {81.9715, -1015.5600, 25.2217},
    {17.7966, -1022.0933, 25.2217},
    {17.7966, -1022.0900, 25.2217},
    {-1219.1603, -2135.8232, 57.1834},
    {-1219.1600, -2135.8200, 57.1834},
    {-1249.7107, -2136.2373, 57.1834},
    {-1249.7100, -2136.2400, 57.1834},
    {-350.7837, -2066.5022, 33.2287},
    {-350.7840, -2066.5000, 33.2287},
    {-953.3411, -2633.9265, 33.0766},
    {-953.3410, -2633.9300, 33.0766},
    {-956.9629, -2651.1160, 33.8187},
    {-956.9630, -2651.1200, 33.8187},
    {416.0227, -947.2700, 24.0547},
    {416.0230, -947.2700, 24.0547},
    {-185.8586, -1308.8690, 36.4035},
    {-185.8590, -1308.8700, 36.4035},
    {-117.7600, -1304.6816, 35.5821},
    {-117.7600, -1304.6800, 35.5821},
    {-1228.1426, -2053.7832, 53.1088},
    {-1228.1400, -2053.7800, 53.1088},
    {-1119.1963, -2051.0181, 52.8227},
    {-1119.2000, -2051.0200, 52.8226},
    {-1122.2764, -2224.5808, 53.5258},
    {-1122.2800, -2224.5800, 53.5258},
    {-1227.6058, -2227.1606, 52.5809},
    {-1227.6100, -2227.1600, 52.5809},
    {-1689.8790, -1332.1139, 73.0911},
    {-1689.8800, -1332.1100, 73.0911},
    {-1760.2650, -1333.0656, 73.8174},
    {-1760.2700, -1333.0700, 73.8174},
    {1261.3918, -1198.0435, 12.0418},
    {1261.3900, -1198.0400, 12.0418},
    {154.0334, -1770.0323, 116.5764},
    {154.0330, -1770.0300, 116.5760},
    {165.4671, -1759.5505, 116.5485},
    {165.4670, -1759.5500, 116.5480},
    {155.7519, -1782.4189, 116.5764},
    {155.7520, -1782.4200, 116.5760},
    {-2167.0815, -1772.8738, 81.2791},
    {-2167.0800, -1772.8700, 81.2791},
    {-2166.9299, -1742.4684, 81.2712},
    {-2166.9300, -1742.4700, 81.2712},
    {-2168.6653, -1753.1522, 81.2201},
    {-2168.6700, -1753.1500, 81.2201},
    {-1780.1135, -1125.2998, 73.8170},
    {-1780.1100, -1125.3000, 73.8170},
    {-1845.8229, -1126.2900, 72.9977},
    {-1845.8200, -1126.2900, 72.9977},
    {709.4018, -1453.2054, 7.4280},
    {709.4020, -1453.2100, 7.4280},
    {725.5486, -1453.2054, 7.4280},
    {725.5490, -1453.2100, 7.4280},
    {-91.4092, -1046.0817, 35.0342},
    {-91.4092, -1046.0800, 35.0342},
    {-155.9331, -1047.0978, 34.3048},
    {-155.9330, -1047.1000, 34.3048},
    {-1569.4324, -1404.4193, 55.7439},
    {-1569.4300, -1404.4200, 55.7439},
    {-1104.8484, -1668.7551, 60.5371},
    {-1104.8500, -1668.7600, 60.5371},
    {-1290.8320, -1586.3424, 61.7485},
    {-1290.8300, -1586.3400, 61.7485},
    {-1497.6914, -1542.5363, 61.2929},
    {-1497.6900, -1542.5400, 61.2929},
    {-869.8744, -1868.5326, 61.4744},
    {-869.8740, -1868.5300, 61.4744},
    {-1075.9614, -1811.6604, 61.5839},
    {-1075.9600, -1811.6600, 61.5839},
    {-1262.8323, -1704.9197, 58.8349},
    {-1262.8300, -1704.9200, 58.8349},
    {-1584.5881, -1442.3946, 56.2031},
    {-1584.5900, -1442.3900, 56.2031},
    {-1502.7180, -1379.2213, 63.2836},
    {-1502.7200, -1379.2200, 63.2836},
    {-1506.4226, -1341.9442, 62.2674},
    {-1506.4200, -1341.9400, 62.2674},
    {-1497.8980, -1466.0446, 59.1438},
    {-1497.9000, -1466.0400, 59.1438},
    {-1582.9021, -1533.5524, 58.2381},
    {-1582.9000, -1533.5500, 58.2381},
    {-1549.7800, -1593.5343, 58.0242},
    {-1549.7800, -1593.5300, 58.0242},
    {-1521.2205, -1529.6976, 59.3651},
    {-1521.2200, -1529.7000, 59.3651},
    {-1501.6189, -1563.9518, 61.2392},
    {-1501.6200, -1563.9500, 61.2392},
    {-1454.4836, -1496.7457, 58.3100},
    {-1454.4800, -1496.7500, 58.3100},
    {-1429.1060, -1494.3263, 59.2216},
    {-1429.1100, -1494.3300, 59.2215},
    {-1377.8957, -1497.4669, 60.6956},
    {-1377.9000, -1497.4700, 60.6956},
    {-1377.2317, -1517.8341, 59.1358},
    {-1377.2300, -1517.8300, 59.1358},
    {-1428.6230, -1589.5883, 56.8159},
    {-1428.6200, -1589.5900, 56.8159},
    {-1375.3909, -1614.9454, 58.3418},
    {-1375.3900, -1614.9500, 58.3418},
    {-1270.7771, -1624.5902, 76.4901},
    {-1270.7800, -1624.5900, 76.4901},
    {-1263.3347, -1706.6376, 57.2497},
    {-1263.3300, -1706.6400, 57.2497},
    {-1102.4341, -1681.2859, 64.4310},
    {-1102.4300, -1681.2900, 64.4310},
    {-1162.1903, -1752.6893, 57.2495},
    {-1162.1900, -1752.6900, 57.2495},
    {-1077.8022, -1801.1257, 58.3100},
    {-1077.8000, -1801.1300, 58.3100},
    {-1030.6597, -1846.0691, 58.2464},
    {-1030.6600, -1846.0700, 58.2464},
    {-1016.6919, -1869.2715, 61.2285},
    {-1016.6900, -1869.2700, 61.2285},
    {-1006.6704, -1911.3229, 58.3100},
    {-1006.6700, -1911.3200, 58.3100},
    {-956.8872, -1963.8068, 59.3654},
    {-956.8870, -1963.8100, 59.3654},
    {-822.9606, -1985.2098, 57.2497},
    {-822.9610, -1985.2100, 57.2497},
    {-878.5709, -1985.2098, 57.2497},
    {-878.5710, -1985.2100, 57.2497},
    {-1002.5681, -1784.3983, 58.2466},
    {-1002.5700, -1784.4000, 58.2466},
    {-963.6475, -1772.3732, 57.2581},
    {-963.6480, -1772.3700, 57.2581},
    {-953.5953, -1792.5853, 59.1438},
    {-953.5950, -1792.5900, 59.1438},
    {-953.5855, -1849.1656, 61.2307},
    {-953.5850, -1849.1700, 61.2307},
    {-955.7650, -1881.2748, 59.2141},
    {-955.7650, -1881.2700, 59.2141},
    {-883.9376, -1897.2069, 57.0495},
    {-883.9380, -1897.2100, 57.0495},
    {-882.1154, -1924.8632, 61.2283},
    {-882.1150, -1924.8600, 61.2283},
    {-815.2213, -1916.0160, 57.2330},
    {-815.2210, -1916.0200, 57.2330},
    {-811.0144, -1887.0404, 61.2283},
    {-811.0140, -1887.0400, 61.2282},
    {-792.4488, -1858.6283, 61.2388},
    {-792.4490, -1858.6300, 61.2388},
    {-810.6099, -1789.3280, 57.2348},
    {-810.6100, -1789.3300, 57.2348},
    {-880.8661, -1802.5375, 59.1436},
    {-880.8660, -1802.5400, 59.1436},
    {-882.7994, -1835.3778, 57.2661},
    {-882.7990, -1835.3800, 57.2661},
    {-1711.5652, -1256.7867, 77.2199},
    {-1711.5700, -1256.7900, 77.2199},
    {1041.6999, -1544.9700, 2.3682},
    {1041.7000, -1544.9700, 2.3682},
    {553.4120, -1957.9821, 5.5191},
    {553.4120, -1957.9800, 5.5191},
    {650.7030, -1808.2900, 2.2981},
    {650.7030, -1808.2900, 2.2981},
    {1080.0400, -1909.7800, 4.0666},
    {1080.0400, -1909.7800, 4.0666},
    {975.9960, -1847.6300, 4.8540},
    {975.9960, -1847.6300, 4.8540},
    {899.6580, -1811.1400, 4.1862},
    {899.6580, -1811.1400, 4.1862},
    {911.4520, -1792.2100, 3.2282},
    {911.4520, -1792.2100, 3.2282},
    {680.9940, -1333.9200, 2.3995},
    {680.9940, -1333.9200, 2.3995},
    {-1077.5380, -1773.8330, 54.5940},
    {-1543.3960, -1336.5470, 54.6080},
    {-79.8922, -1720.8440, 95.8208},
    {-79.8922, -1720.8400, 95.8208},
    {-78.6684, -1829.7294, 92.8539},
    {-78.6684, -1829.7300, 92.8539},
    {-283.3831, -1218.9772, 29.9914},
    {-283.3830, -1218.9800, 29.9914},
    {7.4267, -1219.7721, 26.2732},
    {7.4267, -1219.7700, 26.2732},
    {-1554.6956, -1283.1973, 60.8800},
    {-1554.7000, -1283.2000, 60.8800},
    {206.8498, -1599.8256, 103.4965},
    {206.8500, -1599.8300, 103.4970},
    {-1828.0033, -1677.8203, 68.7099},
    {-1828.0000, -1677.8200, 68.7099},
    {-1990.1871, -1678.2244, 71.1364},
    {-1990.1900, -1678.2200, 71.1364},
    {-2173.8227, -1574.5203, 30.3872},
    {-2173.8200, -1574.5200, 30.3872},
    {-1748.2693, -1771.1798, 66.3545},
    {-1748.2700, -1771.1800, 66.3545},
    {-1962.7594, -1843.5327, 71.5472},
    {-1962.7600, -1843.5300, 71.5472},
    {-2160.7712, -1840.8939, 35.9365},
    {-2160.7700, -1840.8900, 35.9365},
    {-1978.6611, -2079.6345, 27.8024},
    {-1978.6600, -2079.6300, 27.8024},
    {-2111.0879, -2019.5315, 14.9482},
    {-2111.0900, -2019.5300, 14.9482},
    {-7.7934, -1050.8218, 24.5468},
    {-7.7934, -1050.8200, 24.5468},
    {-270.1576, -1049.9148, 28.2928},
    {-270.1580, -1049.9100, 28.2928},
    {-155.8332, -1040.2932, 30.0247},
    {-155.8330, -1040.2900, 30.0247},
    {-91.5497, -1040.3547, 30.0247},
    {-91.5497, -1040.3500, 30.0247},
    {-1814.0090, -1095.2546, 70.5867},
    {-1814.0100, -1095.2500, 70.5867},
    {-1779.8483, -1132.3663, 68.6967},
    {-1779.8500, -1132.3700, 68.6967},
    {-1846.3273, -1133.4750, 68.6969},
    {-1846.3300, -1133.4700, 68.6969},
    {-1458.2738, -1229.2811, 52.0722},
    {-1458.2700, -1229.2800, 52.0723},
    {-1593.7218, -1170.7533, 60.8170},
    {-1593.7200, -1170.7500, 60.8170},
    {-1807.3201, -1162.8926, 68.2411},
    {-1807.3200, -1162.8900, 68.2411},
    {-2000.3325, -1146.8756, 76.3761},
    {-2000.3300, -1146.8800, 76.3761},
    {-1260.0820, -1398.3626, 44.5692},
    {-1260.0800, -1398.3600, 44.5692},
    {-1370.8849, -1330.7006, 49.0145},
    {-1370.8800, -1330.7000, 49.0146},
    {-1586.2194, -1413.8005, 63.5097},
    {-1586.2200, -1413.8000, 63.5097},
    {-1820.3019, -1337.5510, 70.4835},
    {-1820.3000, -1337.5500, 70.4835},
    {-2001.5759, -1353.1408, 75.4043},
    {-2001.5800, -1353.1400, 75.4043},
    {-769.0453, -1629.8590, 41.4565},
    {-769.0450, -1629.8600, 41.4565},
    {-959.3656, -1611.5796, 45.9331},
    {-959.3660, -1611.5800, 45.9330},
    {-1165.9131, -1551.0454, 47.6652},
    {-1165.9100, -1551.0500, 47.6652},
    {-1395.0537, -1553.7788, 52.9175},
    {-1395.0500, -1553.7800, 52.9175},
    {-1595.5491, -1536.4571, 63.4473},
    {-1595.5500, -1536.4600, 63.4473},
    {-1810.6465, -1559.2290, 68.5117},
    {-1810.6500, -1559.2300, 68.5117},
    {-1972.3420, -1464.5533, 70.3026},
    {-1972.3400, -1464.5500, 70.3026},
    {-787.0199, -1779.5248, 47.5487},
    {-787.0200, -1779.5200, 47.5487},
    {-932.8678, -1772.3660, 52.9798},
    {-932.8680, -1772.3700, 52.9798},
    {-1183.3347, -1759.8816, 57.4200},
    {-1183.3300, -1759.8800, 57.4200},
    {-1356.3755, -1764.4919, 53.2911},
    {-1356.3800, -1764.4900, 53.2911},
    {-1594.3018, -1760.1082, 60.1448},
    {-1594.3000, -1760.1100, 60.1448},
    {-767.8734, -1964.9629, 46.6010},
    {-767.8730, -1964.9600, 46.6010},
    {-938.4977, -1960.9908, 50.7939},
    {-938.4980, -1960.9900, 50.7939},
    {-1186.1742, -1969.5673, 49.3754},
    {-1186.1700, -1969.5700, 49.3754},
    {-1356.7998, -1969.6687, 49.9998},
    {-1356.8000, -1969.6700, 49.9998},
    {-1587.5492, -1972.5909, 55.3971},
    {-1587.5500, -1972.5900, 55.3971},
    {-1793.8848, -1981.7097, 58.8020},
    {-1793.8800, -1981.7100, 58.8020},
    {-827.5632, -2098.5732, 43.8723},
    {-827.5630, -2098.5700, 43.8722},
    {-952.6425, -2176.1345, 43.3491},
    {-952.6420, -2176.1300, 43.3491},
    {-1164.0621, -2179.7935, 44.1519},
    {-1164.0600, -2179.7900, 44.1519},
    {-1376.5109, -2168.4961, 43.5247},
    {-1376.5100, -2168.5000, 43.5247},
    {-1596.4530, -2173.9243, 40.6808},
    {-1596.4500, -2173.9200, 40.6808},
    {-1792.9202, -2159.2539, 25.0148},
    {-1792.9200, -2159.2500, 25.0148},
    {-1037.4469, -2383.1748, 32.9267},
    {-1037.4500, -2383.1700, 32.9267},
    {-1163.0938, -2380.2981, 14.6384},
    {-1163.0900, -2380.3000, 14.6384},
    {-1371.4581, -2304.4314, 33.1425},
    {-1371.4600, -2304.4300, 33.1425},
    {-1596.2013, -2287.7825, 32.6105},
    {-1596.2000, -2287.7800, 32.6105},
    {-1762.0789, -2289.1191, 5.9771},
    {-1762.0800, -2289.1200, 5.9771},
    {-1122.4847, -2216.5657, 48.4234},
    {-1122.4800, -2216.5700, 48.4234},
    {-1227.1469, -2218.3982, 48.2802},
    {-1227.1500, -2218.4000, 48.2802},
    {-1119.8705, -2058.5571, 48.4233},
    {-1119.8700, -2058.5600, 48.4233},
    {-1228.7082, -2060.4331, 48.4233},
    {-1228.7100, -2060.4300, 48.4233},
    {-1948.3400, -1263.9390, 67.2064},
    {-1948.3400, -1263.9400, 67.2064},
    {-1690.2001, -1323.8176, 68.6963},
    {-1690.2000, -1323.8200, 68.6964},
    {-1761.4884, -1324.7933, 68.6964},
    {-1761.4900, -1324.7900, 68.6964},
    {-1742.8295, -1253.8101, 67.1556},
    {-1742.8300, -1253.8100, 67.1556},
    {1319.7964, -1084.9567, 5.2626},
    {1319.8000, -1084.9600, 5.2626},
    {1319.7964, -1084.9567, 5.2626},
    {1319.8000, -1084.9600, 5.2626},
    {-1009.9557, -2604.2834, 35.9682},
    {-1009.9600, -2604.2800, 35.9682},
    {-972.1469, -2596.1794, 35.5933},
    {-972.1470, -2596.1800, 35.5933},
    {-1067.8413, -2616.8030, 35.5934},
    {-1067.8400, -2616.8000, 35.5934},
    {-1041.1417, -2611.2710, 35.9684},
    {-1041.1400, -2611.2700, 35.9684},
    {-117.8352, -1298.8791, 32.3734},
    {-117.8350, -1298.8800, 32.3734},
    {-186.3567, -1302.2909, 31.2814},
    {-186.3570, -1302.2900, 31.2814},
    {-117.6180, -1302.2910, 31.2814},
    {-117.6180, -1302.2900, 31.2814},
    {750.8124, -1049.1824, 6.0147},
    {750.8120, -1049.1800, 6.0147},
    {-1488.4614, -1055.8846, 54.5737},
    {-1488.4600, -1055.8800, 54.5737},
    {-1657.8756, -1052.8718, 67.2460},
    {-1657.8800, -1052.8700, 67.2460},
    {-1683.8283, -1048.5034, 67.8530},
    {-1683.8300, -1048.5000, 67.8530},
    {-1741.2906, -1036.1492, 69.1638},
    {-1741.2900, -1036.1500, 69.1638},
    {-1494.4152, -1092.8562, 54.5860},
    {-1494.4200, -1092.8600, 54.5860},
    {-1540.3781, -1090.7384, 58.6949},
    {-1540.3800, -1090.7400, 58.6949},
    {-1583.9369, -1073.2844, 64.3496},
    {-1583.9400, -1073.2800, 64.3496},
    {-1624.1327, -1073.2844, 65.3541},
    {-1624.1300, -1073.2800, 65.3541},
    {-1701.8915, -1107.3993, 68.3054},
    {-1701.8900, -1107.4000, 68.3054},
    {-1487.8125, -1141.6198, 53.2708},
    {-1487.8100, -1141.6200, 53.2708},
    {-1537.9371, -1140.4933, 57.7756},
    {-1537.9400, -1140.4900, 57.7756},
    {-1487.4673, -1182.3975, 53.3002},
    {-1487.4700, -1182.4000, 53.3002},
    {-1538.7722, -1195.7461, 53.7757},
    {-1538.7700, -1195.7500, 53.7757},
    {-1578.3870, -1178.9054, 60.0078},
    {-1578.3900, -1178.9100, 60.0078},
    {-2096.6948, -1206.2861, 84.8688},
    {-2096.6900, -1206.2900, 84.8688},
    {-1534.8566, -1330.6621, 43.2095},
    {-1534.8600, -1330.6600, 43.2095},
    {-1484.6204, -1392.3037, 38.7533},
    {-1484.6200, -1392.3000, 38.7533},
    {-1535.9780, -1390.4902, 43.4612},
    {-1535.9800, -1390.4900, 43.4612},
    {-1484.6204, -1432.0404, 38.7533},
    {-1484.6200, -1432.0400, 38.7533},
    {-1532.8666, -1445.0220, 43.6569},
    {-1532.8700, -1445.0200, 43.6569},
    {-1770.7444, -1472.8525, 73.3701},
    {-1770.7400, -1472.8500, 73.3701},
    {-2084.4192, -1427.8564, 73.6807},
    {-2084.4200, -1427.8600, 73.6807},
    {-1499.3998, -1487.4296, 40.6407},
    {-1499.4000, -1487.4300, 40.6407},
    {-1533.8323, -1488.9161, 43.7358},
    {-1533.8300, -1488.9200, 43.7358},
    {-1794.9253, -1489.1429, 73.3078},
    {-1794.9300, -1489.1400, 73.3078},
    {-2077.9841, -1525.1713, 72.7905},
    {-2077.9800, -1525.1700, 72.7905},
    {-895.2514, -2189.6770, 28.6040},
    {-895.2510, -2189.6800, 28.6039},
    {-938.8520, -2188.4670, 37.8715},
    {-938.8520, -2188.4700, 37.8715},
    {-888.9449, -2249.6477, 14.2994},
    {-888.9450, -2249.6500, 14.2994},
    {-937.4008, -2241.8760, 32.3363},
    {-937.4010, -2241.8800, 32.3363},
    {-885.1226, -2287.0750, 5.5891},
    {-885.1230, -2287.0700, 5.5891},
    {-934.2251, -2284.7793, 23.6583},
    {-934.2250, -2284.7800, 23.6583},
    {-991.1696, -2291.7454, 37.3080},
    {-991.1700, -2291.7500, 37.3080},
    {-1344.4490, -2284.5095, 24.3562},
    {-1344.4500, -2284.5100, 24.3562},
    {-806.7769, -2418.3135, 30.6318},
    {-806.7770, -2418.3100, 30.6318},
    {-930.9658, -2420.3711, 21.2181},
    {-930.9660, -2420.3700, 21.2181},
    {-1371.9065, -2387.6272, 9.4568},
    {-1371.9100, -2387.6300, 9.4568},
    {-704.2248, -2596.3069, 14.9584},
    {-704.2250, -2596.3100, 14.9584},
    {-946.6585, -2589.8933, 30.4451},
    {-946.6580, -2589.8900, 30.4451},
    {-1151.2006, -2585.5273, 27.3916},
    {-1151.2000, -2585.5300, 27.3916},
    {-1348.5533, -2579.7827, 15.3917},
    {-1348.5500, -2579.7800, 15.3917},
    {-789.6766, -2718.0230, 8.8772},
    {-789.6770, -2718.0200, 8.8772},
    {-929.5377, -2738.5435, 13.2815},
    {-929.5380, -2738.5400, 13.2815},
    {-1155.3964, -2748.7319, 14.3863},
    {-1155.4000, -2748.7300, 14.3863},
    {-1378.1956, -2783.2744, 14.8553},
    {-1378.2000, -2783.2700, 14.8553},
    {701.9748, -640.3757, 6.6652},
    {701.9750, -640.3760, 6.6652},
    {516.9045, -636.4471, 3.2841},
    {516.9040, -636.4470, 3.2841},
    {308.8730, -640.9072, -0.4605},
    {308.8730, -640.9070, -0.4605},
    {715.2198, -824.1525, 8.3969},
    {715.2200, -824.1530, 8.3969},
    {516.6331, -829.2670, 17.5583},
    {516.6330, -829.2670, 17.5583},
    {314.6614, -830.4651, 5.4095},
    {314.6610, -830.4650, 5.4095},
    {106.9183, -817.8005, -1.7898},
    {106.9180, -817.8010, -1.7898},
    {-92.6721, -855.0620, -1.2677},
    {-92.6721, -855.0620, -1.2677},
    {-296.5953, -858.0800, -8.7953},
    {-296.5950, -858.0800, -8.7953},
    {-402.2805, -838.2003, -13.0611},
    {-402.2800, -838.2000, -13.0611},
    {1213.8340, -1073.7012, 4.7178},
    {1213.8300, -1073.7000, 4.7178},
    {704.0957, -1035.9340, 9.1805},
    {704.0960, -1035.9300, 9.1805},
    {507.3157, -1025.3355, 16.7852},
    {507.3160, -1025.3400, 16.7852},
    {307.2360, -1029.5209, 19.2931},
    {307.2360, -1029.5200, 19.2931},
    {111.2064, -1019.1671, 21.3769},
    {111.2060, -1019.1700, 21.3769},
    {-83.3650, -992.8315, 13.6221},
    {-83.3651, -992.8320, 13.6221},
    {-296.7746, -965.2322, 8.9953},
    {-296.7750, -965.2320, 8.9953},
    {-407.4266, -1029.5122, 10.7063},
    {-407.4270, -1029.5100, 10.7063},
    {1320.9175, -1159.3823, 3.2502},
    {1320.9200, -1159.3800, 3.2502},
    {711.7252, -1202.7404, 5.0159},
    {711.7250, -1202.7400, 5.0159},
    {509.5699, -1195.0881, 9.8323},
    {509.5700, -1195.0900, 9.8323},
    {309.5989, -1195.2235, 13.2531},
    {309.5990, -1195.2200, 13.2531},
    {116.5652, -1221.7191, 23.2063},
    {116.5650, -1221.7200, 23.2063},
    {-479.2607, -1243.4778, 32.4831},
    {-479.2610, -1243.4800, 32.4831},
    {20.9560, -1415.6451, 46.0269},
    {20.9560, -1415.6500, 46.0269},
    {-93.7553, -1417.5696, 44.9466},
    {-93.7552, -1417.5700, 44.9466},
    {-310.2678, -1422.4550, 41.1628},
    {-310.2680, -1422.4500, 41.1628},
    {-480.5417, -1422.0518, 32.2426},
    {-480.5420, -1422.0500, 32.2426},
    {1463.6953, -438.3958, -1.1848},
    {1463.7000, -438.3960, -1.1848},
    {1296.9219, -437.5799, 20.3436},
    {1296.9200, -437.5800, 20.3436},
    {1145.6310, -497.0208, 20.3770},
    {1145.6300, -497.0210, 20.3770},
    {813.3096, -533.7658, -3.9463},
    {813.3100, -533.7660, -3.9463},
    {697.7877, -508.2374, 0.9950},
    {697.7880, -508.2370, 0.9950},
    {511.1152, -516.4092, -2.8664},
    {511.1150, -516.4090, -2.8664},
    {-516.6134, -500.0582, 4.7363},
    {-516.6130, -500.0580, 4.7363},
    {1459.1235, -663.4091, -1.5088},
    {1459.1200, -663.4090, -1.5088},
    {1299.0375, -665.0766, 7.3920},
    {1299.0400, -665.0770, 7.3920},
    {1097.4872, -662.7874, 3.1619},
    {1097.4900, -662.7870, 3.1619},
    {905.8284, -675.9736, -1.7663},
    {905.8280, -675.9740, -1.7663},
    {93.2774, -748.8147, -19.1551},
    {93.2774, -748.8150, -19.1551},
    {-104.8712, -722.9123, -21.2506},
    {-104.8710, -722.9120, -21.2506},
    {-311.6468, -684.3280, -14.3210},
    {-311.6470, -684.3280, -14.3210},
    {-498.6561, -669.1097, -0.6620},
    {-498.6560, -669.1100, -0.6620},
    {1697.9799, -935.9895, -0.4863},
    {1697.9800, -935.9900, -0.4863},
    {1501.3872, -911.7272, -0.1483},
    {1501.3900, -911.7270, -0.1483},
    {1301.4110, -905.6168, -2.1749},
    {1301.4100, -905.6170, -2.1749},
    {1084.7294, -902.1583, -0.4411},
    {1084.7300, -902.1580, -0.4411},
    {902.7292, -906.8369, 1.8492},
    {902.7290, -906.8370, 1.8492},
    {-493.1852, -905.8473, 7.1028},
    {-493.1850, -905.8470, 7.1028},
    {1671.3821, -1038.9650, -4.9008},
    {1671.3800, -1038.9600, -4.9008},
    {1502.4524, -1041.8765, 1.5648},
    {1502.4500, -1041.8800, 1.5648},
    {1097.9753, -1139.6186, -6.1009},
    {1097.9800, -1139.6200, -6.1009},
    {892.7377, -1143.0437, -2.5499},
    {892.7380, -1143.0400, -2.5499},
    {-503.4355, -1054.0682, 12.4085},
    {-503.4360, -1054.0700, 12.4085},
    {1030.3564, -1313.2124, -7.5514},
    {1030.3600, -1313.2100, -7.5514},
    {896.8369, -1381.0830, -1.5672},
    {896.8370, -1381.0800, -1.5672},
    {697.4533, -1350.3120, 2.1353},
    {697.4530, -1350.3100, 2.1353},
    {505.5951, -1356.6714, 4.3124},
    {505.5950, -1356.6700, 4.3124},
    {-1021.7883, -339.8447, 15.0886},
    {-1021.7900, -339.8450, 15.0886},
    {-1126.9534, -339.2444, 17.7098},
    {-1126.9500, -339.2440, 17.7098},
    {-1262.9523, -339.0556, 17.7337},
    {-1262.9500, -339.0560, 17.7337},
    {-1409.2357, -350.0084, 19.6146},
    {-1409.2400, -350.0080, 19.6146},
    {-1558.8364, -360.8634, 26.6478},
    {-1558.8400, -360.8630, 26.6478},
    {-1682.7454, -391.4518, 16.6914},
    {-1682.7500, -391.4520, 16.6914},
    {-1021.7630, -487.5311, 9.4213},
    {-1021.7600, -487.5310, 9.4213},
    {-1108.8093, -483.4755, 10.0219},
    {-1108.8100, -483.4760, 10.0219},
    {-1247.0488, -492.1420, 16.2325},
    {-1247.0500, -492.1420, 16.2325},
    {-1422.4055, -484.0001, 39.1874},
    {-1422.4100, -484.0000, 39.1875},
    {-1553.1012, -498.3317, 40.5397},
    {-1553.1000, -498.3320, 40.5397},
    {-1717.8710, -487.7717, 33.7412},
    {-1717.8700, -487.7720, 33.7412},
    {-1826.9392, -533.0007, 17.3359},
    {-1826.9400, -533.0010, 17.3359},
    {-1019.4705, -611.1047, 9.1777},
    {-1019.4700, -611.1050, 9.1777},
    {-1102.9865, -611.5831, 8.6314},
    {-1102.9900, -611.5830, 8.6314},
    {-1256.9617, -647.3306, 7.5343},
    {-1256.9600, -647.3310, 7.5343},
    {-1450.5068, -637.7035, 43.4390},
    {-1450.5100, -637.7040, 43.4390},
    {-1572.3320, -665.8289, 50.7126},
    {-1572.3300, -665.8290, 50.7126},
    {-1716.4373, -661.3062, 51.2272},
    {-1716.4400, -661.3060, 51.2272},
    {-1867.9670, -647.1259, 35.4159},
    {-1867.9700, -647.1260, 35.4159},
    {-1962.5405, -696.6266, 18.7477},
    {-1962.5400, -696.6270, 18.7477},
    {-1019.3586, -864.4573, 28.5571},
    {-1019.3600, -864.4570, 28.5571},
    {-1104.3640, -877.0273, 27.7966},
    {-1104.3600, -877.0270, 27.7966},
    {-1258.2804, -810.2539, 14.4963},
    {-1258.2800, -810.2540, 14.4964},
    {-1450.2820, -795.5666, 43.4686},
    {-1450.2800, -795.5670, 43.4686},
    {-1555.2196, -810.8099, 55.8085},
    {-1555.2200, -810.8100, 55.8085},
    {-1724.9304, -780.8329, 64.5065},
    {-1724.9300, -780.8330, 64.5064},
    {-1876.6503, -798.2749, 56.0483},
    {-1876.6500, -798.2750, 56.0482},
    {-2006.0450, -809.2778, 39.6028},
    {-2006.0500, -809.2780, 39.6028},
    {-2101.8357, -881.1775, 1.5289},
    {-2101.8400, -881.1780, 1.5289},
    {-1018.1801, -960.3141, 34.1231},
    {-1018.1800, -960.3140, 34.1231},
    {-1103.9335, -955.0473, 33.7227},
    {-1103.9300, -955.0470, 33.7227},
    {-1252.2704, -965.8232, 33.0435},
    {-1252.2700, -965.8230, 33.0435},
    {-1415.0997, -974.0202, 44.9172},
    {-1415.1000, -974.0200, 44.9172},
    {-1557.8210, -963.4548, 58.1161},
    {-1557.8200, -963.4550, 58.1161},
    {-1715.5967, -969.8774, 69.1638},
    {-1715.6000, -969.8770, 69.1638},
    {-1868.1166, -958.0602, 72.2644},
    {-1868.1200, -958.0600, 72.2644},
    {-2032.1226, -970.3911, 42.2799},
    {-2032.1200, -970.3910, 42.2799},
    {-2124.2808, -981.5706, 40.2512},
    {-2124.2800, -981.5710, 40.2512},
    {-504.2223, -1149.5045, 17.3133},
    {-504.2220, -1149.5000, 17.3133},
    {-648.0898, -1151.5033, 13.0933},
    {-648.0900, -1151.5000, 13.0933},
    {-761.9763, -1139.6343, 32.1807},
    {-761.9760, -1139.6300, 32.1807},
    {-1020.1425, -1122.1469, 34.4960},
    {-1020.1400, -1122.1500, 34.4960},
    {-1105.6720, -1121.1014, 41.2193},
    {-1105.6700, -1121.1000, 41.2193},
    {-1264.7612, -1127.4221, 44.5911},
    {-1264.7600, -1127.4200, 44.5911},
    {-1413.1700, -1131.4470, 46.7239},
    {-1413.1700, -1131.4500, 46.7239},
    {-2105.6179, -1091.5981, 57.6913},
    {-2105.6200, -1091.6000, 57.6913},
    {-2154.6831, -1118.3696, 43.5184},
    {-2154.6800, -1118.3700, 43.5184},
    {-650.2255, -1267.4553, 31.4603},
    {-650.2260, -1267.4600, 31.4603},
    {-800.5952, -1278.9984, 31.2248},
    {-800.5950, -1279.0000, 31.2248},
    {-956.3765, -1285.6206, 35.7027},
    {-956.3760, -1285.6200, 35.7027},
    {-1103.4574, -1279.7695, 40.0176},
    {-1103.4600, -1279.7700, 40.0176},
    {-1267.0615, -1269.9368, 46.2926},
    {-1267.0600, -1269.9400, 46.2926},
    {-2169.2522, -1282.9058, 43.6452},
    {-2169.2500, -1282.9100, 43.6452},
    {-633.2020, -1444.7224, 36.4567},
    {-633.2020, -1444.7200, 36.4567},
    {-804.7533, -1441.9470, 43.8530},
    {-804.7530, -1441.9500, 43.8530},
    {-957.3399, -1436.0496, 42.6161},
    {-957.3400, -1436.0500, 42.6161},
    {-1094.2312, -1431.8003, 47.0225},
    {-1094.2300, -1431.8000, 47.0225},
    {-1188.9546, -1434.3965, 45.2578},
    {-1188.9500, -1434.4000, 45.2579},
    {-2196.4846, -1454.9661, 32.9943},
    {-2196.4800, -1454.9700, 32.9942},
    {-405.1055, -1596.3193, 42.6312},
    {-405.1060, -1596.3200, 42.6312},
    {-497.6938, -1593.6102, 39.9233},
    {-497.6940, -1593.6100, 39.9233},
    {-636.9105, -1586.5532, 36.7974},
    {-636.9110, -1586.5500, 36.7974},
    {-797.4528, -1569.0754, 44.3013},
    {-797.4530, -1569.0800, 44.3013},
    {-954.8556, -1538.3224, 42.4238},
    {-954.8560, -1538.3200, 42.4238},
    {-1101.9889, -1520.7449, 39.4851},
    {-1101.9900, -1520.7400, 39.4851},
    {-1197.8008, -1515.2152, 40.9199},
    {-1197.8000, -1515.2200, 40.9199},
    {-1763.9393, -1592.0532, 68.2151},
    {-1763.9400, -1592.0500, 68.2151},
    {-1857.0520, -1603.4595, 69.9429},
    {-1857.0500, -1603.4600, 69.9429},
    {-2033.9534, -1585.2756, 71.5286},
    {-2033.9500, -1585.2800, 71.5286},
    {-404.8092, -1753.4413, 54.0684},
    {-404.8090, -1753.4400, 54.0684},
    {-495.4305, -1767.2167, 43.2401},
    {-495.4300, -1767.2200, 43.2401},
    {-640.7526, -1738.5448, 36.2941},
    {-640.7530, -1738.5400, 36.2941},
    {-406.8009, -1914.1946, 54.7353},
    {-406.8010, -1914.1900, 54.7352},
    {-492.8379, -1907.9846, 41.5720},
    {-492.8380, -1907.9800, 41.5720},
    {-623.2772, -1904.6079, 33.3093},
    {-623.2770, -1904.6100, 33.3093},
    {-408.3550, -2069.2209, 35.7690},
    {-408.3550, -2069.2200, 35.7690},
    {-490.4131, -2066.8735, 35.3463},
    {-490.4130, -2066.8700, 35.3463},
    {-646.7482, -2070.6636, 39.2772},
    {-646.7480, -2070.6600, 39.2772},
    {-800.7643, -2087.4802, 42.0617},
    {-800.7640, -2087.4800, 42.0617},
    {-472.8098, -2149.9670, 31.9422},
    {-472.8100, -2149.9700, 31.9422},
    {-837.6971, -2231.3496, 20.1428},
    {-837.6970, -2231.3500, 20.1428},
    {-840.9651, -2333.0857, 15.7715},
    {-840.9650, -2333.0900, 15.7716},
    {-955.5780, -2383.9009, 19.7763},
    {-955.5780, -2383.9000, 19.7763},
    {-1565.2704, -2333.3909, 6.7225},
    {-1565.2700, -2333.3900, 6.7225},
    {-1704.9299, -2318.6738, -6.5228},
    {-1704.9300, -2318.6700, -6.5228},
    {537.7646, -2151.8975, 2.8100},
    {537.7650, -2151.9000, 2.8100},
    {744.0602, -2124.6616, 0.2798},
    {744.0600, -2124.6600, 0.2798},
    {911.2671, -2087.3686, -1.3205},
    {911.2670, -2087.3700, -1.3205},
    {1268.7762, -1458.9978, -16.3187},
    {1268.7800, -1459.0000, -16.3187},
    {1338.6423, -1350.2045, -7.1247},
    {1338.6400, -1350.2000, -7.1247},
    {1569.3332, -1105.2889, 0.6558},
    {1569.3300, -1105.2900, 0.6558},
    {1687.7675, -1069.0010, -7.3357},
    {1687.7700, -1069.0000, -7.3357},
    {-907.4113, -553.6991, 8.4577},
    {-907.4110, -553.6990, 8.4577},
    {-686.2140, -553.5809, 12.0300},
    {-686.2140, -553.5810, 12.0300},
    {-907.6626, -360.8279, 14.7883},
    {-907.6630, -360.8280, 14.7883},
    {-704.4594, -386.4555, 12.6831},
    {-704.4590, -386.4560, 12.6831},
    {-557.9201, -436.2756, 5.7878},
    {-557.9200, -436.2760, 5.7878},
    {1029.2344, -1325.9311, -7.3270},
    {1029.2300, -1325.9300, -7.3270},
    {979.2832, -1277.9136, -2.6215},
    {979.2830, -1277.9100, -2.6215},
    {1030.9712, -1276.8433, -10.6850},
    {1030.9700, -1276.8400, -10.6850},
    {512.6350, -1429.0186, 2.3727},
    {512.6350, -1429.0200, 2.3727},
    {601.9016, -1427.6699, 0.9482},
    {601.9020, -1427.6700, 0.9482},
    {460.8322, -1381.7969, 4.0681},
    {460.8320, -1381.8000, 4.0681},
    {512.9010, -1379.8939, 2.4084},
    {512.9010, -1379.8900, 2.4084},
    {605.8666, -1379.4670, 0.6353},
    {605.8670, -1379.4700, 0.6353},
    {873.8844, -1727.3774, 1.2317},
    {873.8840, -1727.3800, 1.2317},
    {810.3728, -1716.4168, 1.6451},
    {810.3730, -1716.4200, 1.6451},
    {837.3959, -1733.9592, 1.5879},
    {837.3960, -1733.9600, 1.5879},
    {754.0073, -1682.3520, 1.5867},
    {754.0070, -1682.3500, 1.5867},
    {803.7533, -1678.1775, 1.5620},
    {803.7530, -1678.1800, 1.5620},
    {1080.3795, -1640.4684, -2.1296},
    {1080.3800, -1640.4700, -2.1296},
    {1128.1323, -1654.2560, -3.1442},
    {1128.1300, -1654.2600, -3.1442},
    {1173.0614, -1590.3917, -3.2172},
    {1173.0600, -1590.3900, -3.2172},
    {1079.9152, -1536.7972, 0.5154},
    {1079.9200, -1536.8000, 0.5154},
    {1185.2212, -1535.6499, -3.8542},
    {1185.2200, -1535.6500, -3.8542},
    {1220.9840, -1518.7332, -8.7130},
    {1220.9800, -1518.7300, -8.7130},
    {1184.9421, -1479.0825, -4.9192},
    {1184.9400, -1479.0800, -4.9192},
    {1235.4541, -1481.6751, -12.5261},
    {1235.4500, -1481.6800, -12.5261},
    {1141.8508, -1829.8906, -1.0278},
    {1141.8500, -1829.8900, -1.0278},
    {1140.3423, -1777.4983, -1.3078},
    {1140.3400, -1777.5000, -1.3078},
    {1130.0707, -1717.6444, -2.6773},
    {1130.0700, -1717.6400, -2.6773},
    {1083.5874, -1676.1665, -5.9139},
    {1083.5900, -1676.1700, -5.9139},
    {1121.1978, -1662.7881, -5.0551},
    {1121.2000, -1662.7900, -5.0551},
    {876.8956, -2034.7982, 2.2340},
    {876.8960, -2034.8000, 2.2340},
    {929.4897, -2031.3038, 0.8540},
    {929.4900, -2031.3000, 0.8540},
    {983.0525, -2033.0786, -2.1401},
    {983.0520, -2033.0800, -2.1401},
    {1031.8166, -2022.3223, -2.2599},
    {1031.8200, -2022.3200, -2.2599},
    {659.8920, -2036.1553, 3.5209},
    {659.8920, -2036.1600, 3.5209},
    {711.4052, -2036.8619, 3.0531},
    {711.4050, -2036.8600, 3.0531},
    {766.8552, -2030.8955, 1.7923},
    {766.8550, -2030.9000, 1.7923},
    {821.9050, -2028.3384, 2.2941},
    {821.9050, -2028.3400, 2.2941},
    {663.4592, -1983.8589, 0.9432},
    {663.4590, -1983.8600, 0.9432},
    {1281.9768, -1234.8474, 6.7604},
    {1281.9800, -1234.8500, 6.7604},
    {1335.1306, -1232.2341, 6.5857},
    {1335.1300, -1232.2300, 6.5857},
    {1386.8077, -1233.1500, 4.4100},
    {1386.8100, -1233.1500, 4.4100},
    {1424.7838, -1233.8196, 1.3823},
    {1424.7800, -1233.8200, 1.3823},
    {1389.8125, -1178.3851, 3.2502},
    {1389.8100, -1178.3900, 3.2502},
    {1425.6779, -1182.1095, 1.3823},
    {1425.6800, -1182.1100, 1.3823},
    {1446.3384, -1122.7740, 2.7097},
    {1446.3400, -1122.7700, 2.7097},
    {1448.1763, -1071.2388, 6.1023},
    {1448.1800, -1071.2400, 6.1023},
    {1078.9623, -1237.0988, -13.6416},
    {1078.9600, -1237.1000, -13.6416},
    {1133.9490, -1236.7938, -5.4834},
    {1133.9500, -1236.7900, -5.4834},
    {1195.4661, -1243.4009, 4.4101},
    {1195.4700, -1243.4000, 4.4101},
    {1242.3617, -1245.9573, 6.5858},
    {1242.3600, -1245.9600, 6.5858},
    {1078.1876, -1190.4949, -14.4508},
    {1078.1900, -1190.4900, -14.4508},
    {1136.8321, -1192.3013, -5.7186},
    {1136.8300, -1192.3000, -5.7186},
    {1192.2183, -1188.6283, 1.9122},
    {1192.2200, -1188.6300, 1.9122},
    {1240.6427, -1190.9260, 6.7604},
    {1240.6400, -1190.9300, 6.7604},
    {1081.6223, -1131.8713, -10.5041},
    {1081.6200, -1131.8700, -10.5041},
    {1134.3154, -1134.9844, -7.0634},
    {1134.3200, -1134.9800, -7.0634},
    {1191.9810, -1133.0561, -0.1167},
    {1191.9800, -1133.0600, -0.1167},
    {1079.0615, -1078.7407, -3.0861},
    {1079.0600, -1078.7400, -3.0861},
    {1134.0648, -1078.0707, -3.8949},
    {1134.0600, -1078.0700, -3.8949},
    {1192.6934, -1078.5792, -0.8441},
    {1192.6900, -1078.5800, -0.8441},
    {1289.2548, -1202.9918, 6.5383},
    {1289.2500, -1202.9900, 6.5383},
    {337.5410, -2211.2009, 9.3692},
    {337.5410, -2211.2000, 9.3692},
    {-284.4139, -1825.2212, 76.6445},
    {-284.4140, -1825.2200, 76.6445},
    {-282.9110, -1613.8607, 59.1823},
    {-282.9110, -1613.8600, 59.1823},
    {-77.3632, -1614.6051, 75.9951},
    {-77.3632, -1614.6100, 75.9951},
    {-905.3951, -1185.3077, 33.1349},
    {-905.3950, -1185.3100, 33.1349},
    {-904.5609, -966.1165, 33.3733},
    {-904.5610, -966.1170, 33.3733},
    {-699.3370, -977.4017, 9.1377},
    {-699.3370, -977.4020, 9.1377},
    {-1109.9052, -762.8325, 15.5263},
    {-1109.9100, -762.8320, 15.5263},
    {-904.8892, -763.5648, 12.1585},
    {-904.8890, -763.5650, 12.1585},
    {-699.7103, -758.4114, 4.5705},
    {-699.7100, -758.4110, 4.5705},
    {-1285.3331, -655.2900, 9.9342},
    {-1285.3300, -655.2900, 9.9342},
    {-1107.1630, -655.0793, 10.1719},
    {-1107.1600, -655.0790, 10.1719},
    {-846.6719, -655.0756, -3.1921},
    {-846.6720, -655.0760, -3.1921},
    {-703.0059, -656.3108, 6.6333},
    {-703.0060, -656.3110, 6.6333},
    {-387.6812, -1812.9688, 72.2885},
    {-387.6810, -1812.9700, 72.2885},
    {-281.1786, -2038.2972, 63.2219},
    {-281.1790, -2038.3000, 63.2219},
    {-78.1525, -2039.4409, 60.6716},
    {-78.1525, -2039.4400, 60.6716},
    {306.1243, -2065.1592, 20.4556},
    {306.1240, -2065.1600, 20.4556},
    {489.5254, -2060.3965, 4.5754},
    {489.5250, -2060.4000, 4.5754},
    {318.4250, -1955.4108, 36.2078},
    {318.4250, -1955.4100, 36.2078},
    {487.1433, -1895.1464, 6.2412},
    {487.1430, -1895.1500, 6.2412},
    {138.9432, -2223.7156, 12.9276},
    {138.9430, -2223.7200, 12.9276},
    {-69.9573, -2257.7385, 17.9423},
    {-69.9573, -2257.7400, 17.9422},
    {-707.7429, -2257.6047, 22.2758},
    {-707.7430, -2257.6000, 22.2758},
    {-696.8790, -2475.4927, 20.0577},
    {-696.8790, -2475.4900, 20.0577},
    {-500.4255, -2468.9612, 15.3640},
    {-500.4260, -2468.9600, 15.3640},
    {-497.1385, -2261.0706, 35.0631},
    {-497.1390, -2261.0700, 35.0631},
    {-287.1138, -2408.2168, 23.8450},
    {-287.1140, -2408.2200, 23.8450},
    {-288.2430, -2258.5190, 39.3142},
    {-288.2430, -2258.5200, 39.3142},
    {-147.6000, -2382.1218, 10.9783},
    {-147.6000, -2382.1200, 10.9783},
    {976.8805, -1632.8190, -1.6282},
    {976.8800, -1632.8200, -1.6282},
    {797.8121, -1855.4558, 2.8323},
    {797.8120, -1855.4600, 2.8323},
    {1161.3026, -1475.1837, -8.3030},
    {1161.3000, -1475.1800, -8.3030},
    {1161.0831, -1344.2096, -5.7705},
    {1161.0800, -1344.2100, -5.7705},
    {925.9598, -1791.7668, 1.1851},
    {925.9600, -1791.7700, 1.1851},
    {979.1343, -1777.6550, 1.0338},
    {979.1340, -1777.6600, 1.0338},
    {1031.0702, -1632.5367, -1.7498},
    {1031.0700, -1632.5400, -1.7498},
    {977.9061, -1582.1545, 0.4558},
    {977.9060, -1582.1500, 0.4558},
    {1031.0656, -1578.8928, 0.5493},
    {1031.0700, -1578.8900, 0.5493},
    {590.8915, -1432.5880, 0.6353},
    {590.8910, -1432.5900, 0.6353},
    {590.6453, -1383.1156, 0.6353},
    {590.6450, -1383.1200, 0.6353},
    {605.8666, -1379.4669, 0.6353},
    {605.8670, -1379.4700, 0.6353},
    {925.9374, -1827.5055, 2.7326},
    {925.9370, -1827.5100, 2.7326},
    {1031.1030, -1830.3390, 0.8879},
    {1031.1000, -1830.3400, 0.8879},
    {1030.7533, -1778.3849, 1.0037},
    {1030.7500, -1778.3800, 1.0037},
    {979.2603, -1725.7102, -0.2253},
    {979.2600, -1725.7100, -0.2253},
    {1031.8607, -1726.0005, -1.4782},
    {1031.8600, -1726.0000, -1.4782},
    {981.1930, -1676.7750, -4.6911},
    {981.1930, -1676.7800, -4.6911},
    {1030.9144, -1677.6654, -6.0784},
    {1030.9100, -1677.6700, -6.0784},
    {754.0073, -1682.3519, 1.5867},
    {754.0070, -1682.3500, 1.5867},
    {564.6471, -1479.5831, 3.3122},
    {564.6470, -1479.5800, 3.3122},
    {1079.8370, -1594.8888, 0.6089},
    {1079.8400, -1594.8900, 0.6089},
    {1131.9929, -1597.6327, -2.6421},
    {1131.9900, -1597.6300, -2.6421},
    {1131.3356, -1537.8802, -0.0749},
    {1131.3400, -1537.8800, -0.0749},
    {1132.9374, -1479.4681, -0.5094},
    {1132.9400, -1479.4700, -0.5094},
    {1083.9252, -1830.2848, 0.8920},
    {1083.9300, -1830.2800, 0.8920},
    {1085.7208, -1776.7747, 0.8152},
    {1085.7200, -1776.7700, 0.8152},
    {1084.1273, -1716.9744, -3.3280},
    {1084.1300, -1716.9700, -3.3280},
    {876.1304, -1984.0040, 2.8809},
    {876.1300, -1984.0000, 2.8809},
    {929.6442, -1986.6885, 2.6561},
    {929.6440, -1986.6900, 2.6561},
    {983.7529, -1984.3221, 2.2157},
    {983.7530, -1984.3200, 2.2157},
    {1032.8332, -1984.3925, 0.6567},
    {1032.8300, -1984.3900, 0.6567},
    {875.4833, -1929.0941, -0.2829},
    {875.4830, -1929.0900, -0.2829},
    {928.8358, -1932.6423, 2.8809},
    {928.8360, -1932.6400, 2.8809},
    {981.8162, -1928.2932, 2.0360},
    {981.8160, -1928.2900, 2.0360},
    {874.4436, -1880.1666, 1.4294},
    {874.4440, -1880.1700, 1.4294},
    {929.1333, -1878.7450, 2.8061},
    {929.1330, -1878.7400, 2.8061},
    {981.6762, -1879.2742, 1.1448},
    {981.6760, -1879.2700, 1.1448},
    {710.6138, -1985.4974, 1.2519},
    {710.6140, -1985.5000, 1.2519},
    {764.2004, -1986.8295, 1.3821},
    {764.2000, -1986.8300, 1.3821},
    {821.3436, -1987.4977, 2.8570},
    {821.3440, -1987.5000, 2.8570},
    {712.2310, -1931.0677, 1.3054},
    {712.2310, -1931.0700, 1.3054},
    {767.9783, -1931.0115, 1.2521},
    {767.9780, -1931.0100, 1.2521},
    {820.7788, -1930.5465, 1.1002},
    {820.7790, -1930.5500, 1.1002},
    {821.7211, -1878.8561, 2.8489},
    {821.7210, -1878.8600, 2.8489},
    {977.4896, -1829.9254, 1.0324},
    {977.4900, -1829.9300, 1.0324},
    {1088.1591, -1931.2996, -1.0033},
    {1088.1600, -1931.3000, -1.0033},
    {613.2856, -2018.8793, 3.0139},
    {613.2860, -2018.8800, 3.0139},
    {633.8478, -1939.6466, 0.9928},
    {633.8480, -1939.6500, 0.9928},
    {855.5079, -1814.3520, 2.8465},
    {855.5080, -1814.3500, 2.8465},
    {487.1177, -1712.0166, 21.8011},
    {487.1180, -1712.0200, 21.8011},
    {675.3759, -1750.4499, 6.2895},
    {675.3760, -1750.4500, 6.2895},
    {484.4135, -1549.8584, 28.4351},
    {484.4130, -1549.8600, 28.4351},
    {822.8925, -1545.7258, 1.6249},
    {822.8920, -1545.7300, 1.6249},
    {684.7162, -1440.7172, 3.6353},
    {684.7160, -1440.7200, 3.6353},
    {808.8741, -1448.9248, 1.7002},
    {808.8740, -1448.9200, 1.7002},
    {851.9822, -1596.0878, 1.4314},
    {851.9820, -1596.0900, 1.4314},
    {611.4711, -1611.6503, 2.7714},
    {611.4710, -1611.6500, 2.7714},
    {657.3562, -1611.5319, 1.2825},
    {657.3560, -1611.5300, 1.2825},
    {693.1506, -1611.7524, 1.4678},
    {693.1510, -1611.7500, 1.4678},
    {746.2820, -1597.1162, 1.7376},
    {746.2820, -1597.1200, 1.7376},
    {606.6497, -1555.6367, 1.4232},
    {606.6500, -1555.6400, 1.4232},
    {646.8103, -1546.5322, 1.1372},
    {646.8100, -1546.5300, 1.1372},
    {694.0781, -1555.1827, 1.4384},
    {694.0780, -1555.1800, 1.4384},
    {747.3558, -1557.2609, 1.7809},
    {747.3560, -1557.2600, 1.7809},
    {613.9401, -1495.0875, 3.2888},
    {613.9400, -1495.0900, 3.2888},
    {650.0072, -1496.7755, 3.6353},
    {650.0070, -1496.7800, 3.6353},
    {701.6377, -1495.5515, 1.3675},
    {701.6380, -1495.5500, 1.3675},
    {234.7622, -1355.1440, 40.1777},
    {234.7620, -1355.1400, 40.1777},
    {752.7672, -1490.6969, 1.7638},
    {752.7670, -1490.7000, 1.7638},
    {315.0691, -1463.9038, 57.1802},
    {315.0690, -1463.9000, 57.1802},
    {878.8651, -1677.3016, 1.0616},
    {878.8650, -1677.3000, 1.0616},
    {186.2379, -1981.7192, 44.5648},
    {186.2380, -1981.7200, 44.5648},
    {927.4152, -1675.6835, -0.5226},
    {927.4150, -1675.6800, -0.5226},
    {87.9953, -1982.6544, 53.7193},
    {87.9953, -1982.6500, 53.7193},
    {889.1798, -1608.9858, 1.0655},
    {889.1800, -1608.9900, 1.0655},
    {180.7836, -2095.9995, 20.3848},
    {180.7840, -2096.0000, 20.3848},
    {926.3136, -1621.8291, 0.1667},
    {926.3140, -1621.8300, 0.1667},
    {88.2327, -2091.4929, 24.1717},
    {88.2327, -2091.4900, 24.1717},
    {888.4535, -1582.0791, 1.2274},
    {888.4530, -1582.0800, 1.2274},
    {62.1374, -1775.1051, 107.7648},
    {62.1374, -1775.1100, 107.7650},
    {927.8501, -1558.0881, 0.8209},
    {927.8500, -1558.0900, 0.8209},
    {172.2215, -1906.4427, 78.4721},
    {172.2210, -1906.4400, 78.4721},
    {982.5488, -1543.6918, 0.6299},
    {982.5490, -1543.6900, 0.6299},
    {58.8126, -1884.3646, 86.9684},
    {58.8126, -1884.3600, 86.9684},
    {1035.6774, -1548.3187, 0.6102},
    {1035.6800, -1548.3200, 0.6102},
    {98.2591, -1720.2048, 110.9271},
    {98.2591, -1720.2000, 110.9270},
    {885.9730, -1519.2644, 1.3162},
    {885.9730, -1519.2600, 1.3162},
    {280.8207, -1816.0199, 102.3619},
    {280.8210, -1816.0200, 102.3620},
    {919.1971, -1517.1429, 0.9983},
    {919.1970, -1517.1400, 0.9983},
    {170.3535, -1817.3210, 103.1835},
    {170.3530, -1817.3200, 103.1830},
    {982.8915, -1516.7397, 0.6753},
    {982.8910, -1516.7400, 0.6753},
    {75.6641, -1823.1764, 104.0995},
    {75.6641, -1823.1800, 104.0990},
    {1034.3226, -1513.7018, 0.6148},
    {1034.3200, -1513.7000, 0.6148},
    {378.3262, -1779.4033, 49.5508},
    {378.3260, -1779.4000, 49.5508},
    {780.1615, -1790.8547, 1.8829},
    {780.1610, -1790.8500, 1.8829},
    {318.2311, -1816.5251, 85.1550},
    {318.2310, -1816.5300, 85.1550},
    {828.3285, -1793.1827, 1.7540},
    {828.3280, -1793.1800, 1.7540},
    {376.6779, -1881.5501, 44.1253},
    {376.6780, -1881.5500, 44.1253},
    {883.6777, -1794.0491, 1.4170},
    {883.6780, -1794.0500, 1.4170},
    {278.3968, -1876.6536, 66.9465},
    {278.3970, -1876.6500, 66.9465},
    {913.9899, -1761.3331, 1.2170},
    {913.9900, -1761.3300, 1.2170},
    {173.7206, -1529.6721, 101.3329},
    {173.7210, -1529.6700, 101.3330},
    {780.4933, -1722.6213, 1.7425},
    {780.4930, -1722.6200, 1.7425},
    {74.7032, -1558.3483, 85.7270},
    {74.7032, -1558.3500, 85.7270},
    {820.7192, -1722.6903, 1.5839},
    {820.7190, -1722.6900, 1.5839},
    {54.1712, -1667.6981, 91.1184},
    {54.1712, -1667.7000, 91.1184},
    {883.7058, -1730.8829, 1.2881},
    {883.7060, -1730.8800, 1.2881},
    {318.5635, -1554.3297, 57.4001},
    {318.5640, -1554.3300, 57.4001},
    {916.9332, -1733.0524, 1.1147},
    {916.9330, -1733.0500, 1.1147},
    {373.9733, -1672.7895, 61.9121},
    {373.9730, -1672.7900, 61.9121},
    {784.0072, -1667.1101, 1.6742},
    {784.0070, -1667.1100, 1.6742},
    {344.7735, -1307.1267, 14.0708},
    {344.7730, -1307.1300, 14.0708},
    {821.3779, -1667.1685, 1.4485},
    {821.3780, -1667.1700, 1.4485},
    {255.8338, -1316.8730, 27.3240},
    {255.8340, -1316.8700, 27.3241},
    {285.9950, -1716.1554, 103.1818},
    {285.9950, -1716.1600, 103.1820},
    {849.7903, -1646.0835, 1.1805},
    {849.7900, -1646.0800, 1.1805},
    {347.9801, -1412.6705, 46.3704},
    {347.9800, -1412.6700, 46.3704},
    {176.6242, -1719.2726, 109.1822},
    {176.6240, -1719.2700, 109.1820},
    {986.0558, -1420.5565, -2.5038},
    {986.0560, -1420.5600, -2.5038},
    {266.5999, -1410.3772, 60.6761},
    {266.6000, -1410.3800, 60.6761},
    {173.9467, -1347.4862, 41.3518},
    {173.9470, -1347.4900, 41.3518},
    {632.4338, -1854.8589, 1.2235},
    {632.4340, -1854.8600, 1.2235},
    {71.2150, -1349.2960, 40.8853},
    {71.2150, -1349.3000, 40.8853},
    {721.4831, -1855.7047, 1.5972},
    {721.4830, -1855.7000, 1.5972},
    {176.1024, -1450.0966, 68.2004},
    {176.1020, -1450.1000, 68.2004},
    {686.0733, -1679.4663, 5.1399},
    {686.0730, -1679.4700, 5.1399},
    {75.1984, -1447.8022, 63.2579},
    {75.1984, -1447.8000, 63.2579},
    {785.4111, -1668.8547, 1.4545},
    {785.4110, -1668.8500, 1.4545},
    {-1445.9241, -2788.5537, 34.1882},
    {-1370.6025, -2771.5767, 38.2572},
    {-1237.5471, -2741.9016, 39.3740},
    {-1102.9840, -2735.6719, 38.1390},
    {-972.9555, -2726.4751, 36.1397},
    {-1334.8254, -2638.3008, 38.6215},
    {-1235.1897, -2637.8547, 36.5136},
    {-1108.9841, -2641.2930, 36.4920},
    {-968.6592, -2639.4536, 38.9986},
    {-833.8032, -2634.8731, 29.8121},
    {-751.9528, -2602.2319, 18.4436},
    {-1347.9299, -2536.1355, 28.6228},
    {-1238.1517, -2505.5576, 32.1108},
    {-1107.8686, -2503.3362, -258.3420},
    {-965.9139, -2530.3364, -259.9210},
    {-838.4810, -2502.0952, 35.2376},
    {-711.7610, -2504.3196, 30.5428},
    {-1100.6405, -2370.5185, 37.4447},
    {-1008.3777, -2337.8247, 42.0248},
    {-804.9480, -2409.7046, 40.4434},
    {-701.0000, -2377.0210, 37.7477},
    {-572.2812, -2367.6802, 35.9061},
    {-417.0705, -2347.8416, 39.2206},
    {-305.2562, -2391.0986, 37.2410},
    {-214.6565, -2355.8013, 37.7493},
    {-1744.1948, -2198.9678, 65.9478},
    {-1633.0532, -2228.0308, 60.7883},
    {-1503.1682, -2224.9363, 62.1964},
    {-1381.8074, -2206.7730, 58.0991},
    {-1235.5749, -2231.3076, 53.0827},
    {-1101.6567, -2238.1008, 49.3453},
    {-990.0429, -2236.5312, 46.8262},
    {-679.3632, -2231.1392, 40.4721},
    {-571.5263, -2240.4519, 42.2459},
    {-467.8092, -2228.1592, 38.2948},
    {-185.9507, -2240.1201, 39.4092},
    {-56.1568, -2174.3230, 30.1555},
    {-1906.2900, -2083.0173, 69.1114},
    {-1768.3037, -2104.3018, 63.4894},
    {-1638.5662, -2089.9404, 55.9337},
    {-1510.1772, -2108.5203, 55.5532},
    {-1366.0347, -2104.5642, 55.0713},
    {-1237.1700, -2102.5981, 51.8783},
    {-1100.3289, -2087.9414, 54.9580},
    {-968.4802, -2103.1172, 53.2568},
    {-834.7111, -2114.3071, 50.4576},
    {-696.5103, -2104.4292, 43.3497},
    {-566.4902, -2099.6645, 44.0137},
    {-436.8730, -2104.2493, 40.1982},
    {-293.6108, -2099.0068, 39.5148},
    {-163.6444, -2105.2837, 37.8732},
    {-32.4753, -2103.4756, 35.3826},
    {103.6989, -2098.6638, 31.2684},
    {247.6114, -2098.8828, 23.1861},
    {365.5783, -2098.7253, 17.2147},
    {504.9588, -2098.0024, 10.3388},
    {642.4355, -2072.9780, 10.1442},
    {772.2768, -2078.1748, 9.3617},
    {873.0381, -2049.7192, 9.3002},
    {-2135.5896, -1916.7221, 75.6477},
    {-2038.6260, -1969.3118, 75.4313},
    {-1910.3455, -1971.2017, 74.5748},
    {-1774.7239, -1970.0772, 68.2815},
    {-1640.4441, -1970.3452, 60.0690},
    {-1512.3931, -1993.8694, 58.5539},
    {-1370.0723, -1997.8298, 54.6198},
    {-1230.5344, -2006.3751, 53.6590},
    {-1097.8219, -1970.6074, 55.9613},
    {-968.1592, -1969.9918, 57.9878},
    {-835.6298, -1965.3610, 57.6005},
    {-698.0369, -1960.6191, 50.3222},
    {-568.2969, -1972.7957, 42.9378},
    {-431.1914, -1969.9612, 38.1938},
    {-295.0353, -2014.3977, 39.7971},
    {-179.4593, -2021.4876, 37.7209},
    {-25.1103, -2023.1716, 33.9468},
    {100.7241, -2020.4762, 31.1384},
    {236.5344, -2025.0198, 25.5805},
    {374.0303, -1980.9698, 15.5532},
    {498.0646, -1973.4836, 9.1339},
    {639.1802, -1976.4851, 8.5770},
    {765.8893, -1973.7760, 8.1049},
    {909.1236, -1965.0646, 8.2347},
    {1024.0886, -1961.1101, 9.2546},
    {-2172.5420, -1835.9520, 41.1992},
    {-2040.1929, -1831.9812, 76.1611},
    {-1907.5796, -1839.2200, 75.5595},
    {-1772.3672, -1841.3838, 73.9702},
    {-1649.4373, -1854.0735, 67.8243},
    {-1332.0369, -1792.8579, 52.3322},
    {-1231.6260, -1813.0134, 58.1163},
    {-1100.2048, -1839.1659, 58.4222},
    {-968.5403, -1828.3669, 57.0753},
    {-835.4775, -1848.7046, 58.0429},
    {-702.0886, -1828.5507, 52.3369},
    {-613.7217, -1877.1899, 43.8408},
    {-433.8214, -1832.2986, 52.8768},
    {-297.9523, -1831.2701, 91.4684},
    {-165.5374, -1840.0334, 103.1538},
    {-27.5474, -1834.4818, 109.7580},
    {99.5892, -1826.7534, 109.7020},
    {234.2862, -1824.1182, 107.3508},
    {367.3545, -1809.0098, 56.3886},
    {506.2967, -1839.6238, 9.4617},
    {673.2129, -1880.4003, 7.7662},
    {768.1739, -1875.6129, 6.3409},
    {921.2881, -1839.3444, 8.6845},
    {1039.8772, -1837.2593, 7.7488},
    {1109.5588, -1829.7134, 5.8973},
    {-2177.7903, -1710.9298, 75.6488},
    {-2039.8977, -1703.0908, 78.3065},
    {-1910.7710, -1702.7172, 76.9176},
    {-1793.9832, -1717.9940, 74.6299},
    {-1583.5828, -1652.7688, 60.7730},
    {-1496.6423, -1684.1011, 61.7525},
    {-1369.2820, -1704.9276, 60.5954},
    {-1241.8154, -1716.9663, 59.2101},
    {-1099.4407, -1712.4708, 56.8062},
    {-974.5113, -1705.6730, 58.8570},
    {-835.0556, -1710.9804, 54.6119},
    {-702.4559, -1705.9478, 50.7022},
    {-565.3044, -1650.9885, 39.1043},
    {-420.3049, -1700.9214, 51.3492},
    {-296.7117, -1707.4504, 80.1635},
    {-167.1849, -1710.9425, 90.5656},
    {-36.8951, -1702.4431, 93.8024},
    {114.6907, -1706.6919, 115.1983},
    {234.5626, -1705.1073, 108.8184},
    {370.4409, -1695.3796, 58.7348},
    {503.6148, -1701.0698, 15.9220},
    {930.9308, -1688.9032, 5.5982},
    {1037.5413, -1747.5643, 5.5679},
    {-2113.0386, -1631.8668, 78.4164},
    {-2037.7983, -1570.4915, 79.5201},
    {-1905.5278, -1572.6216, 79.4909},
    {-1823.5811, -1607.5933, 73.4972},
    {-1619.2510, -1568.9751, 63.3048},
    {-1504.7859, -1567.5359, 61.1643},
    {-1367.1663, -1551.1050, 56.3824},
    {-1233.6082, -1569.9871, 52.6725},
    {-1103.2192, -1578.2549, 50.6095},
    {-976.3240, -1581.1548, 51.5217},
    {-835.7852, -1580.6565, 48.3121},
    {-691.0747, -1572.3562, 45.9637},
    {-568.4420, -1572.6455, 42.1500},
    {-431.5660, -1574.7100, 47.4167},
    {-294.9834, -1568.9523, 63.9749},
    {-170.3569, -1571.4025, 64.3962},
    {-25.2608, -1570.0444, 67.1204},
    {93.5605, -1568.2919, 90.9007},
    {236.4512, -1565.2361, 108.9065},
    {370.2499, -1570.2141, 62.6588},
    {499.3428, -1574.3820, 10.1596},
    {637.2237, -1545.2869, 5.8040},
    {724.5677, -1531.4607, 6.1898},
    {932.4315, -1595.5476, 5.5177},
    {1035.9897, -1564.9121, 44.7240},
    {1125.3499, -1551.7181, 5.2700},
    {-2026.4509, -1438.2624, 76.0251},
    {-1936.6497, -1434.3585, 76.4034},
    {-1767.4790, -1416.0734, 78.3748},
    {-1631.4380, -1438.5233, 67.1134},
    {-1508.2832, -1438.4630, 53.5334},
    {-1381.8330, -1434.5986, 58.8426},
    {-1255.6115, -1435.2140, 49.4392},
    {-1093.8416, -1410.7632, 60.8282},
    {-961.6174, -1417.5424, 52.5301},
    {-835.3205, -1427.7478, 49.9859},
    {-737.5055, -1433.0585, 44.5662},
    {-536.6993, -1451.1635, 38.7555},
    {-437.1905, -1436.5236, 37.6726},
    {-298.1179, -1435.2751, 46.0601},
    {-164.6678, -1436.6558, 48.5777},
    {-29.4004, -1436.7344, 54.9361},
    {101.8403, -1468.6173, 82.4356},
    {225.8642, -1478.0474, 101.9908},
    {370.3413, -1436.4597, 60.8267},
    {502.8336, -1434.4929, 9.6220},
    {638.0776, -1427.2812, 7.9221},
    {745.4932, -1433.0836, 6.3530},
    {1059.5513, -1466.3613, 5.6001},
    {1126.9744, -1481.1314, 5.3534},
    {-2117.2983, -1287.8823, 81.3429},
    {-2039.3325, -1302.7834, 82.7916},
    {-1908.1699, -1302.5430, 74.7519},
    {-1772.6353, -1305.7293, 74.7814},
    {-1638.7981, -1302.9166, 70.1820},
    {-1505.3276, -1288.5464, 59.9522},
    {-1418.1626, -1326.4851, 57.2177},
    {-1224.5398, -1306.6117, 47.3678},
    {-1101.4341, -1303.0321, 47.8664},
    {-966.4343, -1305.4597, 36.7927},
    {-838.9928, -1308.0919, 36.9107},
    {-702.7277, -1304.5964, 37.6750},
    {-525.4497, -1359.3630, 41.3191},
    {-438.6448, -1297.0204, 37.6433},
    {-302.6691, -1300.7585, 36.6024},
    {-161.4748, -1302.3147, 39.2081},
    {-31.2912, -1300.7417, 36.5975},
    {106.1977, -1258.4464, 31.8533},
    {234.5445, -1288.9407, 24.1216},
    {366.8043, -1300.7667, 15.9627},
    {503.0898, -1307.4822, 10.5081},
    {634.1011, -1299.1174, 10.4363},
    {771.7340, -1304.3358, 8.8770},
    {886.6644, -1304.1855, 8.8787},
    {1218.5857, -1255.2139, 14.1155},
    {1297.8543, -1263.7323, 11.1394},
    {-2107.0891, -1218.1092, 87.2623},
    {-2039.4490, -1174.2471, 84.0341},
    {-1907.9602, -1172.0560, 75.4708},
    {-1771.3999, -1161.7555, 72.5424},
    {-1635.4595, -1164.7135, 69.9451},
    {-1500.5024, -1169.4823, 60.8099},
    {-1427.7454, -1174.3671, 53.5601},
    {-1219.6626, -1189.7598, 51.5982},
    {-1102.2256, -1170.0294, 47.4163},
    {-991.1067, -1172.4337, 38.6746},
    {-768.2812, -1236.0936, 30.1623},
    {-692.7589, -1173.1542, 35.7720},
    {-564.6735, -1172.1368, 39.0179},
    {-431.1106, -1164.6727, 38.1662},
    {-303.8062, -1165.0735, 36.8710},
    {-166.3022, -1169.7518, 33.4872},
    {-16.8914, -1168.8228, 34.0750},
    {101.7972, -1155.6763, 29.0544},
    {235.2458, -1206.4591, 23.8046},
    {339.4614, -1216.1353, 12.5123},
    {559.5409, -1229.5223, 9.0422},
    {629.5673, -1168.6101, 11.6088},
    {756.7776, -1167.8701, 8.9845},
    {925.3499, -1157.0504, 6.6518},
    {1225.3140, -1186.5470, 13.8355},
    {1304.8914, -1164.9960, 11.1986},
    {1389.3799, -1169.6757, 12.8550},
    {-2019.2522, -1041.0791, 84.7719},
    {-1903.4397, -1058.2275, 79.3655},
    {-1770.9680, -1035.7782, 77.4101},
    {-1637.6338, -1034.1126, 72.2832},
    {-1505.9465, -1034.1924, 63.1171},
    {-1368.3110, -1032.5245, 49.0350},
    {-1233.0181, -1035.5022, 40.9312},
    {-1100.5772, -1036.1060, 37.6223},
    {-1000.7903, -1015.7720, 41.0297},
    {-699.8604, -1032.0748, 35.1149},
    {-518.4477, -1091.9745, 33.1127},
    {-428.3995, -1061.2809, 37.8636},
    {-300.3982, -1051.2358, 34.8175},
    {-165.8099, -1036.6626, 35.3950},
    {-37.2446, -1037.2108, 31.2453},
    {100.0796, -1068.5925, 29.1193},
    {235.2303, -1052.0476, 29.3843},
    {371.1755, -1045.6014, 28.5859},
    {501.5666, -1023.8259, 27.8616},
    {641.0355, -1034.8204, 16.6985},
    {769.7189, -1035.3406, 9.2638},
    {902.7857, -1035.8369, 9.1803},
    {1039.2878, -1029.8417, 9.5693},
    {1181.2676, -1017.2886, 11.7696},
    {1305.5662, -1053.7245, 13.7175},
    {1406.9497, -1080.3219, 13.6095},
    {1604.1970, -977.2183, 4.9977},
    {1705.6040, -979.7960, 11.2738},
    {-2010.3298, -911.0328, 85.3712},
    {-1903.1287, -899.2047, 80.1603},
    {-1772.7505, -905.3627, 75.1560},
    {-1638.9846, -911.8102, 72.1309},
    {-1505.9912, -901.7649, 60.7715},
    {-1369.7395, -899.8998, 45.8809},
    {-1234.0540, -908.1155, 37.2872},
    {-1103.8879, -901.4334, 35.2760},
    {-971.4109, -905.8849, 38.9487},
    {-832.4550, -906.4260, 37.5254},
    {-733.6731, -901.8956, 34.3774},
    {-157.3973, -964.1766, 35.6409},
    {-24.7705, -937.5110, 31.3600},
    {98.4500, -881.9203, 22.6724},
    {234.4066, -874.7996, 24.0958},
    {367.2009, -863.7084, 25.6730},
    {501.5560, -901.8536, 26.5985},
    {636.3820, -901.7922, 16.7997},
    {772.7268, -902.6807, 9.2777},
    {907.3453, -901.6842, 9.3592},
    {1046.7546, -917.4664, 9.2037},
    {1176.6589, -871.0599, 10.1510},
    {1298.2781, -898.2351, 9.5785},
    {1443.8960, -900.1166, 10.6678},
    {1572.9941, -902.4154, 10.3947},
    {1706.6113, -919.6345, 11.0273},
    {-1900.5825, -769.2247, 77.1263},
    {-1773.7205, -767.3703, 73.9293},
    {-1634.3814, -799.2423, 65.6612},
    {-1503.6033, -769.4362, 57.6324},
    {-1376.6169, -766.5946, 41.0338},
    {-1234.7397, -774.1456, 34.9450},
    {-1162.0738, -831.5206, 32.9733},
    {-939.4756, -769.0785, 35.8210},
    {-832.7345, -800.2483, 34.3401},
    {-766.4245, -803.3390, 28.4612},
    {251.4017, -818.5262, 16.0447},
    {368.0694, -766.9684, 21.9822},
    {489.7526, -773.5195, 23.8628},
    {656.9539, -796.3971, 13.6310},
    {771.4336, -790.7369, 10.4187},
    {905.9271, -769.8312, 7.7774},
    {1040.3562, -746.8549, 8.3297},
    {1165.3140, -736.1104, 10.1430},
    {1283.9929, -720.3068, 11.7136},
    {1465.3081, -769.6423, 9.1837},
    {1506.8496, -815.0561, 2.9873},
    {-1848.4836, -698.3047, 70.9060},
    {-1787.3042, -629.5826, 71.8625},
    {-1373.2136, -634.9597, 39.2304},
    {-1097.8613, -661.1345, 34.1381},
    {-1001.5637, -664.6807, 34.3833},
    {-815.2321, -592.8063, 22.6582},
    {-709.4897, -619.2883, 21.1804},
    {-572.7544, -619.7457, 19.4333},
    {398.9086, -656.2083, 16.6534},
    {463.0668, -631.8078, 15.7093},
    {670.1135, -572.5410, 12.6239},
    {775.1878, -611.6349, 8.6079},
    {910.4611, -653.2986, 9.1518},
    {1034.7957, -648.2378, 9.1860},
    {1170.4690, -640.0743, 11.1766},
    {1272.6184, -672.9991, 12.5820},
    {1424.3672, -636.3136, 6.2631},
    {-1727.2097, -549.1193, 70.3508},
    {-1652.5901, -489.7203, 63.0490},
    {-1361.1775, -499.7788, 39.0972},
    {-1243.8130, -490.1976, 35.7615},
    {-1113.5083, -459.7634, 35.1711},
    {-938.0068, -449.6155, 33.0117},
    {-873.3116, -519.2108, 29.4817},
    {-672.2292, -495.2014, 22.5032},
    {-567.0912, -514.3430, 18.7589},
    {-493.1492, -531.4547, 14.4133},
    {538.0208, -545.1923, 14.4926},
    {640.1544, -544.5754, 15.2516},
    {758.4377, -550.7835, 6.6550},
    {1352.2034, -506.8404, 12.4471},
    {1441.4592, -498.5420, 9.9870},
    {1509.9275, -457.4931, 8.2650},
    {-1595.5762, -420.2693, 58.9943},
    {-1500.4504, -390.2483, 46.3343},
    {-1402.1106, -383.6675, 39.2921},
    {-1204.9973, -372.3051, 38.2334},
    {-1103.0342, -366.3823, 36.1266},
    {-968.8948, -374.9311, 35.0936},
    {-838.1694, -394.8705, 30.9221},
    {-730.9707, -415.5160, 23.6759},
    {1329.0305, -400.1895, 11.9629},
    {1425.5132, -399.0246, 10.0485},
    {-1566.0825, -1470.5096, 58.1668},
    {-1566.0741, -1522.5763, 58.1668},
    {-1566.0741, -1573.2949, 58.1668},
    {-1530.9028, -1607.4691, 58.1668},
    {-1519.4896, -1494.4994, 58.1668},
    {-1460.7905, -1615.2133, 58.1668},
    {-1467.3980, -1551.4512, 61.4134},
    {-1415.1276, -1508.3275, 60.7933},
    {-1393.4436, -1558.1916, 56.5711},
    {-1395.2895, -1603.8160, 58.1668},
    {-1349.5879, -1516.1057, 56.5711},
    {-1343.3160, -1613.8384, 56.5711},
    {-1303.2002, -1665.6277, 56.5711},
    {-1217.3754, -1684.5272, 59.8762},
    {-1170.9398, -1712.2805, 59.7686},
    {-1100.5856, -1714.1249, 56.5711},
    {-1121.0731, -1764.2249, 58.1673},
    {-1057.8567, -1813.2996, 58.1673},
    {-983.3637, -1837.9551, 61.4376},
    {-912.2687, -1807.8711, 58.1669},
    {-850.0450, -1756.1333, 56.5711},
    {-800.6589, -1756.1333, 56.5711},
    {-834.9678, -1820.7125, 58.1671},
    {-784.0358, -1865.6561, 56.5711},
    {-784.0358, -1924.3862, 56.5711},
    {-834.9678, -1906.2922, 58.0535},
    {-935.0592, -1917.1669, 59.3019},
    {-912.7334, -1971.7304, 56.5711},
    {-912.7334, -2011.2363, 56.5711},
    {-14.1047, 238.3005, 4207.2344},
    {-14.1047, 238.3000, 4207.2300},
    {201.2472, 182.3603, 4200.4385},
    {201.2470, 182.3600, 4200.4400},
    {-80.0671, 224.4312, 4202.0000},
    {-80.0671, 224.4310, 4202.0000},
    {14.4134, 210.4727, 4202.9155},
    {14.4134, 210.4730, 4202.9200},
    {135.8605, 207.5278, 4204.5884},
    {135.8610, 207.5280, 4204.5900},
    {13.3491, 298.0360, 4202.0649},
    {13.3491, 298.0360, 4202.0600},
    {124.8333, 299.4632, 4199.6919},
    {124.8330, 299.4630, 4199.6900},
    {-37.1411, 45.7834, 4201.0205},
    {-37.1411, 45.7834, 4201.0200},
    {65.8846, 51.7446, 4202.7197},
    {65.8846, 51.7446, 4202.7200},
    {178.9512, 59.0793, 4202.9053},
    {178.9510, 59.0793, 4202.9100},
    {108.1804, 120.7437, 4199.4219},
    {108.1800, 120.7440, 4199.4200},
    {197.0809, 175.6903, 4201.5391},
    {197.0810, 175.6900, 4201.5400},
    {-86.0270, 182.2929, 4200.3809},
    {-86.0270, 182.2930, 4200.3800},
    {-75.2841, 222.6918, 4200.3198},
    {-75.2841, 222.6920, 4200.3200},
    {-97.1724, 217.7538, 4200.0532},
    {-97.1724, 217.7540, 4200.0500},
    {-58.3889, 249.5206, 4199.6973},
    {-58.3889, 249.5210, 4199.7000},
    {-38.6122, 293.0419, 4200.8477},
    {-38.6122, 293.0420, 4200.8500},
    {93.1829, 290.5957, 4201.0674},
    {93.1829, 290.5960, 4201.0700},
    {62.3488, 315.0840, 4200.0234},
    {62.3488, 315.0840, 4200.0200},
    {32.2049, 303.5684, 4199.6904},
    {32.2049, 303.5680, 4199.6900},
    {11.5032, 282.7358, 4200.0010},
    {11.5032, 282.7360, 4200.0000},
    {77.6116, 238.3682, 4199.8125},
    {77.6116, 238.3680, 4199.8100},
    {34.1829, 237.8760, 4201.0283},
    {34.1829, 237.8760, 4201.0300},
    {-9.4715, 239.1909, 4199.4131},
    {-9.4715, 239.1910, 4199.4100},
    {-40.3865, 193.2413, 4199.7871},
    {-40.3865, 193.2410, 4199.7900},
    {-9.3777, 196.1470, 4201.0537},
    {-9.3777, 196.1470, 4201.0500},
    {27.3440, 194.7617, 4200.8740},
    {27.3440, 194.7620, 4200.8700},
    {60.3089, 189.6118, 4200.9600},
    {60.3089, 189.6120, 4200.9600},
    {171.0447, 191.6602, 4201.0508},
    {171.0450, 191.6600, 4201.0500},
    {109.8450, 188.9238, 4201.0264},
    {109.8450, 188.9240, 4201.0300},
    {147.4104, 156.6256, 4200.8081},
    {147.4100, 156.6260, 4200.8100},
    {115.7517, 152.0395, 4200.7935},
    {115.7520, 152.0400, 4200.7900},
    {179.2532, 148.3447, 4199.8423},
    {179.2530, 148.3450, 4199.8400},
    {65.0403, 152.0254, 4199.7783},
    {65.0403, 152.0250, 4199.7800},
    {6.7394, 158.1544, 4200.7070},
    {6.7394, 158.1540, 4200.7100},
    {-29.8660, 158.1553, 4200.7070},
    {-29.8660, 158.1550, 4200.7100},
    {-44.9081, 89.6835, 4200.0806},
    {-44.9081, 89.6835, 4200.0800},
    {4.3343, 76.0444, 4200.7070},
    {4.3343, 76.0444, 4200.7100},
    {41.9435, 88.0386, 4200.7070},
    {41.9435, 88.0386, 4200.7100},
    {134.0593, 94.7549, 4200.2656},
    {134.0590, 94.7549, 4200.2700},
    {-40.5876, 21.9205, 4199.8672},
    {-40.5876, 21.9205, 4199.8700},
    {91.0296, 20.7095, 4200.6055},
    {91.0296, 20.7095, 4200.6100},
    {18.6140, 16.3154, 4201.1065},
    {18.6140, 16.3154, 4201.1100},
    {167.8138, 25.4371, 4201.0547},
    {167.8140, 25.4371, 4201.0500},
    {137.5535, 237.8218, 4207.0361},
    {137.5530, 237.8220, 4207.0400},
    {-88.8465, 207.3931, 4200.2227},
    {-88.8465, 207.3930, 4200.2200},
    {77.5716, 238.4267, 4203.4356},
    {77.5715, 238.4270, 4203.4400},
    {16.7092, 176.1074, 4202.4346},
    {16.7092, 176.1070, 4202.4300},
    {-25.7771, 198.4966, 4202.9453},
    {-25.7771, 198.4970, 4202.9500},
    {-38.2527, 281.4882, 4203.0767},
    {-38.2527, 281.4880, 4203.0800},
    {40.9158, 216.1426, 4202.8579},
    {40.9158, 216.1430, 4202.8600},
    {47.4139, 281.0620, 4202.6201},
    {47.4139, 281.0620, 4202.6200},
    {169.5481, 175.7686, 4203.3110},
    {169.5480, 175.7690, 4203.3100},
    {131.2337, 172.9141, 4202.8672},
    {131.2340, 172.9140, 4202.8700},
    {160.9074, 101.3960, 4202.1514},
    {160.9070, 101.3960, 4202.1500},
    {173.5376, 27.2133, 4203.0376},
    {173.5380, 27.2133, 4203.0400},
    {-44.2156, 89.9707, 4204.3174},
    {-44.2156, 89.9707, 4204.3200},
    {132.2088, 93.9810, 4208.1299},
    {132.2090, 93.9810, 4208.1300},
    {99.7815, 37.3139, 4204.8086},
    {99.7815, 37.3139, 4204.8100},
    {87.9079, 17.1953, 4203.4106},
    {87.9079, 17.1953, 4203.4100},
    {28.7425, 16.4541, 4202.9326},
    {28.7425, 16.4541, 4202.9300},
    {-36.3240, 26.2240, 4202.6748},
    {-36.3240, 26.2240, 4202.6700},
    {35.6770, 105.5786, 4209.3491},
    {35.6770, 105.5790, 4209.3500},
    {26.4314, 77.2392, 4202.9805},
    {26.4314, 77.2392, 4202.9800},
    {-39.1949, 243.8202, 4198.8726},
    {-39.1949, 243.8200, 4198.8700},
    {29.3372, 170.4493, 4203.2529},
    {29.3372, 170.4490, 4203.2500},
    {-19.9113, 208.1406, 4199.3037},
    {-19.9113, 208.1410, 4199.3000},
    {31.8976, 277.8378, 4199.7060},
    {31.8976, 277.8380, 4199.7100},
    {159.3063, 180.4160, 4200.8101},
    {159.3060, 180.4160, 4200.8100},
    {54.4603, 10.8367, 4199.2983},
    {54.4603, 10.8367, 4199.3000},
    {46.5246, 72.8594, 4203.2627},
    {46.5246, 72.8594, 4203.2600},
    {165.7870, 91.3707, 4199.3047},
    {165.7870, 91.3707, 4199.3000},
    {30.2789, 95.0567, 4208.7842},
    {30.2789, 95.0567, 4208.7800},
    {110.2713, 93.0961, 4209.6856},
    {110.2710, 93.0961, 4209.6900},
    {15.4424, 176.3955, 4202.3945},
    {15.4424, 176.3960, 4202.3900},
    {-9.3598, 238.7748, 4201.3184},
    {-9.3598, 238.7750, 4201.3200},
    {6.7000, 271.3568, 4202.4560},
    {6.7000, 271.3570, 4202.4600},
    {139.4204, 175.8414, 4202.4028},
    {139.4200, 175.8410, 4202.4000},
    {132.4628, 148.4548, 4202.4697},
    {132.4630, 148.4550, 4202.4700},
    {132.9099, 25.7361, 4204.6851},
    {132.9100, 25.7361, 4204.6900},
    {146.2052, 248.5207, 4209.6318},
    {146.2050, 248.5210, 4209.6300},
    {-36.4620, 112.8392, 4203.6123},
    {-36.4619, 112.8390, 4203.6100},
    {122.2141, 262.2051, 4203.8130},
    {122.2140, 262.2050, 4203.8100},
    {-47.8959, 164.9545, 4198.9834},
    {-47.8959, 164.9540, 4198.9800},
    {13.6737, 20.7825, 4202.5019},
    {13.6737, 20.7825, 4202.5000},
    {-12.9139, 240.5367, 4201.6846},
    {-12.9139, 240.5370, 4201.6800},
    {149.0888, 64.8785, 4201.7207},
    {149.0890, 64.8785, 4201.7200},
    {-17.1088, 63.3631, 4201.7227},
    {-17.1088, 63.3631, 4201.7200},
    {140.3373, 248.8742, 4201.7207},
    {140.3370, 248.8740, 4201.7200},
    {-18.3962, 237.2072, 4205.5801},
    {-18.3962, 237.2070, 4205.5800},
    {234.3187, 174.4171, 4199.5522},
    {234.3190, 174.4170, 4199.5500},
    {164.8851, 213.3357, 4206.9121},
    {164.8850, 213.3360, 4206.9100},
    {159.6744, 61.9912, 4213.1050},
    {159.6740, 61.9912, 4213.1000},
    {5.1903, 73.6998, 4208.4600},
    {5.1903, 73.6998, 4208.4600},
    {145.7275, 74.2798, 4209.9258},
    {145.7270, 74.2798, 4209.9300},
    {-6.0196, 73.3380, 4204.2461},
    {-6.0196, 73.3380, 4204.2500},
    {153.6156, 220.5779, 4205.4883},
    {153.6160, 220.5780, 4205.4900},
    {125.6790, 170.9070, 4199.0644},
    {125.6790, 170.9070, 4199.0600},
    {110.2689, 48.1735, 4198.9829},
    {110.2690, 48.1735, 4198.9800},
    {-25.5587, 59.8794, 4198.7510},
    {-25.5587, 59.8794, 4198.7500},
    {158.3941, 62.1866, 4197.4199},
    {158.3940, 62.1866, 4197.4200},
    {149.3852, 245.8814, 4199.1856},
    {149.3850, 245.8810, 4199.1900},
    {-38.0228, 39.7178, 4167.9033},
    {-38.0228, 39.7178, 4167.9000},
    {167.3544, 73.6417, 4167.9033},
    {167.3540, 73.6417, 4167.9000},
    {-38.0227, 245.9737, 4167.9033},
    {-38.0227, 245.9740, 4167.9000},
    {167.3545, 279.8977, 4167.9033},
    {167.3540, 279.8980, 4167.9000},
    {154.3485, 250.8738, 4302.2051},
    {154.3480, 250.8740, 4302.2100},
    {-25.0167, 84.5552, 4302.2051},
    {-25.0167, 84.5552, 4302.2100},
    {154.3484, 84.5551, 4302.2051},
    {154.3480, 84.5551, 4302.2100},
    {-25.0167, 250.8738, 4302.2051},
    {-25.0167, 250.8740, 4302.2100},
    {-95.0142, -42.4025, 4340.9146},
    {-95.0142, -42.4025, 4340.9100},
    {64.6657, -76.6991, 4340.9146},
    {64.6657, -76.6991, 4340.9100},
    {224.3458, -42.4027, 4340.9146},
    {224.3460, -42.4026, 4340.9100},
    {-112.4270, 52.2139, 4356.0742},
    {-112.4270, 52.2139, 4356.0700},
    {64.6658, 72.9657, 4413.0557},
    {64.6658, 72.9657, 4413.0600},
    {241.7587, 86.5103, 4356.0742},
    {241.7590, 86.5103, 4356.0700},
    {-112.4270, 233.1050, 4356.0742},
    {-112.4270, 233.1050, 4356.0700},
    {64.6659, 246.6498, 4413.0557},
    {64.6659, 246.6500, 4413.0600},
    {241.7588, 267.4015, 4356.0742},
    {241.7590, 267.4010, 4356.0700},
    {-95.0141, 362.0180, 4340.9146},
    {-95.0141, 362.0180, 4340.9100},
    {64.6660, 396.3146, 4340.9146},
    {64.6660, 396.3150, 4340.9100},
    {224.3460, 362.0179, 4340.9146},
    {224.3460, 362.0180, 4340.9100},
    {224.3460, 362.0179, 4207.1611},
    {224.3460, 362.0180, 4207.1600},
    {64.6660, 396.3146, 4207.1611},
    {64.6660, 396.3150, 4207.1600},
    {-95.0141, 362.0180, 4207.1611},
    {-95.0141, 362.0180, 4207.1600},
    {270.5371, 275.1758, 4207.1611},
    {270.5370, 275.1760, 4207.1600},
    {-141.2053, 233.1050, 4207.1611},
    {-141.2050, 233.1050, 4207.1600},
    {270.5369, 86.5103, 4207.1611},
    {270.5370, 86.5103, 4207.1600},
    {-141.2053, 44.4395, 4207.1611},
    {-141.2050, 44.4395, 4207.1600},
    {224.3458, -42.4027, 4207.1611},
    {224.3460, -42.4026, 4207.1600},
    {64.6657, -76.6991, 4207.1611},
    {64.6657, -76.6991, 4207.1600},
    {-95.0142, -42.4025, 4207.1611},
    {-95.0142, -42.4025, 4207.1600},
    {-1800.0000, 1800.0000, 1800.0000},
    {-1800.0000, 1800.0000, 1800.0000},
    {-1800.0000, 1800.0000, 1800.0000},
    {-1800.0000, 1800.0000, 1800.0000},
    {-1800.0000, 1800.0000, 1800.0000},
    {-1800.0000, 1800.0000, 1800.0000},
    {-1800.0000, 1800.0000, 1800.0000},
    {-1800.0000, 1800.0000, 1800.0000},
    {-1800.0000, 1800.0000, 1800.0000},
    {-1800.0000, 1800.0000, 1800.0000},
    {-1800.0000, 1800.0000, 1800.0000},
    {-1800.0000, 1800.0000, 1800.0000},
    {-1800.0000, 1800.0000, 1800.0000},
    {-1800.0000, 1800.0000, 1800.0000},
    {-1800.0000, 1800.0000, 1800.0000},
    {-1800.0000, 1800.0000, 1800.0000},
    {-1800.0000, 1800.0000, 1800.0000},
    {-1800.0000, 1800.0000, 1800.0000},
    {-1800.0000, 1800.0000, 1800.0000},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {-1028.0000, -2516.0000, 36.0970},
    {869.0300, -1135.0300, 26.1672},
    {810.4000, -1115.7000, -5.1000},
    {876.2000, -1215.9000, -5.1000},
    {810.4000, -1215.9000, -5.1000},
    {876.2000, -1134.1000, -5.1000},
    {819.7700, -1098.8800, 4.0746},
    {872.9800, -1029.8100, 1.6205},
    {828.0700, -1168.1400, 2.1160},
    {819.7200, -1215.8700, 4.6754},
    {869.0344, -1135.0337, 26.1672},
    {869.0344, -1154.1116, 16.0600},
    {819.7673, -1098.8765, 4.0746},
    {872.9818, -1029.8065, 1.6205},
    {828.0723, -1168.1444, 2.1160},
    {819.7178, -1215.8686, 4.6754},
    {775.0247, -1141.5746, 2.1185},
    {775.6363, -1123.7633, 2.2407},
    {775.3352, -1105.5881, 2.3759},
    {775.4819, -1156.4385, 2.3507},
    {904.9655, -1244.3933, 2.6135},
    {903.7380, -1186.9014, 2.6134},
    {849.0190, -1187.8522, 2.6134},
    {848.9117, -1243.7423, 2.6135},
    {820.7979, -1239.7031, 2.3508},
    {820.7185, -1226.9579, 2.3508},
    {799.7989, -1226.4309, 2.3508},
    {799.6480, -1141.9004, 2.3507},
    {823.1791, -1117.0704, 2.3506},
    {820.8779, -1214.9375, 2.3508},
    {799.8507, -1156.3785, 2.3507},
    {823.6278, -1156.6824, 2.3507},
    {823.3771, -1142.1770, 2.3507},
    {823.5196, -1129.4103, 2.3506},
    {823.5438, -1105.5874, 2.3506},
    {799.8407, -1117.2280, 2.3506},
    {799.8014, -1129.3768, 2.3506},
    {799.7958, -1105.6790, 2.3506},
    {820.9056, -1202.2617, 2.3508},
    {799.7200, -1189.9745, 2.3507},
    {799.8695, -1201.7471, 2.3508},
    {799.8018, -1213.9391, 2.3508},
    {799.8106, -1239.7618, 2.2895},
    {882.3259, -1108.1508, 2.2289},
    {864.9900, -1108.2642, 2.3511},
    {848.8031, -1108.6074, 2.2650},
    {890.7483, -1111.1450, 2.3511},
    {876.3643, -1110.3502, 2.3511},
    {855.9408, -1111.3159, 2.2934},
    {776.7640, -1067.9585, 2.1488},
    {796.8477, -1060.6731, 2.1759},
    {775.9766, -1250.3193, 2.1352},
    {801.7400, -1059.2644, 2.0510},
    {822.5239, -1050.2123, 2.0510},
    {910.0513, -1126.0488, 2.2864},
    {910.0513, -1137.6826, 2.2864},
    {910.0513, -1149.3164, 2.2864},
    {909.1831, -1085.8447, 2.1442},
    {845.7205, -1056.8738, 2.1442},
    {844.8033, -1086.7288, 2.1442},
    {884.7828, -1086.7288, 2.1442},
    {744.7889, -1200.8669, 5.8745},
    {833.0862, -1200.0432, 2.1848},
    {751.1714, -1072.6440, 3.6061},
    {834.4905, -1080.4338, 4.1140},
    {920.0181, -1184.0862, 3.6946},
    {777.4542, -1062.2939, 3.4456},
    {845.2000, -1160.5000, -5.1000},
    {851.2000, -1171.8000, -5.1000},
    {810.5000, -1170.5000, -5.1000},
    {876.2000, -1215.6000, -5.1000},
    {876.0000, -1216.0000, -5.1000},
    {850.4000, -1173.8000, -5.1000},
    {851.4000, -1157.5000, -5.1000},
    {851.1000, -1171.8000, -5.1000},
    {856.6000, -1169.3000, -5.1000},
    {810.4000, -1116.1000, -5.1000},
    {876.2000, -1215.9000, -5.1000},
    {810.4000, -1215.9000, -5.1000},
    {851.4000, -1157.5000, -5.1000},
    {812.0000, -1088.0000, -5.1000},
    {876.0000, -1215.2000, -5.1000},
    {859.0000, -1244.0000, 5.5240},
    {893.0000, -1244.0000, 5.5240},
    {869.0000, -1163.2000, -5.1000},
    {869.0000, -1164.4000, -5.1000},
    {877.3000, -1134.8000, -5.1000},
    {869.0000, -1144.5000, -5.1000},
    {869.6000, -1136.8000, -5.1000},
    {876.2000, -1134.1000, -5.1000},
    {877.3000, -1134.8000, -5.1000},
    {877.3000, -1134.2000, -5.1000},
    {876.2000, -1134.1000, -5.1000},
    {869.0000, -1137.9000, -5.1000},
    {849.0000, -1164.3000, 2.7440},
    {889.0000, -1164.3000, 2.7440},
    {843.1500, -1151.3500, 0.0000},
    {777.1648, -1254.2750, 1.4558},
    {793.7194, -1254.2750, 1.6359},
    {826.9130, -1253.9000, 1.9981},
    {843.4676, -1253.9000, 2.0267},
    {913.6500, -1182.6094, 1.9014},
    {913.6500, -1166.0227, 1.8894},
    {844.4626, -1048.6500, 1.6728},
    {823.9281, -1048.6500, 1.6929},
    {772.4250, -1166.0227, 1.4870},
    {772.4250, -1182.6094, 1.4532},
    {-1700.0000, 2000.0000, 1800.0000},
    {-1700.0000, 2000.0000, 1800.0000},
    {-1700.0000, 2000.0000, 1800.0000},
    {-1550.0000, 2000.0000, 1800.0000},
    {-1550.0000, 2000.0000, 1800.0000},
    {-1550.0000, 2000.0000, 1800.0000},
    {-1400.0000, 2000.0000, 1800.0000},
    {-1400.0000, 2000.0000, 1800.0000},
    {-1400.0000, 2000.0000, 1800.0000},
    {-1250.0000, 2000.0000, 1800.0000},
    {-1250.0000, 2000.0000, 1800.0000},
    {-1250.0000, 2000.0000, 1800.0000},
    {-1250.0000, 2000.0000, 1800.0000},
    {-1250.0000, 2000.0000, 1800.0000},
    {-1250.0000, 2000.0000, 1800.0000},
    {-1250.0000, 2000.0000, 1800.0000},
    {-1700.0000, 2150.0000, 1800.0000},
    {-1700.0000, 2150.0000, 1800.0000},
    {-1550.0000, 2150.0000, 1800.0000},
    {-1550.0000, 2150.0000, 1800.0000},
    {-1400.0000, 2150.0000, 1800.0000},
    {-1400.0000, 2150.0000, 1800.0000},
    {-1400.0000, 2150.0000, 1800.0000},
    {-1250.0000, 2150.0000, 1800.0000},
    {-1250.0000, 2150.0000, 1800.0000},
    {-1250.0000, 2150.0000, 1800.0000},
    {-1250.0000, 2150.0000, 1800.0000},
    {987.0000, 25.0000, 265.0000},
    {987.0000, 25.0000, 265.0000},
    {987.0000, 25.0000, 265.0000},
    {-910.8620, -2820.8410, 1.5000},
    {-879.6470, -2875.1250, 1.5000},
    {-935.4770, -2778.0330, 1.5000},
    {-960.8990, -2739.0620, 31.6500},
    {-962.0520, -2725.6110, 31.6500},
    {-939.6200, -2729.7100, 31.6000},
    {-935.4770, -2778.0330, 1.5000},
    {-108.0000, -1774.0000, 102.2630},
    {-108.0000, -1774.0000, 102.2630},
    {-108.0000, -1774.0000, 102.2630},
    {-108.0000, -1774.0000, 102.2630},
    {-108.0000, -1774.0000, 102.2630},
    {-108.0000, -1774.0000, 102.2630},
    {-108.0000, -1774.0000, 102.2630},
    {-108.0000, -1774.0000, 102.2630},
    {-108.0000, -1774.0000, 102.2630},
    {987.0000, 25.0000, 265.0000},
    {-1550.0000, -1250.0000, 53.3330},
    {-1450.0000, -1450.0000, 53.3390},
    {-250.0000, -1150.0000, 28.4660},
    {-250.0000, -1050.0000, 28.5050},
    {250.0000, -950.0000, 22.7770},
    {450.0000, -2050.0000, 2.1820},
    {550.0000, -1750.0000, 1.0020},
    {550.0000, -1650.0000, 1.2280},
    {550.0000, -1550.0000, 1.1690},
    {550.0000, -1450.0000, 1.1460},
    {550.0000, -1350.0000, 1.5270},
    {650.0000, -2050.0000, 1.2220},
    {650.0000, -1950.0000, 1.0700},
    {650.0000, -1750.0000, 0.8440},
    {650.0000, -1650.0000, 0.8290},
    {650.0000, -1550.0000, 1.0340},
    {650.0000, -1450.0000, 0.8470},
    {650.0000, -1350.0000, 0.8630},
    {650.0000, -1250.0000, 1.1530},
    {750.0000, -1750.0000, 1.5020},
    {750.0000, -1650.0000, 1.4520},
    {750.0000, -1550.0000, 1.5410},
    {750.0000, -1450.0000, 1.3570},
    {750.0000, -1350.0000, 1.7930},
    {850.0000, -1850.0000, 1.5310},
    {850.0000, -1750.0000, 1.4140},
    {850.0000, -1650.0000, 1.1150},
    {850.0000, -1550.0000, 1.1440},
    {850.0000, -1450.0000, 1.0890},
    {850.0000, -1350.0000, 1.0280},
    {950.0000, -1850.0000, 1.2150},
    {950.0000, -1750.0000, 1.0120},
    {950.0000, -1550.0000, 0.6780},
    {950.0000, -1450.0000, 0.7520},
    {1050.0000, -1850.0000, 0.8630},
    {1050.0000, -1550.0000, 0.5380},
    {1050.0000, -1450.0000, 0.7920},
    {1150.0000, -1550.0000, 0.5240},
    {868.0000, -1063.0000, 2.2300},
    {882.0000, -1063.0000, 2.2320},
    {848.0000, -1196.0000, 2.1970},
    {853.0000, -1193.0000, 2.2270},
    {1133.0000, 440.0000, 49.2060},
    {1122.0000, 361.0000, 27.5770},
    {2.0000, -1710.0000, 103.3070},
    {-14.0000, -1694.0000, 102.9320},
    {-14.0000, -1725.0000, 101.9020},
    {1038.0000, -58.0000, 87.5260},
    {1030.0000, -34.0000, 86.7520},
    {1030.0000, -34.0000, 102.7560},
    {982.0000, -50.0000, 83.9620},
    {12.0000, -1700.0000, 103.4530},
    {8.0000, -1696.0000, 103.2870},
    {16.0000, -1696.0000, 103.2740},
    {12.0000, -1706.0000, 103.7160},
    {67.0000, -1717.0000, 112.1790},
    {1005.0000, 40.0000, 294.5340},
    {-136.6000, -1785.7000, 102.2930},
    {-149.0000, -1778.0000, 103.2320},
    {-138.0000, -1777.0000, 103.2320},
    {-143.0000, -1789.0000, 102.4820},
    {-114.0000, -1834.0000, 102.2630},
    {-122.0000, -1828.0000, 102.2630},
    {-70.0000, -1800.0000, 102.5520},
    {-160.5000, -1810.5000, 102.5630},
    {-149.1000, -1818.3000, 102.2630},
    {-108.0000, -1774.0000, 109.7260},
    {-120.0000, -1760.0000, 126.2630},
    {-108.0000, -1790.0000, 102.2930},
    {-100.0000, -1800.0000, 102.2630},
    {-125.0000, -1799.0000, 102.4820},
    {-20.0000, -1712.0000, 101.7970},
    {1020.0000, -60.0000, 85.1210},
    {875.0000, -1063.0000, 2.2360},
    {875.0000, -1063.0000, 2.2360},
    {853.0000, -1060.0000, 2.2010},
    {853.0000, -1060.0000, 2.2010},
    {898.0000, -1060.0000, 2.2160},
    {898.0000, -1060.0000, 2.2160},
    {853.0000, -1200.0000, 2.1970},
    {853.0000, -1200.0000, 2.1970},
    {900.0000, -1200.0000, 2.1970},
    {900.0000, -1200.0000, 2.1970},
    {852.0000, -1085.0000, 2.2090},
    {852.0000, -1085.0000, 2.2090},
    {902.0000, -1086.0000, 2.2300},
    {902.0000, -1086.0000, 2.2300},
    {828.0000, -1070.0000, 2.1970},
    {828.0000, -1070.0000, 2.1970},
    {827.0000, -1110.0000, 2.7440},
    {827.0000, -1110.0000, 2.7440},
    {827.0000, -1150.0000, 2.7440},
    {827.0000, -1150.0000, 2.7440},
    {842.0000, -1132.0000, 2.1970},
    {842.0000, -1132.0000, 2.1970},
    {827.0000, -1195.0000, 2.7440},
    {827.0000, -1195.0000, 2.7440},
    {827.0000, -1235.0000, 2.7440},
    {827.0000, -1235.0000, 2.7440},
    {842.0000, -1217.0000, 2.1970},
    {842.0000, -1217.0000, 2.1970},
    {-785.2500, 215.6400, 3.4790},
    {-785.2500, 215.6400, 3.4790},
    {-50.4600, 149.9800, 1.9360},
    {-50.4600, 149.9800, 1.9360},
    {-24.2200, 135.5700, 1.9340},
    {-24.2200, 135.5700, 1.9340},
    {511.1200, 231.1200, 13.3570},
    {511.1200, 231.1200, 13.3570},
    {1155.8900, 309.2700, 17.8230},
    {1155.8900, 309.2700, 17.8230},
    {1775.7000, 150.3700, 20.7560},
    {1775.7000, 150.3700, 20.7560},
    {551.9700, -1349.7500, 1.4790},
    {551.9700, -1349.7500, 1.4790},
    {-232.9900, -1288.4600, 30.0880},
    {-232.9900, -1288.4600, 30.0880},
    {-1084.6100, -2093.9100, 47.1190},
    {-1084.6100, -2093.9100, 47.1190},
    {-918.8600, -2620.5200, 31.6640},
    {-918.8600, -2620.5200, 31.6640},
    {-372.4600, -2075.5100, 31.8310},
    {-372.4600, -2075.5100, 31.8310},
    {584.3800, -1993.8000, 0.9500},
    {584.3800, -1993.8000, 0.9500},
    {870.7900, -1692.0300, 1.2300},
    {870.7900, -1692.0300, 1.2300},
    {878.4500, -1704.1600, 1.2250},
    {878.4500, -1704.1600, 1.2250},
    {859.9200, -1654.4400, 1.2330},
    {859.9200, -1654.4400, 1.2330},
    {859.4100, -1632.8200, 1.2470},
    {859.4100, -1632.8200, 1.2470},
    {888.1800, -1780.4000, 1.2480},
    {888.1800, -1780.4000, 1.2480},
    {934.3100, -1828.7200, 1.2350},
    {934.3100, -1828.7200, 1.2350},
    {917.5400, -1827.3100, 1.3120},
    {917.5400, -1827.3100, 1.3120},
    {918.3500, -1781.1900, 1.2440},
    {918.3500, -1781.1900, 1.2440},
    {938.7200, -1739.0100, 1.0540},
    {938.7200, -1739.0100, 1.0540},
    {925.0100, -1573.7800, 0.8400},
    {925.0100, -1573.7800, 0.8400},
    {1028.0000, -1510.5600, 0.6850},
    {1028.0000, -1510.5600, 0.6850},
    {902.3600, -1554.9200, 1.0650},
    {902.3600, -1554.9200, 1.0650},
    {897.9600, -1552.9100, 1.1080},
    {897.9600, -1552.9100, 1.1080},
    {935.6500, -1548.7800, 0.8390},
    {935.6500, -1548.7800, 0.8390},
    {920.1800, -1547.1300, 0.9460},
    {920.1800, -1547.1300, 0.9460},
    {908.5000, -1500.3200, 1.1210},
    {908.5000, -1500.3200, 1.1210},
    {971.9800, -1549.7100, 0.7010},
    {971.9800, -1549.7100, 0.7010},
    {954.8200, -1545.3800, 0.7590},
    {954.8200, -1545.3800, 0.7590},
    {952.8800, -1497.4900, 0.8540},
    {952.8800, -1497.4900, 0.8540},
    {984.6500, -1547.5900, 0.6740},
    {984.6500, -1547.5900, 0.6740},
    {992.6900, -1501.9800, 0.7450},
    {992.6900, -1501.9800, 0.7450},
    {988.6800, -1494.1800, 0.7690},
    {988.6800, -1494.1800, 0.7690},
    {945.5600, -1481.2200, 0.8900},
    {945.5600, -1481.2200, 0.8900},
    {896.8200, -1472.3100, 1.2050},
    {896.8200, -1472.3100, 1.2050},
    {898.5500, -1456.2800, 1.1510},
    {898.5500, -1456.2800, 1.1510},
    {905.1800, -1421.2600, 0.9890},
    {905.1800, -1421.2600, 0.9890},
    {-833.9700, -111.5200, 61.9470},
    {-833.9700, -111.5200, 61.9470},
    {-853.3200, 8.7600, 32.3030},
    {-853.3200, 8.7600, 32.3030},
    {-869.0900, 4.7200, 32.5130},
    {-869.0900, 4.7200, 32.5130},
    {-804.3100, 128.2400, 9.1020},
    {-804.3100, 128.2400, 9.1020},
    {-657.7000, 138.3700, 29.6370},
    {-657.7000, 138.3700, 29.6370},
    {118.1200, -362.3200, 0.4850},
    {118.1200, -362.3200, 0.4850},
    {166.1500, -362.3100, 0.2890},
    {166.1500, -362.3100, 0.2890},
    {84.3300, 71.6600, 0.3470},
    {84.3300, 71.6600, 0.3470},
    {1031.3500, -1493.5700, 0.7310},
    {1031.3500, -1493.5700, 0.7310},
    {-1100.7100, -2105.7600, 47.1210},
    {-1100.7100, -2105.7600, 47.1210},
    {-1325.2300, -2725.4000, 31.6760},
    {-1325.2300, -2725.4000, 31.6760},
    {890.3000, -1819.1000, 1.4590},
    {890.3000, -1819.1000, 1.4590},
    {916.9000, -1795.1000, 1.2770},
    {916.9000, -1795.1000, 1.2770},
    {-1018.1000, -2614.8000, 31.8510},
    {-1018.1000, -2614.8000, 31.8510},
    {-1153.6500, -1698.0700, 53.3340},
    {-1153.6500, -1698.0700, 53.3340},
    {171.2400, -203.9500, 0.5780},
    {171.2400, -203.9500, 0.5780},
    {1084.3900, -1520.6400, 0.5820},
    {1084.3900, -1520.6400, 0.5820},
    {-993.7600, -1809.6700, 53.3390},
    {-993.7600, -1809.6700, 53.3390},
    {787.7700, -1650.2600, 1.7510},
    {787.7700, -1650.2600, 1.7510},
    {606.0300, -1626.3700, 1.1400},
    {606.0300, -1626.3700, 1.1400},
    {-856.9000, -1858.8300, 53.3390},
    {-856.9000, -1858.8300, 53.3390},
    {-1456.1800, -1615.4400, 53.3390},
    {-1456.1800, -1615.4400, 53.3390},
    {1227.0600, 268.1200, 18.5550},
    {1227.0600, 268.1200, 18.5550},
    {813.0300, -1509.0300, 2.0360},
    {813.0300, -1509.0300, 2.0360},
    {872.6500, -1803.9600, 1.5320},
    {872.6500, -1803.9600, 1.5320},
    {703.7500, -1461.6200, 1.3750},
    {703.7500, -1461.6200, 1.3750},
    {-292.4600, -1289.9500, 30.0930},
    {-292.4600, -1289.9500, 30.0930},
    {-970.6000, -2604.8000, 31.8510},
    {-970.6000, -2604.8000, 31.8510},
    {-1570.5000, -1574.0900, 53.3380},
    {-1570.5000, -1574.0900, 53.3380},
    {716.6800, -1656.4900, 1.5390},
    {716.6800, -1656.4900, 1.5390},
    {195.1000, -238.3400, 0.5780},
    {195.1000, -238.3400, 0.5780},
    {-1248.4000, -1701.9900, 53.3340},
    {-1248.4000, -1701.9900, 53.3340},
    {-830.6300, -1903.6000, 53.3350},
    {-830.6300, -1903.6000, 53.3350},
    {-1565.2900, -1408.5500, 53.2640},
    {-1565.2900, -1408.5500, 53.2640},
    {1396.9800, 404.8300, 19.0200},
    {1396.9800, 404.8300, 19.0200},
    {298.4700, -56.9900, 0.8270},
    {298.4700, -56.9900, 0.8270},
    {1399.4500, 285.9400, 18.5550},
    {1399.4500, 285.9400, 18.5550},
    {-1544.6400, -1535.7200, 53.3380},
    {-1544.6400, -1535.7200, 53.3380},
    {-1122.2200, -1724.7100, 53.3340},
    {-1122.2200, -1724.7100, 53.3340},
    {-1059.0000, -2623.6000, 31.8510},
    {-1059.0000, -2623.6000, 31.8510},
    {-1183.0400, -2118.9500, 47.0740},
    {-1183.0400, -2118.9500, 47.0740},
    {262.5400, 1.6200, 1.4290},
    {262.5400, 1.6200, 1.4290},
    {626.0700, -1528.6800, 1.0710},
    {626.0700, -1528.6800, 1.0710},
    {755.9700, 377.1500, 21.1460},
    {755.9700, 377.1500, 21.1460},
    {1219.3000, 195.7800, 18.5550},
    {1219.3000, 195.7800, 18.5550},
    {-304.7800, -214.9700, 0.5540},
    {-304.7800, -214.9700, 0.5540},
    {882.5000, -1887.8600, 1.2970},
    {882.5000, -1887.8600, 1.2970},
    {1408.0000, 385.0000, 18.6270},
    {1408.0000, 385.0000, 18.6270},
    {-16.0000, -1726.0000, 101.9300},
    {-16.0000, -1726.0000, 101.9300},
    {-14.0000, -1702.0000, 102.0820},
    {-14.0000, -1702.0000, 102.0820},
    {-38.0000, -1702.0000, 101.1600},
    {-38.0000, -1702.0000, 101.1600},
    {1030.0000, -50.0000, 86.7970},
    {1030.0000, -50.0000, 86.7970},
    {895.0000, -26.0000, 62.8970},
    {895.0000, -26.0000, 62.8970},
    {972.0000, -56.0000, 78.1850},
    {972.0000, -56.0000, 78.1850},
    {122.0000, -1703.0000, 111.4090},
    {122.0000, -1703.0000, 111.4090},
    {114.0000, -1807.0000, 110.9880},
    {114.0000, -1807.0000, 110.9880},
    {-158.5000, -1809.4800, 102.2630},
    {-158.5000, -1809.4800, 102.2630},
    {-150.1400, -1818.3400, 102.2630},
    {-150.1400, -1818.3400, 102.2630},
    {-117.0000, -1836.0000, 102.2630},
    {-117.0000, -1836.0000, 102.2630},
    {-75.0000, -1799.0000, 101.9760},
    {-75.0000, -1799.0000, 101.9760},
    {-1949.3940, -1528.3080, 1795.0380},
    {-1949.3940, -1528.3080, 1795.0380},
    {-2050.0000, -1750.0000, 73.9030},
    {-2050.0000, -1350.0000, 71.9620},
    {-2050.0000, -1250.0000, 72.0030},
    {-1950.0000, -1750.0000, 72.8630},
    {-1950.0000, -1650.0000, 74.8270},
    {-1950.0000, -1550.0000, 76.3020},
    {-1950.0000, -1450.0000, 72.5410},
    {-1950.0000, -1350.0000, 71.7250},
    {-1950.0000, -1250.0000, 71.7250},
    {-1950.0000, -1150.0000, 71.9880},
    {-1850.0000, -1850.0000, 72.0570},
    {-1850.0000, -1750.0000, 71.9700},
    {-1850.0000, -1250.0000, 71.9110},
    {-1850.0000, -1150.0000, 71.7250},
    {-1750.0000, -2050.0000, 57.1850},
    {-1750.0000, -1950.0000, 63.5540},
    {-1750.0000, -1250.0000, 71.9110},
    {-1750.0000, -1150.0000, 71.8930},
    {-1650.0000, -2050.0000, 51.6570},
    {-1650.0000, -1250.0000, 71.7260},
    {-1650.0000, -1150.0000, 71.6920},
    {-1650.0000, -1050.0000, 71.6640},
    {-1650.0000, -850.0000, 71.6560},
    {-1550.0000, -2150.0000, 51.5270},
    {-1550.0000, -2050.0000, 51.5150},
    {-1550.0000, -1650.0000, 57.8570},
    {-1550.0000, -1350.0000, 57.7420},
    {-1550.0000, -1250.0000, 57.6050},
    {-1550.0000, -1150.0000, 56.9210},
    {-1550.0000, -1050.0000, 61.0770},
    {-1550.0000, -850.0000, 57.1960},
    {-1450.0000, -2150.0000, 51.4340},
    {-1450.0000, -2050.0000, 51.4460},
    {-1450.0000, -1650.0000, 57.8570},
    {-1450.0000, -1550.0000, 57.8570},
    {-1450.0000, -1450.0000, 57.8570},
    {-1450.0000, -1050.0000, 51.0420},
    {-1450.0000, -950.0000, 50.6460},
    {-1450.0000, -850.0000, 52.2950},
    {-1350.0000, -2650.0000, 36.1950},
    {-1350.0000, -2550.0000, 36.0180},
    {-1350.0000, -2150.0000, 51.4540},
    {-1350.0000, -2050.0000, 51.6380},
    {-1350.0000, -1650.0000, 57.8570},
    {-1350.0000, -1550.0000, 57.8570},
    {-1350.0000, -1050.0000, 46.7390},
    {-1350.0000, -950.0000, 39.5480},
    {-1350.0000, -850.0000, 39.0590},
    {-1350.0000, -750.0000, 38.4030},
    {-1350.0000, -650.0000, 39.4430},
    {-1350.0000, -550.0000, 39.2920},
    {-1350.0000, -450.0000, 39.3650},
    {-1250.0000, -2650.0000, 36.1940},
    {-1250.0000, -2550.0000, 36.3540},
    {-1250.0000, -2450.0000, 39.8240},
    {-1250.0000, -2150.0000, 51.4770},
    {-1250.0000, -2050.0000, 51.4340},
    {-1250.0000, -1650.0000, 57.8570},
    {-1250.0000, -950.0000, 34.6400},
    {-1150.0000, -2650.0000, 36.1940},
    {-1150.0000, -2550.0000, 36.3650},
    {-1150.0000, -2450.0000, 42.2070},
    {-1150.0000, -2350.0000, 43.6490},
    {-1150.0000, -2150.0000, 51.6380},
    {-1150.0000, -2050.0000, 51.6380},
    {-1150.0000, -1750.0000, 57.8570},
    {-1150.0000, -950.0000, 33.6930},
    {-1050.0000, -2650.0000, 36.1940},
    {-1050.0000, -2350.0000, 43.4300},
    {-1050.0000, -2250.0000, 45.1670},
    {-1050.0000, -2150.0000, 51.6440},
    {-1050.0000, -2050.0000, 51.4640},
    {-1050.0000, -1850.0000, 57.8570},
    {-1050.0000, -950.0000, 33.5650},
    {-1050.0000, -850.0000, 33.6870},
    {-950.0000, -2650.0000, 36.3270},
    {-950.0000, -2550.0000, 36.3700},
    {-950.0000, -2250.0000, 47.0960},
    {-950.0000, -2150.0000, 48.9460},
    {-950.0000, -2050.0000, 54.0400},
    {-950.0000, -1950.0000, 57.6050},
    {-950.0000, -1850.0000, 57.6050},
    {-950.0000, -850.0000, 33.5700},
    {-950.0000, -250.0000, 39.0560},
    {-950.0000, -150.0000, 57.4790},
    {-850.0000, -2650.0000, 36.1940},
    {-850.0000, -2550.0000, 36.3820},
    {-850.0000, -2150.0000, 46.7620},
    {-850.0000, -1950.0000, 57.8570},
    {-850.0000, -1850.0000, 57.8570},
    {-850.0000, -1750.0000, 57.6050},
    {-850.0000, -950.0000, 33.4220},
    {-850.0000, -850.0000, 33.5710},
    {-850.0000, -150.0000, 61.0760},
    {-850.0000, -50.0000, 48.6270},
    {-850.0000, 50.0000, 36.6380},
    {-750.0000, -2450.0000, 39.5790},
    {-750.0000, -2350.0000, 41.9030},
    {-750.0000, -2150.0000, 46.8210},
    {-750.0000, -1950.0000, 57.8570},
    {-750.0000, -1850.0000, 57.8570},
    {-750.0000, -1750.0000, 49.4870},
    {-750.0000, -750.0000, 33.6350},
    {-750.0000, -250.0000, 54.4290},
    {-750.0000, 50.0000, 36.7080},
    {-750.0000, 150.0000, 6.5250},
    {-750.0000, 250.0000, 5.6600},
    {-650.0000, -2350.0000, 41.7650},
    {-650.0000, -2150.0000, 42.2330},
    {-650.0000, -1850.0000, 43.8310},
    {-650.0000, -1750.0000, 42.0830},
    {-650.0000, -1650.0000, 45.7630},
    {-650.0000, -250.0000, 66.7570},
    {-650.0000, -50.0000, 74.7290},
    {-650.0000, 250.0000, 5.5990},
    {-550.0000, -2250.0000, 42.6990},
    {-550.0000, -2150.0000, 41.7330},
    {-550.0000, -2050.0000, 40.6460},
    {-550.0000, -1950.0000, 40.6460},
    {-550.0000, -1850.0000, 42.3240},
    {-550.0000, -1650.0000, 43.2370},
    {-550.0000, -1550.0000, 38.5490},
    {-550.0000, -250.0000, 57.1420},
    {-550.0000, 250.0000, 5.5990},
    {-450.0000, -2050.0000, 36.5630},
    {-450.0000, -1450.0000, 34.9610},
    {-450.0000, -1350.0000, 34.1090},
    {-450.0000, -1250.0000, 34.0670},
    {-450.0000, -450.0000, 16.3810},
    {-450.0000, 250.0000, 5.5990},
    {-350.0000, -2150.0000, 36.3490},
    {-350.0000, -2050.0000, 36.6350},
    {-350.0000, -1250.0000, 34.1190},
    {-350.0000, -350.0000, 6.2940},
    {-350.0000, -250.0000, 11.9610},
    {-350.0000, -150.0000, 4.9990},
    {-350.0000, 250.0000, 6.3010},
    {-250.0000, -2050.0000, 35.9680},
    {-250.0000, -1250.0000, 34.6140},
    {-250.0000, -1150.0000, 34.4630},
    {-250.0000, -1050.0000, 33.0200},
    {-250.0000, -350.0000, 4.9490},
    {-250.0000, -250.0000, 5.1050},
    {-250.0000, -150.0000, 6.6350},
    {-250.0000, -50.0000, 4.9490},
    {-250.0000, 50.0000, 4.9490},
    {-250.0000, 150.0000, 4.8810},
    {-250.0000, 250.0000, 7.7960},
    {-150.0000, -2150.0000, 35.2580},
    {-150.0000, -2050.0000, 35.6320},
    {-150.0000, -1250.0000, 34.5230},
    {-150.0000, -1150.0000, 34.4200},
    {-150.0000, -1050.0000, 33.2390},
    {-150.0000, -950.0000, 33.0100},
    {-150.0000, -350.0000, 4.9000},
    {-150.0000, -150.0000, 5.3970},
    {-150.0000, -50.0000, 6.6350},
    {-150.0000, 50.0000, 6.6350},
    {-150.0000, 150.0000, 7.4920},
    {-150.0000, 250.0000, 15.6160},
    {-50.0000, -2050.0000, 32.3980},
    {-50.0000, -1250.0000, 31.7220},
    {-50.0000, -1150.0000, 32.3310},
    {-50.0000, -1050.0000, 31.0080},
    {-50.0000, -950.0000, 28.2020},
    {-50.0000, -450.0000, 5.1800},
    {-50.0000, -150.0000, 6.6350},
    {-50.0000, -50.0000, 6.6350},
    {-50.0000, 50.0000, 6.6350},
    {-50.0000, 150.0000, 5.9490},
    {50.0000, -2050.0000, 28.8510},
    {50.0000, -1150.0000, 29.8960},
    {50.0000, -1050.0000, 27.2580},
    {50.0000, -950.0000, 27.2970},
    {50.0000, -350.0000, 5.1680},
    {50.0000, -250.0000, 5.0000},
    {50.0000, -150.0000, 4.1320},
    {50.0000, -50.0000, 4.1320},
    {50.0000, 50.0000, 5.9490},
    {50.0000, 150.0000, 6.5860},
    {150.0000, -2050.0000, 25.5630},
    {150.0000, -1250.0000, 26.2610},
    {150.0000, -950.0000, 27.2970},
    {150.0000, -50.0000, 4.8100},
    {150.0000, 50.0000, 5.5990},
    {250.0000, -2150.0000, 22.6970},
    {250.0000, -2050.0000, 19.0350},
    {250.0000, -1250.0000, 20.7360},
    {250.0000, -950.0000, 27.2970},
    {250.0000, -350.0000, 4.5640},
    {350.0000, -2050.0000, 13.3810},
    {350.0000, -1350.0000, 12.9760},
    {350.0000, -1250.0000, 16.5830},
    {350.0000, -950.0000, 27.2970},
    {350.0000, -350.0000, 4.5990},
    {350.0000, -150.0000, 10.5440},
    {350.0000, 50.0000, 6.5010},
    {450.0000, -2050.0000, 8.2490},
    {450.0000, -1950.0000, 6.9470},
    {450.0000, -1350.0000, 9.0920},
    {450.0000, -950.0000, 27.2960},
    {450.0000, -350.0000, 7.2240},
    {450.0000, -250.0000, 12.5870},
    {450.0000, -150.0000, 22.2640},
    {450.0000, 150.0000, 17.9090},
    {550.0000, -1850.0000, 6.1970},
    {550.0000, -950.0000, 23.9340},
    {550.0000, -250.0000, 19.1930},
    {550.0000, -150.0000, 39.9530},
    {550.0000, -50.0000, 47.5340},
    {550.0000, 50.0000, 36.3370},
    {550.0000, 250.0000, 19.7760},
    {650.0000, -1250.0000, 5.8050},
    {650.0000, -1150.0000, 6.0090},
    {650.0000, -950.0000, 7.9460},
    {650.0000, -150.0000, 16.2840},
    {650.0000, 250.0000, 23.9880},
    {650.0000, 350.0000, 24.3350},
    {750.0000, -1150.0000, 5.9870},
    {750.0000, -1050.0000, 6.0320},
    {750.0000, -950.0000, 5.9850},
    {750.0000, -850.0000, 5.9120},
    {750.0000, -750.0000, 5.8110},
    {750.0000, -150.0000, 23.8840},
    {750.0000, 250.0000, 45.4990},
    {750.0000, 350.0000, 24.8970},
    {850.0000, -950.0000, 6.4430},
    {850.0000, -750.0000, 5.5440},
    {850.0000, -150.0000, 28.8070},
    {850.0000, -50.0000, 30.4280},
    {850.0000, 350.0000, 24.3340},
    {950.0000, -950.0000, 6.1790},
    {950.0000, -750.0000, 4.9550},
    {950.0000, -50.0000, 21.8690},
    {950.0000, 450.0000, 24.0110},
    {1050.0000, -950.0000, 6.0710},
    {1050.0000, -750.0000, 5.6060},
    {1050.0000, 450.0000, 23.9060},
    {1050.0000, 550.0000, 23.6490},
    {1150.0000, -1050.0000, 8.3330},
    {1150.0000, -750.0000, 6.1350},
    {1150.0000, -50.0000, 24.1020},
    {1150.0000, 550.0000, 24.0350},
    {1250.0000, -1050.0000, 10.5740},
    {1250.0000, -750.0000, 8.3410},
    {1250.0000, -650.0000, 9.8180},
    {1250.0000, -150.0000, 33.6490},
    {1250.0000, -50.0000, 36.4210},
    {1250.0000, 150.0000, 29.0550},
    {1250.0000, 550.0000, 23.8370},
    {1350.0000, -50.0000, 39.8240},
    {1350.0000, 150.0000, 25.1560},
    {1350.0000, 450.0000, 23.2120},
    {1450.0000, -250.0000, 17.9630},
    {1450.0000, 50.0000, 32.7870},
    {1550.0000, -50.0000, 26.9710},
    {1550.0000, 150.0000, 30.4660},
    {1550.0000, 350.0000, 24.4090},
    {1650.0000, 150.0000, 30.6710},
    {1650.0000, 350.0000, 24.4850},
    {1750.0000, 50.0000, 31.9970},
    {1750.0000, 150.0000, 24.0060},
    {1750.0000, 250.0000, 22.4430},
    {1750.0000, 350.0000, 22.4730},
    {1850.0000, 250.0000, 23.2480},
    {750.0000, 250.0000, 43.5300},
    {950.0000, 450.0000, 22.0800},
    {1050.0000, 350.0000, 22.2200},
    {1050.0000, 450.0000, 48.0800},
    {1150.0000, 350.0000, 20.4600},
    {1250.0000, 150.0000, 21.2600},
    {1250.0000, 250.0000, 21.2600},
    {1250.0000, 350.0000, 30.4900},
    {1250.0000, 450.0000, 21.2200},
    {1350.0000, 150.0000, 21.2500},
    {1450.0000, 150.0000, 33.5400},
    {950.0000, -1750.0000, 4.7970},
    {950.0000, -1650.0000, 0.4250},
    {950.0000, -1350.0000, 0.9630},
    {950.0000, -1250.0000, 0.9000},
    {950.0000, -1150.0000, 2.2710},
    {950.0000, -1050.0000, 2.4310},
    {1050.0000, -1950.0000, 1.5610},
    {1050.0000, -1750.0000, 1.6770},
    {1050.0000, -1650.0000, 0.8520},
    {1050.0000, -1450.0000, 1.3550},
    {1050.0000, -1350.0000, 1.2130},
    {1050.0000, -1150.0000, 5.8110},
    {1050.0000, -1050.0000, 5.5190},
    {1150.0000, -1950.0000, 1.4980},
    {1150.0000, -1850.0000, 1.1470},
    {1150.0000, -1750.0000, 0.9860},
    {1150.0000, -1550.0000, 4.2890},
    {1150.0000, -1450.0000, 0.5360},
    {1150.0000, -1250.0000, 5.3260},
    {1150.0000, -1150.0000, 6.1880},
    {1150.0000, -1050.0000, 4.6430},
    {1150.0000, -950.0000, 1.2190},
    {1250.0000, -1350.0000, 5.3190},
    {1250.0000, -1250.0000, 5.3950},
    {1250.0000, -1150.0000, 5.5640},
    {1250.0000, -1050.0000, 5.7150},
    {1250.0000, -950.0000, 2.4330},
    {1350.0000, -1350.0000, 7.6330},
    {1350.0000, -1250.0000, 5.5380},
    {1350.0000, -1150.0000, 5.1730},
    {1350.0000, -1050.0000, 13.8840},
    {1350.0000, -950.0000, 1.7160},
    {1450.0000, -1250.0000, 9.0010},
    {1450.0000, -1150.0000, 5.5400},
    {1450.0000, -1050.0000, 5.2160},
    {1450.0000, -950.0000, 6.9670},
    {1550.0000, -1150.0000, 5.9120},
    {550.0000, -1650.0000, 3.8610},
    {550.0000, -1550.0000, 4.1820},
    {550.0000, -1450.0000, 3.2800},
    {550.0000, -1350.0000, 4.5680},
    {650.0000, -1750.0000, 3.0350},
    {650.0000, -1650.0000, 3.1920},
    {650.0000, -1550.0000, 3.3820},
    {650.0000, -1450.0000, 3.2150},
    {750.0000, -1750.0000, 5.2790},
    {750.0000, -1650.0000, 3.9150},
    {750.0000, -1550.0000, 4.5270},
    {750.0000, -1450.0000, 4.1480},
    {750.0000, -1250.0000, 1.7520},
    {750.0000, -1150.0000, 1.7060},
    {750.0000, -1050.0000, 1.7580},
    {850.0000, -1750.0000, 4.2950},
    {850.0000, -1650.0000, 3.7890},
    {850.0000, -1550.0000, 3.8070},
    {850.0000, -1450.0000, 3.5570},
    {850.0000, -1150.0000, 1.8660},
    {850.0000, -1050.0000, 1.8710},
    {950.0000, -1850.0000, 4.5750},
    {950.0000, -1550.0000, 3.0560},
    {950.0000, -1450.0000, 3.2500},
    {900.0000, 300.0000, 82.5720},
    {900.0000, 500.0000, 21.0730},
    {1100.0000, 100.0000, 168.2490},
    {1011.1360, 241.3410, 143.2230},
    {-767.4360, -746.1320, 30.0370},
    {-767.4360, -746.1320, 30.0370},
    {-729.6630, -697.4810, 30.0670},
    {-729.6630, -697.4810, 30.0670},
    {-689.6760, -650.6400, 28.2430},
    {-689.6760, -650.6400, 28.2430},
    {-647.2060, -606.0530, 24.9300},
    {-647.2060, -606.0530, 24.9300},
    {-602.6030, -563.5700, 20.8460},
    {-602.6030, -563.5700, 20.8460},
    {-556.7690, -522.4040, 17.2940},
    {-556.7690, -522.4040, 17.2940},
    {-510.3520, -481.8890, 15.1540},
    {-510.3520, -481.8890, 15.1540},
    {-463.7950, -441.5330, 14.6700},
    {-463.7950, -441.5330, 14.6700},
    {-490.1890, -464.4040, 15.1200},
    {-745.7160, -719.1840, 29.8020},
    {-2250.0000, -1750.0000, 65.7100},
    {-2250.0000, -1650.0000, 74.5770},
    {-2250.0000, -1350.0000, 9.2250},
    {-2150.0000, -1950.0000, 69.7770},
    {-2150.0000, -1850.0000, 69.8260},
    {-2150.0000, -1650.0000, 71.2060},
    {-2150.0000, -1550.0000, 68.8750},
    {-2150.0000, -1450.0000, 71.6010},
    {-2150.0000, -1350.0000, 48.8040},
    {-2150.0000, -1250.0000, 79.9350},
    {-2150.0000, -1150.0000, 69.1900},
    {-2050.0000, -1950.0000, 69.1580},
    {-2050.0000, -1050.0000, 81.3320},
    {-2050.0000, -950.0000, 81.3470},
    {-2050.0000, -850.0000, 78.4590},
    {-1950.0000, -2050.0000, 63.5050},
    {-1950.0000, -850.0000, 75.0080},
    {-1950.0000, -750.0000, 71.4410},
    {-1850.0000, -2250.0000, 19.1940},
    {-1850.0000, -650.0000, 68.9300},
    {-1750.0000, -2250.0000, 61.6530},
    {-1750.0000, -2150.0000, 64.0540},
    {-1750.0000, -950.0000, 69.3040},
    {-1750.0000, -650.0000, 70.7440},
    {-1750.0000, -450.0000, 72.2690},
    {-1650.0000, -2250.0000, 58.2370},
    {-1650.0000, -1350.0000, 67.7590},
    {-1650.0000, -450.0000, 60.2190},
    {-1550.0000, -2250.0000, 63.7360},
    {-1550.0000, -850.0000, 60.9340},
    {-1450.0000, -2850.0000, 29.5390},
    {-1450.0000, -2750.0000, 25.1800},
    {-1450.0000, -2250.0000, 61.0330},
    {-1450.0000, -950.0000, 50.7530},
    {-1450.0000, -350.0000, 39.9170},
    {-1350.0000, -2850.0000, 28.6150},
    {-1350.0000, -2650.0000, 33.1850},
    {-1350.0000, -2550.0000, 20.3050},
    {-1350.0000, -2250.0000, 49.9870},
    {-1350.0000, -750.0000, 34.9350},
    {-1350.0000, -650.0000, 31.7710},
    {-1350.0000, -350.0000, 33.6190},
    {-1250.0000, -2750.0000, 34.0450},
    {-1250.0000, -2350.0000, 22.0040},
    {-1250.0000, -2250.0000, 39.6120},
    {-1250.0000, -1450.0000, 40.0150},
    {-1250.0000, -1350.0000, 40.8810},
    {-1250.0000, -1150.0000, 44.1620},
    {-1250.0000, -1050.0000, 40.6960},
    {-1250.0000, -550.0000, 25.5030},
    {-1150.0000, -2450.0000, 9.6630},
    {-1150.0000, -2350.0000, 24.9550},
    {-1150.0000, -2250.0000, 43.9830},
    {-1150.0000, -1550.0000, 44.6360},
    {-1150.0000, -1450.0000, 54.3340},
    {-1150.0000, -1350.0000, 52.3670},
    {-1150.0000, -1250.0000, 56.0390},
    {-1150.0000, -1150.0000, 35.6980},
    {-1150.0000, -1050.0000, 36.7200},
    {-1150.0000, -850.0000, 28.9760},
    {-1150.0000, -750.0000, 29.0260},
    {-1150.0000, -450.0000, 29.5300},
    {-1150.0000, -350.0000, 28.3390},
    {-1050.0000, -2750.0000, 19.8530},
    {-1050.0000, -1550.0000, 41.5000},
    {-1050.0000, -1450.0000, 51.5530},
    {-1050.0000, -1350.0000, 40.1440},
    {-1050.0000, -650.0000, 33.8560},
    {-1050.0000, -450.0000, 26.1520},
    {-1050.0000, -350.0000, 24.8290},
    {-1050.0000, -250.0000, 11.5540},
    {-950.0000, -2750.0000, 35.4580},
    {-950.0000, -1550.0000, 39.2350},
    {-950.0000, -1450.0000, 44.8930},
    {-950.0000, -1350.0000, 39.1980},
    {-950.0000, -750.0000, 34.7110},
    {-950.0000, -650.0000, 26.5440},
    {-950.0000, -550.0000, 11.2110},
    {-950.0000, -450.0000, 26.8570},
    {-950.0000, -350.0000, 15.2320},
    {-950.0000, -250.0000, 51.0380},
    {-950.0000, -150.0000, 42.7430},
    {-950.0000, -50.0000, 36.7950},
    {-850.0000, -2750.0000, 11.4880},
    {-850.0000, -2650.0000, 30.5270},
    {-850.0000, -1550.0000, 41.4240},
    {-850.0000, -1450.0000, 38.3000},
    {-850.0000, -750.0000, 27.4940},
    {-850.0000, -650.0000, 17.7750},
    {-850.0000, -350.0000, 3.2550},
    {-850.0000, -150.0000, 57.6030},
    {-850.0000, -50.0000, 41.4260},
    {-850.0000, 50.0000, 24.6800},
    {-750.0000, -2650.0000, 19.1680},
    {-750.0000, -2550.0000, 18.9390},
    {-750.0000, -1550.0000, 39.4800},
    {-750.0000, -1450.0000, 39.5080},
    {-750.0000, -950.0000, 32.1140},
    {-750.0000, -850.0000, 27.0090},
    {-750.0000, -750.0000, 27.0510},
    {-750.0000, -650.0000, 8.3310},
    {-750.0000, -250.0000, 57.4790},
    {-750.0000, -50.0000, 57.1770},
    {-750.0000, 50.0000, 32.0430},
    {-650.0000, -2450.0000, 16.1030},
    {-650.0000, -1850.0000, 32.3320},
    {-650.0000, -1150.0000, 30.5490},
    {-650.0000, -1050.0000, 29.7690},
    {-650.0000, -450.0000, 4.6830},
    {-650.0000, -350.0000, 22.0710},
    {-650.0000, -250.0000, 67.3480},
    {-650.0000, 50.0000, 41.2200},
    {-650.0000, 150.0000, 25.5260},
    {-550.0000, -2350.0000, 37.8710},
    {-550.0000, -1950.0000, 37.3000},
    {-550.0000, -1850.0000, 27.4710},
    {-550.0000, -1650.0000, 27.5690},
    {-550.0000, -1050.0000, 30.6210},
    {-550.0000, -650.0000, 13.7830},
    {-550.0000, -350.0000, 20.2310},
    {-550.0000, 250.0000, 24.9800},
    {-450.0000, -2450.0000, 14.2890},
    {-450.0000, -2350.0000, 32.5370},
    {-450.0000, -2250.0000, 36.0740},
    {-450.0000, -2150.0000, 32.0150},
    {-450.0000, -1950.0000, 40.1560},
    {-450.0000, -1850.0000, 29.0590},
    {-450.0000, -1750.0000, 29.0620},
    {-450.0000, -1650.0000, 54.0940},
    {-450.0000, -1450.0000, 29.7150},
    {-450.0000, -550.0000, 10.6600},
    {-450.0000, -350.0000, 19.5210},
    {-450.0000, -250.0000, 64.0770},
    {-450.0000, 250.0000, 17.1480},
    {-350.0000, -2450.0000, 31.8370},
    {-350.0000, -2150.0000, 40.3720},
    {-350.0000, -1950.0000, 33.4800},
    {-350.0000, -1850.0000, 75.6230},
    {-350.0000, -1750.0000, 58.8750},
    {-350.0000, -1650.0000, 54.4480},
    {-350.0000, -1550.0000, 50.1330},
    {-350.0000, -1450.0000, 29.8240},
    {-350.0000, -450.0000, 15.1190},
    {-350.0000, -250.0000, 56.2760},
    {-350.0000, -50.0000, 4.3230},
    {-250.0000, -2450.0000, 22.6490},
    {-250.0000, -2350.0000, 31.1000},
    {-250.0000, -2250.0000, 32.5170},
    {-250.0000, -2150.0000, 31.9620},
    {-250.0000, -2050.0000, 33.2190},
    {-250.0000, -1950.0000, 32.9160},
    {-250.0000, -1850.0000, 93.7170},
    {-250.0000, -1750.0000, 84.3050},
    {-250.0000, -1650.0000, 60.3200},
    {-250.0000, -1550.0000, 44.4590},
    {-250.0000, -1450.0000, 30.8750},
    {-250.0000, -1350.0000, 31.0900},
    {-250.0000, -1050.0000, 35.7130},
    {-250.0000, -950.0000, 28.6090},
    {-250.0000, -350.0000, 12.2660},
    {-250.0000, 50.0000, 3.7660},
    {-250.0000, 250.0000, 15.4150},
    {-150.0000, -2350.0000, 36.2720},
    {-150.0000, -1950.0000, 91.1500},
    {-150.0000, -1850.0000, 96.6960},
    {-150.0000, -1650.0000, 67.7240},
    {-150.0000, -1550.0000, 57.8250},
    {-150.0000, -1450.0000, 51.1070},
    {-150.0000, -1350.0000, 37.0350},
    {-150.0000, -950.0000, 27.6330},
    {-50.0000, -2350.0000, 34.8950},
    {-50.0000, -2250.0000, 25.5310},
    {-50.0000, -2050.0000, 28.1910},
    {-50.0000, -1750.0000, 104.3190},
    {-50.0000, -1650.0000, 70.9500},
    {-50.0000, -1550.0000, 62.3410},
    {-50.0000, -1450.0000, 36.8540},
    {-50.0000, -1350.0000, 36.3620},
    {-50.0000, -950.0000, 15.3990},
    {50.0000, -2250.0000, 21.0560},
    {50.0000, -2050.0000, 29.0920},
    {50.0000, -1950.0000, 37.5300},
    {50.0000, -1850.0000, 100.4680},
    {50.0000, -1750.0000, 105.0320},
    {50.0000, -1650.0000, 68.9660},
    {50.0000, -1550.0000, 75.6450},
    {50.0000, -1450.0000, 59.0540},
    {50.0000, -1350.0000, 36.5390},
    {150.0000, -2250.0000, 3.3530},
    {150.0000, -1950.0000, 51.3610},
    {150.0000, -1850.0000, 98.3830},
    {150.0000, -1550.0000, 109.7860},
    {150.0000, -1450.0000, 87.3510},
    {150.0000, -1350.0000, 20.1560},
    {150.0000, -50.0000, 5.7580},
    {150.0000, 50.0000, 2.0710},
    {250.0000, -2250.0000, 9.2010},
    {250.0000, -1950.0000, 23.9310},
    {250.0000, -1850.0000, 73.0320},
    {250.0000, -1450.0000, 110.1690},
    {250.0000, -1350.0000, 19.8290},
    {250.0000, -350.0000, -10.0450},
    {250.0000, -50.0000, 5.4850},
    {250.0000, 150.0000, 5.4770},
    {350.0000, -1950.0000, 23.4340},
    {350.0000, -1750.0000, 94.7810},
    {350.0000, -1650.0000, 99.4680},
    {350.0000, -1550.0000, 39.7810},
    {350.0000, -1450.0000, 9.9820},
    {350.0000, -1350.0000, 14.3610},
    {350.0000, -350.0000, 2.8220},
    {350.0000, -50.0000, 20.0050},
    {450.0000, -1950.0000, 13.5280},
    {450.0000, -1850.0000, 13.1490},
    {450.0000, -1750.0000, 14.4740},
    {450.0000, -1650.0000, 6.7550},
    {450.0000, -1550.0000, 4.4770},
    {450.0000, -250.0000, 23.1860},
    {450.0000, -50.0000, 27.6330},
    {450.0000, 50.0000, 25.4850},
    {450.0000, 150.0000, 43.2470},
    {550.0000, -2150.0000, 3.2670},
    {550.0000, -1550.0000, 4.2660},
    {550.0000, -150.0000, 38.9630},
    {550.0000, -50.0000, 42.7800},
    {550.0000, 150.0000, 36.0000},
    {650.0000, -2150.0000, 12.3060},
    {650.0000, -150.0000, 26.8700},
    {650.0000, 150.0000, 38.8930},
    {650.0000, 250.0000, 20.4330},
    {750.0000, -50.0000, 50.5720},
    {750.0000, 150.0000, 46.0740},
    {750.0000, 250.0000, 15.4470},
    {850.0000, -50.0000, 27.0220},
    {850.0000, 150.0000, 65.6650},
    {850.0000, 250.0000, 21.8750},
    {950.0000, -150.0000, -19.5030},
    {950.0000, -50.0000, 60.7380},
    {950.0000, 150.0000, 58.0460},
    {950.0000, 250.0000, 47.7960},
    {950.0000, 350.0000, 21.5750},
    {950.0000, 450.0000, 16.7770},
    {950.0000, 550.0000, 22.7010},
    {1050.0000, -50.0000, 76.7990},
    {1050.0000, 50.0000, 207.7240},
    {1050.0000, 150.0000, 51.3910},
    {1050.0000, 250.0000, 31.7340},
    {1050.0000, 350.0000, 20.1970},
    {1050.0000, 450.0000, 53.4900},
    {1050.0000, 550.0000, 26.9710},
    {1150.0000, -50.0000, 54.1500},
    {1150.0000, 50.0000, 41.1930},
    {1150.0000, 150.0000, 25.7410},
    {1150.0000, 250.0000, 20.8960},
    {1150.0000, 350.0000, 19.5590},
    {1150.0000, 550.0000, 19.4550},
    {1250.0000, -150.0000, -4.0840},
    {1250.0000, -50.0000, 34.6470},
    {1250.0000, 50.0000, 29.9890},
    {1250.0000, 150.0000, 19.2600},
    {1250.0000, 250.0000, 19.2600},
    {1250.0000, 550.0000, 21.2270},
    {1350.0000, -50.0000, 35.3010},
    {1350.0000, 150.0000, 19.2440},
    {1350.0000, 250.0000, 22.3540},
    {1350.0000, 350.0000, 20.5320},
    {1350.0000, 450.0000, 20.6300},
    {1350.0000, 550.0000, 19.0080},
    {1450.0000, -250.0000, 3.4340},
    {1450.0000, 50.0000, 31.6780},
    {1450.0000, 150.0000, 26.0410},
    {1450.0000, 250.0000, 20.7220},
    {1550.0000, -150.0000, 10.9550},
    {1550.0000, 50.0000, 31.5960},
    {1650.0000, 50.0000, 25.0480},
    {1650.0000, 150.0000, 38.5020},
    {1650.0000, 250.0000, 36.3080},
    {1750.0000, -50.0000, -4.6330},
    {1750.0000, 450.0000, 15.9730},
    {1285.7410, -396.1950, 7.9890},
    {1285.7410, -396.1950, 7.9890},
    {1305.2220, -340.5840, 10.2860},
    {1305.2220, -340.5840, 10.2860},
    {1324.7030, -284.9730, 12.5840},
    {1324.7030, -284.9730, 12.5840},
    {1344.1850, -229.3620, 14.8810},
    {1344.1850, -229.3620, 14.8810},
    {1316.9960, -306.9730, 9.6350},
    {-350.0000, -150.0000, 49.2190},
    {-350.0000, -50.0000, 36.6660},
    {-350.0000, 50.0000, 17.0340},
    {-350.0000, 150.0000, 6.1650},
    {-350.0000, 250.0000, 10.1510},
    {-250.0000, -150.0000, 1.8330},
    {-250.0000, -50.0000, 0.5210},
    {-250.0000, 50.0000, 0.4710},
    {-250.0000, 150.0000, 0.4630},
    {-250.0000, 250.0000, 6.2070},
    {-150.0000, -150.0000, 2.9920},
    {-150.0000, -50.0000, 1.8090},
    {-150.0000, 50.0000, 1.8090},
    {-150.0000, 150.0000, 1.8090},
    {-150.0000, 250.0000, 7.1210},
    {-50.0000, -150.0000, 0.0650},
    {-50.0000, -50.0000, 1.8090},
    {-50.0000, 50.0000, 1.8210},
    {-50.0000, 150.0000, 1.8140},
    {-50.0000, 250.0000, 3.1030},
    {50.0000, -150.0000, -0.6940},
    {50.0000, -50.0000, -0.6950},
    {50.0000, 50.0000, -0.6950},
    {50.0000, 150.0000, 2.3090},
    {150.0000, -150.0000, 1.7180},
    {150.0000, -50.0000, 1.3970},
    {150.0000, 50.0000, 1.0250},
    {150.0000, 150.0000, 2.2950},
    {900.0000, 500.0000, 21.0730},
    {1350.0000, 150.0000, 21.2500},
    {1846.0000, 349.3330, 18.8900},
    {1868.0000, 376.0000, 19.8090},
    {1868.0000, 376.0000, 19.8090},
    {1953.5000, 170.0000, -5.0500},
    {1872.6330, 126.0000, 0.9980},
    {1888.6330, 150.0000, 1.3730},
    {1899.5000, 174.0000, 4.1800},
    {1888.1110, 322.2560, 0.0490},
    {1876.1000, 355.8500, 1.0170},
    {1900.7000, 174.0000, 2.5500},
    {1916.9670, 214.0000, 1.3500},
    {1920.8000, 262.0000, 1.3910},
    {1918.1330, 286.0000, 1.0070},
    {1901.1600, 306.8000, 1.0030},
    {2269.9080, 155.2610, -5.0500},
    {2289.5100, 163.8700, 1.2480},
    {2230.0000, 170.0000, 2.5000},
    {2230.0000, 170.0000, 2.5000},
    {2230.0000, 170.0000, 2.5000},
    {2230.0000, 170.0000, 2.5000},
    {2230.0000, 170.0000, 2.5000},
    {2230.0000, 170.0000, 2.5000},
    {2230.0000, 170.0000, 2.5000},
    {1944.8260, -1166.4530, -5.0500},
    {1941.8900, -1180.9450, 1.6650},
    {1946.4270, -1200.9120, 0.8100},
    {2000.0000, -1200.0000, 2.5000},
    {2000.0000, -1200.0000, 2.5000},
    {2000.0000, -1200.0000, 2.5000},
    {2000.0000, -1200.0000, 2.5000},
    {2000.0000, -1200.0000, 2.5000},
    {2000.0000, -1200.0000, 2.5000},
    {2000.0000, -1200.0000, 2.5000},
    {1921.0000, 240.0000, 11.7770},
    {1921.0000, 240.0000, 9.3770},
    {-1016.0300, -2677.0100, 31.8120},
    {-1016.0300, -2677.0100, 31.8120},
    {-996.4100, -2673.1300, 31.8120},
    {-996.4100, -2673.1300, 31.8120},
    {-1038.6900, -2680.9700, 31.8120},
    {-1038.6900, -2680.9700, 31.8120},
    {-1027.8900, -2678.8400, 31.8120},
    {-1027.8900, -2678.8400, 31.8120},
    {-984.7300, -2669.8200, 31.8120},
    {-984.7300, -2669.8200, 31.8120},
    {-992.5800, -2671.3700, 31.8120},
    {-992.5800, -2671.3700, 31.8120},
    {-1033.6800, -2681.0000, 31.8120},
    {-1033.6800, -2681.0000, 31.8120},
    {-978.6500, -2669.6300, 31.8120},
    {-978.6500, -2669.6300, 31.8120},
    {-1047.3200, -2685.2000, 31.8080},
    {-1047.3200, -2685.2000, 31.8080},
    {-1047.5000, -2692.8000, 31.8080},
    {-1047.5000, -2692.8000, 31.8080},
    {-1045.1700, -2704.5800, 31.8080},
    {-1045.1700, -2704.5800, 31.8080},
    {-1043.6600, -2713.1600, 31.8080},
    {-1043.6600, -2713.1600, 31.8080},
    {-973.3600, -2679.1900, 31.8120},
    {-973.3600, -2679.1900, 31.8120},
    {-970.2200, -2671.0300, 31.8120},
    {-970.2200, -2671.0300, 31.8120},
    {-967.1400, -2696.9200, 31.8130},
    {-967.1400, -2696.9200, 31.8130}
};
new const EditorMapaIntIC[EDITOR_MAPA_TOTAL] = {
    6, 6, 6, 6, 6, 6, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11,
    11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3,
    3, 3, 3, 3, 3, 3, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5,
    5, 5, 5, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9,
    9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9,
    9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9,
    9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9,
    9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9,
    9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 11, 11, 11, 11, 11, 11, 11, 11,
    11, 11, 11, 11, 11, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10,
    10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 13, 13, 13, 14,
    14, 14, 14, 14, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 17, 17, 17,
    17, 17, 17, 17, 17, 17, 18, 18, 18, 18, 18, 18, 18, 19, 19, 19, 19, 19, 19, 19, 20, 20, 20, 20, 20,
    20, 21, 21, 21, 21, 21, 21, 21, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 23, 23, 23, 23,
    23, 23, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 25,
    25, 25, 25, 25, 25, 26, 26, 26, 26, 26, 26, 26, 26, 26, 27, 27, 27, 27, 27, 27, 27, 27, 27, 28, 28,
    28, 28, 28, 28, 28, 28, 29, 29, 29, 29, 29, 29, 30, 30, 30, 30, 30, 30, 31, 31, 31, 31, 31, 32, 32,
    32, 32, 32, 32, 32, 33, 33, 33, 33, 34, 34, 34, 34, 34, 35, 35, 35, 35, 36, 36, 36, 36, 36, 36, 37,
    37, 37, 37, 37, 37, 37, 37, 37, 38, 38, 38, 38, 38, 38, 38, 38, 38, 38, 38, 39, 39, 39, 39, 39, 39,
    40, 40, 40, 40, 40, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41,
    41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 42, 42, 42, 42, 42, 42, 42, 42, 43, 43, 43, 43, 13,
    7, 14, 7, 13, 10, 10, 10, 10, 12, 12, 12, 12, 9, 9, 9, 9, 9, 44, 44, 44, 44, 44, 44, 44, 44,
    44, 44, 44, 44, 44, 44, 44, 44, 44, 45, 45, 45, 45, 45, 45, 46, 46, 46, 46, 46, 46, 46, 47, 47, 47,
    47, 47, 47, 47, 48, 48, 48, 48, 49, 49, 49, 49, 49, 49, 49, 49, 49, 49, 49, 50, 50, 50, 50, 50, 50,
    50, 50, 51, 51, 51, 51, 51, 51, 51, 51, 51, 51, 51, 52, 52, 52, 52, 52, 52, 52, 52, 52, 53, 53, 53,
    53, 53, 53, 53, 53, 53, 53, 53, 53, 53, 53, 53, 53, 53, 53, 53, 53, 53, 53, 53, 53, 53, 53, 53, 53,
    53, 53, 53, 53, 53, 53, 53, 53, 53, 53, 53, 54, 54, 54, 54, 54, 54, 54, 54, 54, 54, 55, 55, 55, 55,
    55, 55, 56, 56, 56, 56, 56, 56, 57, 57, 57, 57, 57, 57, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 61, 61, 61, 61, 61, 61, 61, 61, 61, 61, 61, 61, 61, 61, 61, 61,
    61, 61, 61, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 62, 62, 62, 63, 63,
    63, 64, 64, 64, 65, 65, 65, 65, 65, 65, 65, 66, 66, 67, 67, 68, 68, 68, 69, 69, 69, 69, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 44, 44, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0
};

stock EditorMapaPodeUsarIC(playerid)
{
    return IsPlayerConnected(playerid) && VerificarLogin[playerid] && info[playerid][Admin] >= 1;
}

stock EditorMapaTeleporteIC(playerid, indice)
{
    if(!EditorMapaPodeUsarIC(playerid)) return SCM(playerid, -1, "[EDITOR] Apenas administradores logados.");
    if(indice < 0 || indice >= EDITOR_MAPA_TOTAL) return SCM(playerid, -1, "[EDITOR] Mapeamento invalido.");
    if(EditorMapaIntIC[indice] != 0) return SCM(playerid, -1, "[EDITOR] Apenas objetos do exterior.");
    if(IsPlayerInAnyVehicle(playerid)) return SCM(playerid, -1, "[EDITOR] Saia do veiculo antes do teleporte.");
    SetPlayerInterior(playerid, EditorMapaIntIC[indice]);
    SetPlayerVirtualWorld(playerid, 0);
    SetPlayerPos(playerid, EditorMapaPosIC[indice][0], EditorMapaPosIC[indice][1], EditorMapaPosIC[indice][2] + 2.0);
    SetCameraBehindPlayer(playerid);
    EditorSetaCriarIC(playerid, indice);
    return SCM(playerid, -1, "[EDITOR] Teleportado para a origem do objeto.");
}

CMD:edmap_tp(playerid, params[])
{
    if(!EditorMapaPodeUsarIC(playerid)) return SCM(playerid, -1, "[EDITOR] Apenas administradores logados.");
    new indice;
    if(sscanf(params, "d", indice)) return SCM(playerid, -1, "[EDITOR] Indice invalido.");
    return EditorMapaTeleporteIC(playerid, indice);
}

// Experimental. Nao cobre objetos dinamicos ou IPL binario. Testar com jogadores reais.
#define EDITOR_MAPA_LIMITE_OFF (250)
#define EDITOR_MAPA_D_CONFIRMA (9494)
#define EDITOR_MAPA_HASH "fc369a7dc202f590a1fcd35835358ed7f36385318798532f7c6b03cbae0865b4"
new const EditorMapaModelIC[EDITOR_MAPA_TOTAL] = {
    4259, 4259, 4259, 4259, 4259, 4259, 8500, 8501, 8502, 8503, 8505, 8506, 8507, 8508, 8509, 8510, 1491, 1491, 1491, 8512, 8513, 8514, 8515, 8516, 8517,
    8518, 8519, 8520, 8521, 8522, 8523, 8524, 8525, 8526, 1491, 5532, 5029, 8538, 8539, 8540, 8541, 5030, 5031, 5032, 5033, 5034, 5035, 4260, 5037, 4261,
    4262, 4263, 5041, 4264, 4265, 4266, 4267, 4268, 4269, 4270, 4271, 4272, 5051, 5052, 5053, 5054, 5055, 5056, 5057, 5058, 5059, 5060, 5061, 5062, 5063,
    5064, 5065, 5066, 5067, 5068, 5069, 5070, 5071, 5072, 5073, 5074, 5075, 5076, 5077, 4273, 4274, 4275, 4276, 5082, 5083, 5084, 4277, 4278, 5087, 4279,
    5089, 5090, 5091, 5092, 5093, 5094, 5095, 4280, 5097, 5098, 5099, 5100, 5101, 5102, 5103, 5104, 5105, 5106, 5107, 5108, 5109, 5110, 5111, 5112, 5113,
    5114, 5115, 5116, 5117, 5119, 5120, 5121, 5122, 5123, 5123, 5123, 5123, 5123, 5123, 5123, 5123, 5123, 5123, 5123, 5123, 5123, 5123, 5123, 5123, 5123,
    5123, 5123, 5123, 5123, 5123, 5123, 5123, 5123, 5123, 5123, 5124, 5124, 5124, 5124, 5124, 5124, 5124, 5124, 5124, 5124, 5124, 5124, 5124, 5124, 5124,
    5124, 5124, 5124, 5124, 5124, 5124, 5124, 5124, 5124, 5124, 5124, 5124, 5125, 5125, 5125, 5125, 5125, 5125, 5125, 5125, 5125, 5125, 5125, 5125, 5125,
    5125, 5125, 5125, 5125, 5125, 5125, 5125, 5125, 5125, 5125, 5125, 5125, 5125, 5125, 5125, 5125, 5125, 5125, 5125, 5125, 5125, 5125, 5125, 5125, 5125,
    5125, 5125, 5125, 5125, 5125, 5125, 5125, 5125, 5125, 5125, 5125, 5125, 5125, 5125, 5125, 5125, 5126, 5127, 5128, 5129, 5130, 5131, 5132, 5133, 5134,
    5135, 5136, 5233, 5234, 5137, 5138, 5139, 5140, 5141, 5142, 5143, 5144, 5145, 5146, 4281, 5150, 4282, 5152, 5153, 5154, 5155, 5156, 5157, 5158, 5159,
    5160, 5161, 5162, 5163, 5164, 5165, 5166, 5167, 5168, 5169, 5170, 5171, 5172, 5173, 5174, 5175, 4283, 5177, 4284, 5179, 5180, 5181, 5182, 5183, 5184,
    5185, 5186, 5187, 5188, 5189, 5190, 5191, 5192, 5193, 5194, 5195, 5196, 5197, 5198, 5199, 5200, 5201, 5202, 5203, 5204, 5205, 5208, 5210, 5211, 5212,
    5213, 5214, 5215, 5216, 5217, 5218, 5219, 5220, 5221, 5222, 5223, 5224, 5225, 5226, 5227, 4285, 5229, 5230, 5231, 5232, 5235, 5236, 4286, 4287, 5239,
    5240, 5241, 5242, 5243, 4288, 5245, 5246, 5247, 5248, 5249, 5250, 5251, 5252, 5253, 5254, 5255, 4289, 5257, 5258, 5259, 5260, 5262, 4290, 5264, 5265,
    5266, 5267, 5268, 5269, 5270, 5271, 5272, 5273, 5274, 5275, 5276, 5277, 5278, 5279, 5280, 5281, 5282, 5283, 5284, 5285, 5286, 5289, 5290, 5291, 5294,
    5295, 5296, 5297, 5298, 5299, 5300, 5301, 5302, 5303, 5304, 5305, 5306, 5307, 5308, 5309, 5310, 5311, 5312, 5313, 5314, 5315, 5316, 5317, 5318, 5319,
    5320, 5321, 5322, 5323, 5324, 5325, 5326, 5327, 5328, 5329, 5330, 5331, 5332, 5333, 5334, 5335, 5336, 5337, 5339, 5340, 5341, 5342, 5343, 5344, 5345,
    5346, 5347, 5348, 5349, 5350, 5364, 5365, 5366, 5367, 5370, 5371, 5372, 5373, 5374, 5375, 5376, 5377, 5378, 5379, 5380, 5381, 5382, 5383, 5384, 5385,
    5386, 5387, 5388, 5389, 5390, 5391, 5392, 5393, 5394, 5395, 5396, 5397, 5398, 5399, 5400, 5401, 5402, 5403, 4291, 5405, 5406, 5407, 5408, 5409, 5410,
    4292, 5412, 5413, 5414, 5415, 5416, 5417, 5418, 5419, 5420, 5421, 5422, 5423, 5424, 5425, 5426, 5427, 5428, 5429, 5430, 5431, 5432, 5433, 5434, 5435,
    5436, 5437, 5438, 5439, 5440, 5441, 5442, 5443, 5444, 5445, 5446, 5447, 5448, 5449, 5450, 5451, 5452, 5453, 5454, 5455, 5456, 5457, 5458, 5459, 5460,
    5461, 5462, 5463, 5464, 5465, 5466, 5467, 5468, 5469, 5470, 5471, 5472, 5473, 5474, 5475, 5476, 5477, 5478, 5479, 5480, 5481, 5482, 5483, 5484, 5485,
    5486, 5487, 5488, 5489, 5490, 5491, 5492, 5493, 5494, 5495, 5496, 5497, 5498, 5499, 5500, 5501, 5502, 5503, 5504, 5505, 5506, 5507, 18200, 18201, 18202,
    18203, 18204, 18205, 18206, 5508, 5509, 5510, 5511, 14069, 14070, 14071, 14072, 14073, 14074, 14075, 14076, 14077, 5542, 5543, 5512, 5514, 5515, 5516, 5517, 5518,
    5519, 5520, 5521, 5522, 5523, 5524, 5525, 5526, 5527, 5528, 5529, 5530, 5531, 5533, 5534, 5535, 5536, 5537, 5538, 5539, 5540, 5541, 5550, 5551, 5552,
    5553, 5554, 5555, 5556, 5557, 5558, 5559, 5560, 5561, 5562, 5563, 5564, 5565, 5566, 5567, 5568, 5569, 5570, 5571, 5572, 5573, 5574, 5575, 5576, 5577,
    5578, 5579, 5580, 5581, 5582, 5583, 5584, 5585, 5586, 5587, 5588, 5589, 5590, 5591, 5592, 5593, 5594, 5595, 5596, 5597, 5598, 5599, 5600, 5601, 5602,
    5603, 5604, 5605, 5606, 5607, 5608, 5609, 5610, 5611, 5612, 5613, 5614, 5615, 5616, 4000, 4001, 4002, 4003, 4004, 4005, 4006, 4007, 4008, 4009, 4010,
    4011, 4012, 4013, 4014, 4015, 4016, 4017, 4018, 4019, 4020, 4021, 4022, 4023, 4024, 4026, 4027, 4028, 4029, 4030, 4031, 4032, 4033, 4034, 4035, 4036,
    4037, 4038, 4039, 4040, 4041, 4042, 4043, 4044, 4045, 4046, 4047, 4048, 4049, 4050, 4051, 4053, 4054, 4055, 4056, 4057, 4058, 4059, 4060, 4061, 4062,
    4064, 4065, 4066, 4067, 4068, 4069, 4073, 4074, 4075, 4076, 4077, 4078, 4079, 4080, 4081, 4082, 4083, 4084, 4085, 4086, 4087, 4089, 4091, 4092, 4093,
    4094, 4095, 4096, 4097, 4098, 4099, 4100, 4500, 4501, 4502, 4503, 4504, 4505, 4506, 4507, 4508, 4509, 4510, 4511, 4512, 4513, 4514, 4515, 4516, 4517,
    4518, 4519, 4520, 4521, 4522, 4523, 4524, 4525, 4526, 4527, 4528, 4529, 4530, 4531, 4532, 4533, 4534, 4535, 4536, 4537, 4538, 4539, 4540, 4541, 4542,
    4543, 4544, 4545, 4546, 4547, 4548, 4549, 4550, 4551, 4552, 4553, 4554, 4555, 4556, 4557, 4558, 4559, 4560, 4561, 4562, 4563, 4564, 4565, 4566, 4567,
    4568, 4569, 4570, 5000, 5001, 5002, 5003, 5004, 5005, 5006, 5007, 5008, 5009, 6030, 6031, 6032, 6033, 6034, 6035, 6036, 6037, 6038, 6039, 6040, 6041,
    6042, 6043, 6044, 6047, 6048, 6049, 6050, 6051, 6052, 6053, 6054, 6055, 6056, 6058, 6059, 6060, 6061, 6062, 6063, 6064, 6065, 6066, 6067, 6068, 6069,
    6070, 6071, 6072, 6073, 6074, 6075, 6076, 6077, 6078, 6079, 6080, 6081, 6082, 6084, 6085, 6086, 6087, 6088, 6089, 6090, 6091, 6092, 6093, 6094, 6095,
    6096, 6097, 6098, 6099, 6081, 6081, 6081, 6201, 6081, 6201, 6081, 6500, 6501, 6502, 6503, 6504, 6505, 6506, 6507, 6508, 6509, 6510, 6511, 6512, 6513,
    6514, 6515, 6516, 6517, 6518, 6519, 6520, 6521, 6522, 6523, 6524, 6525, 6526, 6527, 6528, 6529, 6530, 6531, 6532, 6533, 6534, 6535, 6536, 6537, 6538,
    6539, 6540, 6541, 6542, 6543, 6544, 6545, 6546, 6547, 6548, 6549, 6550, 6551, 6552, 6553, 6554, 6555, 6556, 6557, 6558, 6559, 6560, 6561, 6562, 6563,
    6564, 6565, 6566, 6567, 6568, 6569, 6570, 6571, 6572, 6573, 6574, 6575, 6576, 6577, 6578, 6579, 6580, 6581, 6582, 6583, 6584, 6585, 6586, 6587, 6588,
    6589, 6590, 6591, 6592, 6593, 6594, 6595, 6596, 6597, 6598, 6599, 6600, 6601, 6602, 6603, 6604, 6605, 6606, 6607, 6608, 6609, 6610, 6611, 6612, 6613,
    6614, 6615, 6616, 6617, 6618, 6619, 6620, 6621, 6622, 6623, 6624, 6625, 6626, 6627, 6628, 6629, 6630, 6631, 6632, 6633, 6634, 6635, 6636, 6637, 6638,
    6639, 6640, 6641, 6642, 6643, 6644, 6645, 6646, 6647, 6648, 6649, 6650, 6651, 6652, 6653, 6654, 6655, 6656, 6657, 6658, 6659, 6660, 7500, 7501, 7502,
    7503, 7504, 7505, 7506, 7507, 7508, 7509, 7510, 7511, 7512, 7513, 7514, 7515, 7516, 7517, 7518, 7519, 7520, 7521, 7522, 7523, 7524, 7525, 7526, 7527,
    7528, 7529, 7530, 7531, 7532, 7533, 7534, 7535, 7536, 7537, 7538, 7539, 7540, 7541, 7542, 7543, 7544, 7545, 7546, 7547, 7548, 7549, 7550, 7551, 7552,
    7553, 7554, 7555, 7556, 7557, 7558, 7559, 7560, 7950, 7950, 7950, 7950, 7950, 7950, 7950, 7950, 7950, 7950, 7950, 7950, 7950, 7950, 7950, 7950, 7950,
    7950, 7950, 7950, 7950, 7950, 7950, 7950, 7950, 7950, 7950, 7950, 7950, 7950, 7950, 7950, 7950, 7950, 7950, 7950, 7951, 7951, 7951, 7951, 7951, 7951,
    7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951,
    7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951,
    7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951,
    7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951,
    7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951, 7951,
    7951, 7951, 7951, 7952, 7952, 7952, 7952, 7952, 7952, 7952, 7952, 7952, 7952, 7952, 7952, 7952, 7952, 7952, 7952, 7952, 7952, 7952, 7952, 7952, 7952,
    7952, 7952, 7952, 7952, 7952, 7952, 7952, 7952, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953,
    7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953,
    7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953,
    7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 7953, 8050, 8050, 8050, 8051, 8052, 8053, 8053,
    8053, 8053, 8053, 8053, 8053, 8053, 8053, 8053, 8053, 8053, 8053, 8053, 8054, 8054, 8054, 8054, 8054, 8054, 8054, 8054, 8054, 8054, 8054, 8054, 8054,
    8054, 8200, 8201, 8208, 8209, 8260, 8260, 8260, 8261, 8261, 8262, 8263, 8264, 8265, 8266, 8267, 8268, 8269, 8270, 1194, 1195, 1196, 1197, 1198, 1199,
    1200, 1201, 8334, 8335, 8336, 8337, 8338, 8339, 8340, 8341, 8342, 8343, 8344, 8345, 8346, 8347, 8348, 8349, 8350, 8351, 8352, 8353, 8354, 8355, 8356,
    8357, 8358, 8359, 8360, 8361, 8362, 8363, 8364, 8365, 8366, 4300, 4301, 4302, 4303, 4304, 4305, 4306, 4307, 4308, 4309, 4310, 4311, 4312, 4313, 4314,
    4315, 4316, 4317, 4318, 4319, 4320, 4321, 4322, 4323, 4324, 4325, 4326, 4328, 4329, 4330, 4331, 4332, 4333, 4334, 4335, 4336, 4337, 4338, 4339, 4340,
    4341, 4342, 4343, 4344, 4345, 4346, 4347, 4348, 4349, 4350, 4351, 4352, 4353, 4355, 4356, 4357, 4358, 4359, 4360, 4361, 4362, 4363, 4364, 4365, 4366,
    4367, 4368, 4369, 4370, 4371, 4375, 4376, 4377, 4378, 4379, 4380, 4381, 4382, 4383, 4384, 4385, 4386, 4387, 4388, 4389, 4391, 4393, 4394, 4395, 4396,
    4397, 4398, 4399, 4400, 4650, 4651, 4652, 4653, 4654, 4655, 4656, 4657, 4658, 4659, 4660, 4661, 4662, 4663, 4664, 4665, 4666, 4667, 4668, 4669, 4670,
    4671, 4672, 4673, 4674, 4675, 4676, 4677, 4678, 4679, 4680, 4681, 4682, 4683, 4684, 4685, 4686, 4687, 4688, 4689, 4690, 4691, 4692, 4693, 4694, 4695,
    4696, 4697, 4698, 4699, 4700, 4701, 4702, 4703, 4704, 4705, 4706, 4707, 4708, 4709, 4710, 4711, 4712, 4713, 4714, 4715, 4716, 4717, 4718, 4719, 4720,
    5020, 5021, 5022, 5023, 5024, 5025, 5026, 5027, 5028, 1202, 6150, 6151, 6152, 6153, 6154, 6155, 6156, 6157, 6158, 6159, 6160, 6161, 6162, 6163, 6164,
    6167, 6168, 6169, 6170, 6171, 6172, 6173, 6174, 6175, 6176, 6178, 6179, 6180, 6181, 6182, 6183, 6184, 6185, 6186, 6187, 6188, 6189, 6190, 6191, 6192,
    6193, 6194, 6195, 6196, 6197, 6198, 6199, 6200, 6201, 6202, 6204, 6205, 6206, 6207, 6208, 6209, 6210, 6211, 6212, 6213, 6214, 6215, 6216, 6217, 6218,
    6219, 6201, 6201, 6201, 6700, 6701, 6702, 6703, 6704, 6705, 6706, 6707, 6708, 6709, 6710, 6711, 6712, 6713, 6714, 6715, 6716, 6717, 6718, 6719, 6720,
    6721, 6722, 6723, 6724, 6725, 6726, 6727, 6728, 6729, 6730, 6731, 6732, 6733, 6734, 6735, 6736, 6737, 6738, 6739, 6740, 6741, 6742, 6743, 6744, 6745,
    6746, 6747, 6748, 6749, 6750, 6751, 6752, 6753, 6754, 6755, 6756, 6757, 6758, 6759, 6760, 6761, 6762, 6763, 6764, 6765, 6766, 6767, 6768, 6769, 6770,
    6771, 6772, 6773, 6774, 6775, 6776, 6777, 6778, 6779, 6780, 6781, 6782, 6783, 6784, 6785, 6786, 6787, 6788, 6789, 6790, 6791, 6792, 6793, 6794, 6795,
    6796, 6797, 6798, 6799, 6800, 6801, 6802, 6803, 6804, 6805, 6806, 6807, 6808, 6809, 6810, 6811, 6812, 6813, 6814, 6815, 6816, 6817, 6818, 6819, 6820,
    6821, 6822, 6823, 6824, 6825, 6826, 6827, 6828, 6829, 6830, 6831, 6832, 6833, 6834, 6835, 6836, 6837, 6838, 6839, 6840, 6841, 6842, 6843, 6844, 6845,
    6846, 6847, 6848, 6849, 6850, 6851, 6852, 6853, 6854, 6855, 6856, 6857, 6858, 6859, 6860, 7600, 7601, 7602, 7603, 7604, 7605, 7606, 7607, 7608, 7609,
    7610, 7611, 7612, 7613, 7614, 7615, 7616, 7617, 7618, 7619, 7620, 7621, 7622, 7623, 7624, 7625, 7626, 7627, 7628, 7629, 7630, 7631, 7632, 7633, 7634,
    7635, 7636, 7637, 7638, 7639, 7640, 7641, 7642, 7643, 7644, 7645, 7646, 7647, 7648, 7649, 7650, 7651, 7652, 7653, 7654, 7655, 7656, 7657, 7658, 7659,
    7660, 8000, 8000, 8000, 8000, 8000, 8000, 8000, 8000, 8000, 8000, 8000, 8000, 8000, 8000, 8000, 8000, 8000, 8000, 8000, 8000, 8000, 8000, 8000, 8000,
    8000, 8000, 8000, 8000, 8000, 8000, 8000, 8000, 8000, 8000, 8000, 8000, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001,
    8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001,
    8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001,
    8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001,
    8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001,
    8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8001, 8002, 8002, 8002, 8002,
    8002, 8002, 8002, 8002, 8002, 8002, 8002, 8002, 8002, 8002, 8002, 8002, 8002, 8002, 8002, 8002, 8002, 8002, 8002, 8002, 8002, 8002, 8002, 8002, 8002,
    8002, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003,
    8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003,
    8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003,
    8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8003, 8075, 8076, 8225, 8226, 8228, 8229, 8280, 8280, 8280, 8281, 8281, 8282, 8283, 8284,
    8285, 8286, 8287, 8288, 8289, 8290, 8367, 8368, 8369, 8370, 8371, 8372, 8373, 8374, 8375, 8376, 8377, 8378, 8379, 8380, 8381, 8382, 8383, 8384, 8385,
    8386, 8387, 8388, 8389, 8390, 8391, 8392, 8393, 8394, 8395, 8396, 8397, 8398, 8399, 8400, 8401, 8402, 8403, 8404, 8405, 8406, 8407, 8536, 8537, 6300,
    6301, 6302, 6303, 6304, 6305, 6306, 6307, 6308, 6309, 6310, 6311, 6312, 6313, 6314, 6315, 6316, 6317, 6318, 6319, 6320, 6321, 6322, 6323, 6324, 6325,
    6326, 6327, 6328, 6329, 6330, 6331, 6332, 6333, 6334, 6336, 6337, 6338, 6339, 6340, 6341, 6342, 6343, 6344, 6345, 6346, 6347, 6348, 6349, 6350, 6351,
    6352, 6353, 6354, 6355, 6356, 6357, 6358, 6359, 6360, 6361, 6362, 6363, 6364, 6365, 6366, 6367, 6368, 6369, 6371, 6372, 6373, 6374, 6375, 6376, 6377,
    6378, 6379, 6380, 6381, 6382, 6383, 6384, 6385, 6386, 6387, 6388, 6389, 6390, 6391, 6392, 6393, 6394, 6395, 7700, 7700, 7701, 7702, 7703, 7704, 7705,
    7706, 7707, 7708, 7709, 7710, 7711, 7712, 7713, 7714, 7715, 7716, 7717, 7718, 7719, 7720, 7721, 7722, 7723, 7724, 7725, 7726, 7727, 7728, 7729, 7730,
    7731, 7732, 7733, 7734, 7735, 7736, 7737, 7738, 7739, 7740, 7741, 7742, 7743, 7744, 7745, 7746, 1203, 7748, 7748, 7748, 7749, 7750, 7751, 7752, 7753,
    7754, 7755, 7756, 7757, 7900, 7901, 7902, 7903, 7904, 7905, 7906, 7907, 7908, 7909, 7910, 7911, 7914, 7915, 1351, 1351, 1351, 1351, 1351, 1351, 1351,
    1351, 1351, 1351, 1351, 1351, 1351, 1351, 1351, 1351, 1351, 1351, 1351, 1351, 1351, 1351, 1351, 1351, 1351, 1351, 1351, 1351, 1351, 1351, 1351, 1351,
    1351, 1351, 14194, 14194, 14194, 14194, 14194, 14194, 14194, 14194, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192,
    14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192,
    14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192,
    14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192,
    14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 1232, 1232, 1232, 1232, 1232, 1232, 1278, 1278, 1278, 1278, 1278,
    1278, 1278, 1278, 1278, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308,
    1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308,
    1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308,
    1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308,
    1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308,
    1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308,
    1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 1308, 8100, 8101, 8102, 8103, 8104, 8105, 8106, 8107, 8108, 8109, 8110, 8111, 8112, 8113, 8114,
    8115, 8116, 8117, 8118, 8119, 8120, 8121, 8122, 8123, 8124, 8125, 8126, 8127, 8128, 8129, 8130, 8131, 8132, 8133, 8134, 8135, 8136, 8137, 8138, 8139,
    8140, 8141, 8142, 8143, 8144, 8145, 8146, 8147, 8148, 8149, 8150, 8151, 8152, 8153, 8154, 8155, 8156, 8157, 8158, 8159, 8159, 8159, 8159, 8202, 8202,
    8202, 8202, 8202, 8202, 8202, 8202, 8202, 8202, 8202, 8202, 8202, 8202, 8202, 8202, 8202, 8203, 8203, 8203, 8203, 8204, 8205, 8205, 8205, 8205, 8205,
    8205, 8206, 8206, 8206, 8210, 1278, 1278, 1278, 1278, 1278, 1278, 1278, 1278, 1278, 8240, 8240, 8241, 8242, 14192, 14192, 14192, 8244, 8245, 8246, 8247,
    8248, 8249, 8249, 8249, 8250, 8250, 8250, 8251, 8251, 8252, 8291, 8292, 8293, 8294, 825, 825, 825, 825, 825, 825, 825, 825, 825, 825, 825,
    825, 825, 825, 825, 715, 715, 715, 825, 825, 825, 825, 873, 873, 873, 873, 873, 873, 896, 873, 873, 691, 1231, 1231, 1231, 1231,
    1231, 1231, 1231, 1231, 1231, 1231, 1231, 1231, 1231, 1231, 1231, 1231, 1231, 1231, 1231, 1231, 1231, 1231, 1231, 1231, 1231, 1231, 1231, 1231, 1231,
    1231, 1231, 1231, 1231, 14193, 14193, 14193, 14193, 14193, 14193, 14193, 14193, 14193, 14193, 14193, 14193, 14193, 14193, 14193, 14193, 14193, 14193, 14193, 14193, 14193,
    14193, 14193, 14193, 14193, 14193, 14193, 14193, 2991, 2991, 2991, 2991, 3066, 2935, 2935, 3066, 715, 715, 715, 825, 825, 825, 825, 825, 825, 873,
    873, 873, 873, 715, 703, 8408, 8408, 8408, 8408, 8408, 8408, 8408, 8408, 8408, 8408, 8408, 8408, 8408, 8408, 8408, 8408, 8408, 8408, 8408, 8408,
    8408, 8408, 8408, 8408, 8408, 8408, 8408, 8408, 8408, 8408, 8408, 8408, 8408, 8408, 8408, 8408, 8408, 8409, 8409, 8409, 8409, 8409, 8409, 8409, 8409,
    8409, 8409, 8409, 8409, 8409, 8409, 8409, 8410, 8410, 8411, 8412, 8412, 8413, 8413, 8412, 8412, 8412, 8411, 8413, 8413, 8411, 8411, 8411, 8414, 8411,
    8411, 8534, 8534, 8534, 8534, 8534, 8534, 8534, 8534, 8534, 8534, 8534, 8534, 8534, 8534, 8534, 8534, 746, 897, 896, 897, 897, 715, 715, 715,
    703, 1204, 1204, 1204, 8533, 8533, 8535, 8535, 1449, 852, 849, 1439, 1439, 8533, 850, 1438, 853, 854, 854, 854, 2971, 2971, 851, 8530, 8412,
    8412, 8412, 1438, 1205, 1449, 1439, 3035, 849, 853, 1206, 852, 1438, 853, 880, 8533, 1345, 8532, 14193, 14193, 14193, 715, 1439, 851, 851, 906,
    1438, 853, 3006, 8530, 8530, 803, 803, 803, 803, 803, 803, 803, 803, 803, 803, 874, 874, 874, 874, 874, 874, 874, 874, 874, 874,
    874, 874, 874, 874, 874, 874, 874, 874, 2971, 2971, 850, 1205, 8531, 8529, 803, 803, 8533, 8530, 803, 8570, 8535, 8535, 8572, 8572, 8535,
    849, 849, 854, 8572, 8535, 8535, 8572, 8572, 849, 854, 8535, 8535, 8572, 8572, 854, 854, 849, 849, 8535, 8535, 8572, 849, 854, 849, 8535,
    8535, 8535, 8572, 849, 849, 854, 8572, 8572, 854, 854, 854, 854, 8572, 8572, 854, 8572, 854, 854, 8535, 854, 8535, 8535, 854, 854, 854,
    8572, 8535, 854, 854, 8572, 8535, 8535, 8535, 8535, 8535, 8572, 8572, 8572, 8535, 8535, 8535, 8572, 8572, 8572, 8535, 8535, 854, 8535, 8572, 8572,
    854, 8572, 8572, 8572, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192,
    14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192,
    14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192,
    14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192,
    14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192,
    14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192,
    14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192,
    14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192,
    14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192,
    14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192,
    14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 1294, 1294, 14192, 14192, 14192, 1294, 1294, 1294, 1294, 14192, 14192, 14192, 14192, 14192, 14192,
    14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192,
    14192, 14192, 14192, 14192, 14192, 1294, 1294, 1294, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192,
    14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 14192, 1326, 1326, 1326, 1326, 1326, 1326, 1573, 1573, 1573, 1700, 1701, 1702,
    1702, 1702, 1702, 1703, 1704, 1705, 1706, 1707, 1707, 1706, 1707, 1706, 1707, 1706, 1707, 1706, 1707, 1706, 1707, 1706, 1708, 1709, 1710, 1706, 1707,
    1700, 1711, 1712, 1713, 1714, 1715, 1716, 1717, 1718, 1719, 1720, 1721, 1722, 1723, 1724, 1725, 1726, 1727, 1728, 1729, 1730, 1731, 1732, 1733, 1734,
    1735, 1736, 1737, 1738, 1739, 1740, 11237, 1741, 1742, 1743, 1744, 1745, 1746, 1747, 1748, 1749, 1750, 1751, 1752, 1753, 1754, 1755, 1756, 1757, 1758,
    1759, 1760, 1761, 1762, 1763, 1764, 1765, 1766, 1767, 1768, 1769, 1770, 1771, 1772, 1773, 1774, 1777, 1778, 1779, 1780, 1781, 1782, 1783, 1784, 1785,
    11259, 1786, 1787, 1788, 1789, 1790, 1791, 1792, 1793, 1794, 1795, 1796, 1797, 1798, 1799, 1800, 1801, 1802, 1803, 1804, 1805, 1806, 1807, 11035, 1808,
    1809, 1810, 1811, 1812, 1813, 1814, 15920, 15921, 15920, 15921, 1819, 1820, 1821, 1822, 1823, 1825, 1826, 1827, 1828, 1830, 1831, 1832, 1833, 1834, 1835,
    1836, 1837, 1838, 1839, 1840, 1841, 1842, 1843, 1844, 1845, 1846, 1847, 1848, 1849, 1850, 1852, 1853, 1854, 1855, 1856, 1857, 1858, 1859, 1860, 1861,
    1862, 1863, 1864, 1865, 1866, 1867, 1868, 1869, 1870, 1871, 1872, 1873, 1874, 1875, 1876, 11304, 1877, 1878, 1879, 1880, 1881, 1882, 1883, 1884, 1885,
    1886, 1887, 1888, 1889, 1890, 1891, 1892, 1893, 1894, 1900, 1905, 1906, 1907, 1908, 1915, 1916, 1917, 1918, 1919, 1920, 1922, 1923, 1924, 1925, 1926,
    1927, 1928, 1929, 1932, 1933, 1934, 1935, 1936, 1937, 1938, 1939, 1940, 1941, 1942, 1943, 1944, 1945, 1946, 1947, 1948, 1949, 1951, 1952, 1953, 1954,
    1955, 1956, 1957, 1958, 11336, 1959, 1960, 1961, 1962, 1963, 1964, 1965, 11340, 1966, 1967, 1968, 1969, 1970, 1971, 1972, 1973, 1974, 1975, 1976, 1980,
    1981, 1982, 1983, 1984, 1985, 1986, 1987, 1988, 1989, 1990, 1991, 1992, 1993, 1994, 1995, 1996, 1997, 1998, 1999, 2000, 2001, 2002, 2003, 2004, 2005,
    2006, 2007, 2008, 11125, 2009, 2010, 2011, 2012, 2013, 2014, 2015, 2016, 2017, 2018, 2019, 2020, 2021, 2022, 2023, 2024, 2025, 2026, 2027, 2028, 2029,
    2030, 2031, 2032, 2033, 2034, 2035, 2036, 2037, 2038, 2039, 2041, 2042, 2043, 2044, 2045, 2046, 2047, 2048, 2049, 2050, 2051, 2052, 2053, 2054, 2055,
    2056, 2057, 2058, 2059, 2060, 2062, 2063, 2064, 2065, 2066, 2067, 2068, 2069, 2070, 2071, 2072, 2073, 2074, 2075, 2076, 2077, 2078, 2079, 2080, 2081,
    2082, 2083, 2084, 2085, 2086, 2087, 2088, 2089, 2090, 2091, 2092, 2093, 2094, 2095, 2096, 2097, 2098, 2099, 2100, 2101, 2102, 2103, 2104, 2105, 2106,
    2107, 2108, 2109, 2110, 2111, 2112, 2113, 2114, 2115, 2116, 2117, 2118, 2119, 2120, 2121, 2122, 2123, 2124, 2125, 2126, 2127, 2128, 2129, 2130, 2131,
    2132, 2133, 2134, 2135, 2136, 2137, 2138, 2139, 2140, 2141, 2142, 2143, 2144, 2145, 2146, 2147, 2148, 2149, 2150, 2151, 2152, 2153, 11197, 2154, 2155,
    2156, 2157, 2158, 2159, 2160, 2161, 2162, 2163, 2164, 2165, 2166, 2167, 2168, 2169, 2170, 2171, 2172, 2173, 2174, 2175, 2176, 2177, 2178, 2179, 2180,
    2181, 2182, 2183, 2184, 2185, 2186, 2187, 2189, 2190, 2191, 2192, 2193, 2194, 2195, 2196, 2197, 2198, 2199, 2200, 2201, 2202, 2203, 2204, 2205, 2206,
    2207, 2208, 2209, 2210, 2211, 2213, 2214, 2215, 2216, 2217, 2218, 2219, 2222, 2223, 2224, 2225, 2226, 2227, 2229, 2230, 2231, 2070, 2070, 2232, 2233,
    2234, 2235, 2236, 2237, 2238, 2239, 2240, 2241, 2242, 2243, 2244, 2245, 2246, 2247, 2248, 2249, 2250, 2251, 2252, 2253, 2254, 2255, 2256, 2257, 2258,
    2259, 2260, 2261, 2262, 2263, 2264, 2265, 2266, 2267, 2268, 2269, 2270, 2271, 2272, 2273, 2274, 2275, 2276, 2277, 2278, 2279, 2280, 2281, 2282, 2283,
    2284, 2285, 2286, 2287, 2288, 2289, 2290, 2291, 2292, 2293, 2294, 2295, 2296, 2297, 2298, 2299, 2300, 2301, 2302, 2303, 2304, 2305, 2306, 2307, 2308,
    2309, 2310, 2311, 2312, 2313, 2314, 2315, 2316, 2317, 2318, 2319, 2320, 2321, 2322, 2323, 2324, 2326, 2327, 2328, 2329, 2330, 2331, 2333, 2334, 2335,
    2336, 2337, 2338, 2339, 2340, 2341, 2342, 2343, 2344, 2345, 2346, 2350, 2351, 2352, 2353, 2354, 2355, 2356, 2357, 2358, 2359, 2360, 2361, 2362, 2363,
    2364, 2365, 2366, 2367, 2368, 2369, 2370, 2371, 2372, 2373, 2374, 2375, 2376, 2377, 2378, 2379, 2380, 2381, 2382, 2383, 2384, 2385, 2386, 2387, 2388,
    2389, 2390, 2391, 2392, 2393, 2394, 2395, 2396, 2397, 2398, 2399, 2400, 2401, 2402, 2403, 2404, 2405, 2406, 2407, 2408, 2409, 2410, 2411, 2412, 2413,
    2414, 2415, 2416, 2417, 2418, 2419, 2420, 2421, 2422, 2423, 2424, 2425, 2426, 2427, 2428, 2429, 2430, 2431, 2432, 2433, 2434, 2435, 2436, 2437, 2438,
    2439, 2440, 2441, 2442, 2443, 2444, 2445, 2446, 2447, 2448, 2449, 2450, 2451, 2452, 2453, 2454, 2455, 2456, 2457, 2458, 2459, 2460, 2461, 2462, 2463,
    2464, 2465, 2466, 2467, 2468, 2469, 2470, 2471, 2472, 2473, 2474, 2475, 2476, 2477, 2478, 2479, 2480, 2481, 2482, 2483, 2484, 2485, 2486, 2487, 2488,
    2489, 2490, 2491, 2492, 2493, 2494, 2495, 2496, 2497, 2498, 2499, 2500, 2501, 2502, 2503, 2504, 2505, 2506, 2507, 2508, 2509, 2510, 2511, 2512, 2513,
    2514, 2515, 2516, 2517, 2518, 2519, 2520, 2521, 2522, 2523, 2524, 2525, 2526, 2527, 2528, 2529, 2530, 2531, 2532, 2533, 2534, 2535, 2536, 2537, 2538,
    2539, 2540, 2541, 2542, 2543, 2544, 2545, 2546, 2547, 2548, 2549, 2550, 2551, 2552, 2553, 2554, 2555, 2556, 2557, 2558, 2559, 2560, 2561, 2562, 2563,
    2564, 2565, 2566, 2567, 2568, 2569, 2570, 2571, 2572, 2573, 2574, 2575, 2576, 2577, 2578, 2579, 2580, 2581, 2582, 2583, 2584, 2585, 2586, 2587, 2588,
    2589, 2590, 2591, 2592, 2593, 2594, 2595, 2596, 2597, 2598, 2599, 2600, 2602, 2603, 2604, 2605, 2606, 2607, 2608, 2609, 2610, 2611, 2612, 2613, 2614,
    2615, 2616, 2617, 2618, 2619, 2620, 2621, 2622, 2623, 2624, 2625, 2626, 2627, 2628, 2629, 2630, 2631, 2632, 2633, 2634, 2635, 2636, 2637, 2638, 2639,
    2641, 2642, 2643, 2644, 2645, 2646, 2647, 2648, 2649, 2650, 2651, 2652, 2653, 2654, 2655, 2656, 2657, 2658, 2659, 2660, 2661, 2662, 2663, 2664, 2665,
    2666, 2667, 2668, 2669, 2670, 2671, 2672, 2673, 2674, 2675, 2676, 2677, 2678, 2679, 2681, 2682, 2683, 2684, 2685, 2686, 2687, 2688, 2689, 2690, 2691,
    2692, 2693, 2694, 2695, 2696, 2697, 2698, 2699, 2700, 2701, 2704, 2705, 2706, 2707, 2708, 2709, 2710, 2711, 2713, 2714, 2715, 2716, 2717, 2718, 2719,
    2720, 2721, 2722, 2723, 2724, 2725, 2726, 2727, 2728, 2729, 2730, 2731, 2732, 2733, 2734, 2735, 2736, 2737, 2738, 2739, 2740, 2741, 2742, 2743, 2744,
    2745, 2746, 2747, 2748, 2749, 2750, 2751, 2752, 2753, 2754, 2755, 2756, 2757, 2758, 2759, 2760, 2761, 2762, 2763, 2764, 2765, 2766, 2767, 2768, 2769,
    2770, 2771, 2772, 2773, 2774, 2775, 2776, 2777, 2778, 2779, 2780, 2781, 2782, 2783, 2784, 2786, 2787, 2788, 2789, 2790, 2791, 2792, 2793, 2794, 2795,
    2796, 2797, 2798, 2799, 2800, 2801, 2802, 2803, 2804, 2805, 2806, 2807, 2808, 2809, 2810, 2811, 2812, 2813, 2814, 2815, 2816, 2817, 2818, 2819, 2820,
    2821, 2822, 2823, 2824, 2825, 2826, 2827, 2828, 2829, 2830, 2831, 2832, 2833, 2834, 2835, 2836, 2837, 2838, 2839, 2840, 2841, 2842, 2843, 2844, 2845,
    2846, 2847, 2848, 2849, 2850, 2851, 2852, 2853, 2854, 2855, 2856, 2857, 2858, 2859, 2860, 2861, 2862, 2863, 2864, 2865, 2866, 2867, 2868, 2869, 2870,
    2871, 2872, 2873, 2874, 2875, 2876, 2877, 2878, 2879, 2882, 2883, 2884, 2885, 2886, 2890, 2891, 2892, 2893, 2894, 2895, 2896, 2897, 2898, 2899, 2900,
    2902, 2903, 2904, 2909, 2910, 2911, 2912, 2913, 2914, 2915, 2916, 2917, 2918, 2919, 2920, 2921, 2922, 2923, 2924, 2925, 2926, 2927, 2928, 2929, 2930,
    2931, 2933, 2937, 2939, 2940, 2941, 2942, 2943, 2944, 2945, 2948, 2949, 2950, 2951, 2952, 2953, 2954, 2955, 2956, 2957, 2958, 2959, 2960, 2961, 2962,
    2963, 2964, 2965, 2966, 2967, 2968, 2970, 2972, 2973, 2974, 2975, 2976, 2977, 2978, 2983, 2984, 2985, 2986, 2987, 2988, 2989, 2990, 2993, 2994, 2995,
    2996, 2997, 2998, 2999, 3001, 3002, 3004, 3005, 3007, 3008, 3009, 3010, 3011, 3012, 3013, 10866, 3014, 3015, 3016, 3017, 3018, 3019, 3020, 3021, 3022,
    3023, 3024, 3025, 3027, 3028, 3030, 3032, 3033, 3034, 3037, 3038, 3039, 3040, 3041, 3042, 3044, 3045, 3046, 3047, 3048, 3049, 3050, 3051, 3052, 3055,
    3057, 3058, 3062, 3063, 3064, 3068, 3069, 3070, 3071, 3072, 3073, 3074, 3075, 3076, 3077, 3078, 3079, 3080, 3081, 3082, 3085, 3086, 3087, 3088, 3090,
    3091, 3093, 3094, 3097, 3098, 3099, 3100, 3101, 3102, 3103, 3104, 3105, 3107, 3108, 3109, 3110, 3111, 3112, 3113, 3116, 3118, 3119, 3120, 3121, 3122,
    3123, 3124, 3125, 3126, 3127, 3128, 3129, 3130, 3132, 3133, 3134, 3135, 3158, 3159, 3160, 3170, 3171, 3173, 3175, 3238, 3377, 3378, 3379, 3380, 3381,
    3382, 3383, 3384, 3385, 3386, 3387, 3388, 3389, 3390, 3391, 3392, 3393, 3394, 3395, 3396, 3397, 3398, 3399, 3400, 3401, 3402, 3403, 3404, 3405, 3406,
    3407, 3408, 3409, 3410, 3411, 3412, 3413, 3414, 3415, 3416, 3417, 3418, 3419, 3420, 3421, 3422, 3423, 3424, 3425, 3426, 3427, 3428, 3429, 3430, 3431,
    3432, 3433, 3434, 3435, 3436, 3437, 3438, 3439, 3440, 3441, 10951, 3442, 3443, 3444, 3445, 3446, 3447, 3448, 3449, 3450, 3451, 3452, 3453, 3454, 3455,
    3456, 3457, 3458, 3459, 3460, 3461, 3462, 3463, 3464, 3465, 3466, 3467, 3468, 3469, 3470, 3471, 3472, 3473, 3474, 3475, 3476, 3477, 3478, 3479, 3480,
    3481, 3482, 3483, 3484, 3485, 3486, 3487, 3488, 3489, 3490, 3491, 3492, 3493, 3494, 3495, 3496, 3497, 3498, 3499, 3500, 3501, 3502, 3503, 3504, 3505,
    3506, 3507, 3508, 3509, 3510, 3511, 3512, 3513, 3514, 3515, 3516, 3517, 3518, 3519, 3520, 3521, 3522, 3523, 3524, 3525, 3526, 3527, 3528, 3529, 3530,
    3531, 3532, 3533, 3534, 3535, 3536, 3537, 3538, 3539, 3540, 3541, 3542, 3543, 3544, 3545, 3546, 3547, 3548, 3549, 3550, 3551, 3552, 3553, 3554, 3555,
    3556, 3557, 3558, 3559, 3560, 3561, 3562, 3563, 3564, 3565, 3566, 3567, 3568, 3569, 11513, 3570, 3571, 3572, 3573, 3574, 3575, 3576, 3577, 3578, 3579,
    3580, 3581, 3582, 3583, 3584, 3585, 3586, 3587, 3588, 3589, 3590, 3591, 3592, 3593, 3594, 3595, 3596, 3597, 3598, 3599, 3600, 3601, 3602, 3603, 3604,
    3605, 3606, 3607, 3608, 3609, 3610, 3611, 3612, 3613, 3614, 3615, 3616, 3617, 3618, 3619, 3620, 3621, 3622, 3623, 3624, 3625, 3626, 3627, 3628, 3629,
    3630, 3631, 3632, 3633, 3634, 3635, 3636, 3637, 3638, 3639, 3640, 3641, 3642, 3643, 3644, 3645, 3646, 3647, 3648, 3649, 3650, 3651, 3652, 3653, 3654,
    3655, 3656, 3657, 3658, 3659, 3660, 3661, 3662, 3663, 3664, 3665, 3666, 3667, 3668, 3669, 3670, 3671, 3672, 3673, 3674, 3675, 3676, 3677, 3678, 3679,
    3680, 3681, 3682, 3683, 3684, 3685, 3686, 3687, 3688, 3689, 3690, 3691, 3692, 3693, 3694, 3695, 3696, 3697, 3698, 3699, 3700, 11645, 3701, 3702, 3703,
    3704, 3705, 3706, 3707, 3708, 3709, 3710, 3711, 3712, 3713, 3714, 3715, 3716, 3717, 3718, 3719, 11665, 3720, 3721, 3722, 3723, 3724, 3725, 3726, 3727,
    3728, 3729, 3730, 3731, 3732, 3733, 3734, 3735, 3736, 3737, 3738, 3739, 3740, 3741, 3742, 3743, 3744, 3745, 3746, 3747, 3748, 3749, 3750, 3751, 3752,
    3753, 3754, 3755, 3756, 3757, 3758, 3759, 3760, 3761, 3762, 3763, 3764, 3765, 3766, 3767, 3768, 3769, 3770, 3771, 3772, 3773, 3774, 3775, 3776, 3777,
    3778, 3779, 3780, 3781, 3782, 3783, 3784, 3785, 3786, 3787, 3788, 3789, 3790, 3791, 3792, 3793, 3794, 3795, 3796, 3797, 3798, 3799, 3800, 3801, 3802,
    3803, 3804, 3805, 3806, 3807, 3808, 3809, 3810, 3811, 3812, 3813, 3814, 3815, 3816, 3817, 3818, 3819, 3820, 3821, 3822, 3823, 3824, 3825, 3826, 3827,
    3828, 3829, 3830, 3831, 3832, 3833, 3834, 3835, 3836, 3837, 3838, 3839, 11786, 3840, 3841, 3842, 3843, 3844, 3845, 3846, 3847, 3848, 3849, 3850, 3851,
    3852, 3853, 3854, 3855, 3856, 11804, 3857, 3858, 3859, 3860, 11809, 3861, 3862, 3863, 15931, 3865, 3866, 3867, 3868, 3869, 3870, 11820, 3871, 3872, 3873,
    3874, 3875, 3876, 3877, 3878, 3879, 3880, 3881, 3882, 3883, 3884, 3885, 3886, 3887, 3888, 3889, 3890, 3891, 3892, 3893, 3894, 3895, 3896, 3897, 3898,
    3899, 3900, 3901, 3902, 3903, 3904, 3905, 3906, 3907, 3908, 3909, 3910, 3911, 3912, 3913, 3914, 3915, 3916, 3917, 3918, 3919, 3920, 3921, 3922, 3923,
    3924, 3925, 3926, 3927, 3928, 3929, 3930, 3931, 3932, 3933, 3934, 3935, 3936, 3937, 3938, 3939, 3940, 3941, 3942, 3943, 3944, 3945, 3946, 3947, 3948,
    3949, 3950, 3951, 3952, 3953, 3954, 3955, 3956, 3957, 3958, 3959, 3960, 3961, 3962, 3963, 3964, 3965, 3966, 3967, 3968, 3969, 3970, 3971, 3972, 3973,
    3974, 3975, 3976, 3977, 3978, 3979, 3980, 3981, 3982, 3983, 3984, 3985, 3986, 3987, 3988, 3989, 3990, 3991, 3992, 3993, 3994, 3995, 3996, 3997, 3998,
    3999, 4101, 4102, 4103, 4104, 4105, 4106, 4107, 4108, 4109, 4110, 4111, 4112, 4113, 4114, 4115, 4116, 4117, 4118, 4119, 4120, 4121, 4122, 4123, 4124,
    4125, 4126, 4127, 4128, 4129, 4130, 4131, 4132, 4133, 4134, 4135, 4136, 4137, 4138, 4139, 4140, 4141, 4142, 4143, 4144, 4145, 4146, 4147, 4148, 4149,
    4150, 4151, 4152, 4153, 4154, 4155, 4156, 4157, 4158, 4159, 4160, 4161, 4162, 4163, 4164, 4165, 4166, 4167, 4168, 4169, 4170, 4171, 4172, 4173, 4174,
    4175, 4176, 4177, 4178, 4179, 4180, 4181, 4182, 4183, 4184, 4185, 4186, 4187, 4188, 4189, 4190, 4191, 4192, 4193, 4194, 4195, 4196, 4197, 4198, 4199,
    4200, 4201, 4202, 4203, 4204, 4205, 4206, 4207, 4208, 4209, 4210, 4211, 4212, 4213, 4214, 4215, 4216, 4217, 4218, 4219, 4220, 4221, 4222, 4223, 4224,
    4225, 4226, 4227, 4228, 4229, 4230, 4231, 4232, 4233, 4234, 4235, 4236, 4237, 4238, 4239, 4240, 4241, 4242, 4243, 4244, 4245, 4246, 4247, 4248, 4249,
    4250, 4251, 4252, 4253, 4254, 4255, 4256, 4257, 4258, 17100, 17101, 17102, 17103, 17104, 17105, 17106, 17107, 17108, 17109, 17110, 17111, 17112, 17113, 17114, 17115,
    17116, 17117, 17118, 17237, 17238, 17239, 17240, 17200, 17201, 17202, 17203, 17204, 17205, 17206, 17241, 17208, 17209, 17242, 17243, 17244, 17245, 17246, 17247, 17248, 17216,
    17249, 17250, 17251, 17252, 17253, 17254, 17255, 17256, 17257, 17258, 17259, 17224, 17260, 17261, 17262, 17263, 17264, 17265, 17266, 17267, 17268, 17269, 17270, 17234, 17271,
    17272, 17273, 17274, 17275, 17276, 17277, 17278, 17279, 17280, 17281, 17282, 17283, 17284, 17285, 15861, 15818, 15820, 15819, 15862, 17951, 17953, 17955, 17957, 15850, 15851,
    17950, 17952, 17954, 17956, 14026, 14057, 14034, 14034, 14045, 14042, 14027, 14027, 14026, 14026, 14026, 14026, 14026, 14018, 14057, 14057, 14057, 14057, 14057, 14057, 14057,
    14034, 14034, 14034, 14057, 14057, 14057, 14034, 14034, 14056, 14056, 14031, 14031, 14048, 14047, 14195, 14198, 14198, 14197, 14197, 14197, 14196, 14196, 14196, 14196, 17958,
    15836, 17959, 15838, 17960, 17961, 15810, 15806, 15807, 15808, 15803, 15809, 15804, 15812, 15811, 15800, 15802, 15801, 15805, 15813, 15814, 14034, 14034, 15859, 15860, 15863,
    15854, 15858, 15857, 15855, 15852, 15856, 15853, 14031, 14031, 17962, 14195, 14195, 14195, 14195, 14195, 14195, 14195, 14195, 14195, 14195, 17430, 17431, 17432, 17470, 17471,
    17472, 17580, 17581, 17582, 17520, 17521, 17522, 17523, 17524, 17525, 17526, 17300, 17301, 17330, 17331, 17360, 17361, 17362, 17390, 17391, 17392, 17393, 17701, 17700, 17760,
    17716, 17718, 17720, 17718, 17720, 15520, 15521, 17608, 17600, 17601, 17602, 17603, 17604, 17605, 17606, 17607, 18566, 14199, 14200, 14201, 14202, 14203, 14204, 14205, 14206,
    14207, 14208, 14209, 14210, 14211, 14212, 14213, 14214, 14215, 14216, 14217, 14218, 14219, 14220, 14221, 14222, 14223, 14224, 14225, 14226, 14227, 14228, 14229, 14230, 14231,
    14232, 14233, 14234, 14235, 14236, 15740, 15741, 15742, 15753, 15746, 15748, 15745, 15746, 15761, 15759, 15750, 15751, 15747, 15754, 15755, 15756, 15757, 15748, 15751, 15752,
    15755, 15756, 15757, 15742, 15760, 15743, 15758, 15741, 15747, 15751, 15753, 15740, 15749, 15744, 15743, 17656, 17657, 17652, 17653, 17652, 17653, 17654, 17655, 17642, 17643,
    17642, 17643, 17642, 17643, 17644, 17645, 17646, 17647, 17644, 17645, 17646, 17647, 17646, 17647, 17644, 17645, 17646, 17647, 17648, 17649, 17648, 17649, 17648, 17649, 17648,
    17649, 17648, 17649, 17648, 17649, 17648, 17649, 17648, 17649, 17648, 17649, 17648, 17649, 17648, 17649, 17644, 17645, 17646, 17647, 17644, 17645, 17646, 17647, 17644, 17645,
    17646, 17647, 17644, 17645, 17646, 17647, 17644, 17645, 17646, 17647, 17644, 17645, 17646, 17647, 17644, 17645, 17646, 17647, 17644, 17645, 17646, 17647, 17644, 17645, 17646,
    17647, 17644, 17645, 17646, 17647, 17644, 17645, 17646, 17647, 17644, 17645, 17646, 17647, 17644, 17645, 17646, 17647, 17644, 17645, 17646, 17647, 17644, 17645, 17646, 17647,
    17646, 17647, 17644, 17645, 17646, 17647, 17644, 17645, 17646, 17647, 17640, 17641, 17640, 17641, 17640, 17641, 17640, 17641, 17640, 17641, 17640, 17641, 17640, 17641, 17640,
    17641, 17640, 17641, 17640, 17641, 17640, 17641, 17640, 17641, 17640, 17641, 17640, 17641, 17640, 17641, 17640, 17641, 17640, 17641, 17640, 17641, 17640, 17641, 17640, 17641,
    17640, 17641, 17640, 17641, 17640, 17641, 17640, 17641, 17640, 17641, 17640, 17641, 17640, 17641, 17640, 17641, 17640, 17641, 17640, 17641, 17640, 17641, 17640, 17641, 17640,
    17641, 17640, 17641, 17640, 17641, 17640, 17641, 17640, 17641, 17640, 17641, 17640, 17641, 17650, 17651, 17658, 17659, 17650, 17651, 17652, 17653, 17658, 17659, 17652, 17653,
    17650, 17651, 17652, 17653, 17650, 17651, 17644, 17645, 17646, 17647, 17654, 17655, 17658, 17659, 17620, 17621, 14237, 14238, 14239, 14240, 14241, 14242, 14243, 14244, 14245,
    14246, 14247, 14248, 14249, 14250, 14251, 14252, 14253, 14254, 14255, 14256, 14257, 14258, 14259, 14260, 14261, 14262, 14263, 14264, 14265, 14266, 14267, 14268, 14269, 14270,
    14271, 14272, 14273, 14274, 14275, 14276, 14277, 14278, 14279, 14280, 14281, 14282, 14283, 14284, 14285, 14286, 14287, 14288, 14289, 14290, 14291, 14292, 14293, 14294, 14295,
    14296, 14297, 14298, 14299, 14300, 14301, 14302, 14303, 14304, 14305, 14306, 14307, 14308, 14309, 14310, 14311, 14312, 14313, 14314, 14315, 14316, 14317, 14318, 14319, 14320,
    14321, 14322, 14323, 14324, 14325, 14326, 14327, 14328, 14329, 14330, 14331, 14332, 14333, 14334, 14335, 14336, 14337, 14338, 14339, 14340, 14341, 14342, 14343, 14344, 14345,
    14346, 14347, 14348, 14349, 14350, 14351, 14352, 14353, 14354, 14355, 14356, 14357, 14358, 14360, 14361, 14362, 14363, 14364, 14365, 14366, 14367, 14368, 14369, 14370, 14371,
    14372, 14373, 14374, 14375, 14376, 14377, 14378, 14379, 14380, 14381, 14382, 14383, 14384, 14385, 14386, 14387, 14388, 14389, 14390, 14391, 14392, 14393, 14394, 14395, 14396,
    14397, 14398, 14399, 14400, 14401, 14402, 14403, 14404, 14405, 14406, 14407, 14408, 14409, 14410, 14411, 14412, 14413, 14414, 14415, 14416, 14417, 14418, 14419, 14420, 14421,
    14422, 14423, 14424, 14425, 14426, 14427, 14428, 14429, 14430, 14431, 14432, 14433, 14434, 14435, 14436, 14437, 14438, 14439, 14440, 14441, 14442, 14443, 14444, 14445, 14446,
    14447, 14448, 14449, 14450, 14451, 14452, 14453, 14454, 14455, 14456, 14457, 14458, 14459, 14460, 14461, 14462, 14463, 14464, 14465, 14466, 14467, 14468, 14469, 14470, 14471,
    14472, 14473, 14474, 14475, 14476, 14477, 14478, 14479, 14480, 14481, 14482, 14483, 14484, 14485, 14486, 14487, 14488, 14489, 14490, 14491, 14492, 14493, 14494, 14495, 14496,
    14497, 14498, 14499, 14500, 14501, 14502, 14503, 14504, 14505, 14506, 14507, 14508, 14509, 14510, 14511, 14512, 14513, 14514, 14515, 14516, 14517, 14518, 14519, 14520, 14521,
    14522, 14523, 14524, 14525, 14526, 14527, 14528, 14530, 14531, 14532, 14533, 14534, 14535, 14536, 14537, 14538, 14539, 14540, 14541, 14542, 14543, 14544, 14545, 14546, 14547,
    14548, 14549, 14550, 14551, 14552, 14553, 14554, 14555, 14556, 14557, 14558, 14559, 14560, 14561, 14562, 14563, 14564, 14565, 14566, 14567, 14568, 14569, 14570, 14571, 14572,
    14573, 14574, 14575, 14576, 14577, 14578, 14579, 15902, 15903, 15904, 15905, 15906, 15907, 15908, 15909, 15910, 15911, 15912, 15913, 15914, 15915, 15916, 15917, 15918, 15919,
    14580, 14581, 14582, 14583, 14584, 14585, 14586, 14587, 14588, 14589, 14590, 14591, 14592, 14593, 14594, 14595, 14596, 14597, 14598, 14599, 14600, 14601, 14602, 14603, 14604,
    14605, 14606, 14607, 14608, 14609, 14610, 14611, 14612, 14613, 14614, 14615, 14616, 14617, 14618, 14619, 14620, 14621, 14622, 14623, 14624, 14625, 14626, 14627, 14628, 14629,
    14630, 14631, 14632, 14633, 14634, 14635, 14636, 14637, 14638, 14639, 14640, 14641, 14642, 14643, 14644, 14645, 14646, 14647, 14648, 14649, 14650, 14651, 14652, 14653, 14654,
    14655, 14656, 14657, 14658, 14659, 14660, 14661, 14662, 14663, 14664, 14665, 14666, 14667, 14668, 14669, 14670, 14671, 14672, 14673, 14674, 14675, 14676, 14677, 14678, 14679,
    14680, 14681, 14682, 14683, 14684, 14685, 14686, 14687, 14688, 14689, 14690, 14691, 14692, 14693, 14694, 14695, 14696, 14697, 14698, 14699, 14700, 14701, 14702, 14703, 14704,
    14705, 14706, 14707, 14708, 14709, 14710, 14711, 14712, 14713, 14714, 14715, 14716, 14717, 14718, 14719, 14720, 14721, 14722, 14723, 14724, 14725, 14726, 14727, 14728, 14733,
    14734, 14735, 14736, 14737, 14738, 14739, 14740, 14741, 14742, 14743, 14744, 14745, 14746, 14747, 14748, 14749, 14750, 14751, 14752, 14753, 14754, 14755, 14756, 14757, 14758,
    14759, 14760, 14761, 14762, 14763, 14764, 14765, 14766, 14767, 14768, 14769, 14770, 14771, 14772, 14773, 14774, 14775, 14776, 14777, 14778, 14779, 14780, 14781, 14782, 14783,
    14784, 14785, 14786, 14787, 14788, 14789, 14790, 14791, 14792, 14793, 14794, 14795, 14796, 14797, 14798, 14799, 14800, 14801, 14802, 14803, 14804, 14805, 14806, 14807, 14808,
    14809, 14810, 14811, 14812, 14813, 14814, 14815, 14816, 14817, 14818, 14819, 14820, 14821, 14822, 14823, 14824, 14825, 14826, 14827, 14828, 14829, 14830, 14831, 14832, 14833,
    14834, 14835, 14836, 14837, 14838, 14839, 14840, 14841, 14842, 14843, 14844, 14845, 14846, 14847, 14848, 14849, 14850, 14851, 14852, 14853, 14854, 14855, 14856, 14857, 14858,
    14859, 14860, 14861, 14862, 15922, 15923, 15924, 15925, 15926, 15927, 15928, 15929, 15930, 14863, 14864, 14865, 14866, 14867, 14868, 14869, 14870, 14871, 14872, 14873, 14874,
    14875, 14876, 14877, 14878, 14879, 14880, 14881, 14882, 14883, 14884, 14885, 14886, 14887, 14888, 14889, 14890, 14891, 14892, 15947, 15948, 15949, 15950, 15952, 15953, 15954,
    15955, 15956, 15957, 15958, 15959, 15960, 15961, 15962, 15963, 18351, 18348, 18349, 18352, 18353, 18354, 18355, 15964, 15965, 15966, 18399, 18396, 18397, 18400, 18401, 18402,
    18403, 1707, 1706, 17640, 17641, 17640, 17641, 17644, 17645, 17646, 17647, 17646, 17647, 17644, 17645, 17640, 17641, 17640, 17641, 17642, 17643, 17658, 17659, 17650, 17651,
    17652, 17653, 17654, 17655, 17652, 17653, 17656, 17657
};
new const EditorMapaLodIC[EDITOR_MAPA_TOTAL] = {
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, 3759, -1, 3761, -1, 3763, -1, 3765, -1, 3767, -1, 3769, -1, 3771, -1, 3773, -1, 3775,
    -1, 3777, -1, 3779, -1, 3781, -1, 3783, -1, 3785, -1, 3787, -1, 3789, -1, 3791, -1, 3793, -1, 3795, -1, 3797, -1, 3799, -1,
    3801, -1, 3803, -1, 3805, -1, 3807, -1, 3809, -1, 3811, -1, 3813, -1, 3815, -1, 3817, -1, 3819, -1, 3821, -1, 3823, -1, 3825,
    -1, 3827, -1, 3829, -1, 3831, -1, 3833, -1, 3835, -1, 3837, -1, 3839, -1, 3841, -1, 3843, -1, 3845, -1, 3847, -1, 3849, -1,
    3851, -1, 3853, -1, 3855, -1, 3857, -1, 3859, -1, 3861, -1, 3863, -1, 3865, -1, 3867, -1, 3869, -1, 3871, -1, 3873, -1, 3875,
    -1, 3877, -1, 3879, -1, 3881, -1, 3883, -1, 3885, -1, 3887, -1, 3889, -1, 3891, -1, 3893, -1, 3895, -1, 3897, -1, 3899, -1,
    3901, -1, 3903, -1, 3905, -1, 3907, -1, 3909, -1, 3911, -1, 3913, -1, 3915, -1, 3917, -1, 3919, -1, 3921, -1, 3923, -1, 3925,
    -1, 3927, -1, 3929, -1, 3931, -1, 3933, -1, 3935, -1, 3937, -1, 3939, -1, 3941, -1, 3943, -1, 3945, -1, 3947, -1, 3949, -1,
    3951, -1, 3953, -1, 3955, -1, 3957, -1, 3959, -1, 3961, -1, 3963, -1, 3965, -1, 3967, -1, 3969, -1, 3971, -1, 3973, -1, 3975,
    -1, 3977, -1, 3979, -1, 3981, -1, 3983, -1, 3985, -1, 3987, -1, 3989, -1, 3991, -1, 3993, -1, 3995, -1, 3997, -1, 3999, -1,
    4001, -1, 4003, -1, 4005, -1, 4007, -1, 4009, -1, 4011, -1, 4013, -1, 4015, -1, 4017, -1, 4019, -1, 4021, -1, 4023, -1, 4025,
    -1, 4027, -1, 4029, -1, 4031, -1, 4033, -1, 4035, -1, 4037, -1, 4039, -1, 4041, -1, 4043, -1, 4045, -1, 4047, -1, 4049, -1,
    4051, -1, 4053, -1, 4055, -1, 4057, -1, 4059, -1, 4061, -1, 4063, -1, 4065, -1, 4067, -1, 4069, -1, 4071, -1, 4073, -1, 4075,
    -1, 4077, -1, 4079, -1, 4081, -1, 4083, -1, 4085, -1, 4087, -1, 4089, -1, 4091, -1, 4093, -1, 4095, -1, 4097, -1, 4099, -1,
    4101, -1, 4103, -1, 4105, -1, 4107, -1, 4109, -1, 4111, -1, 4113, -1, 4115, -1, 4117, -1, 4119, -1, 4121, -1, 4123, -1, 4125,
    -1, 4127, -1, 4129, -1, 4131, -1, 4133, -1, 4135, -1, 4137, -1, 4139, -1, 4141, -1, 4143, -1, 4145, -1, 4147, -1, 4149, -1,
    4151, -1, 4153, -1, 4155, -1, 4157, -1, 4159, -1, 4161, -1, 4163, -1, 4165, -1, 4167, -1, 4169, -1, 4171, -1, 4173, -1, 4175,
    -1, 4177, -1, 4179, -1, 4181, -1, 4183, -1, 4185, -1, 4187, -1, 4189, -1, 4191, -1, 4193, -1, 4195, -1, 4197, -1, 4199, -1,
    4201, -1, 4203, -1, 4205, -1, 4207, -1, 4209, -1, 4211, -1, 4213, -1, 4215, -1, 4217, -1, 4219, -1, 4221, -1, 4223, -1, 4225,
    -1, 4227, -1, 4229, -1, 4231, -1, 4233, -1, 4235, -1, 4237, -1, 4239, -1, 4241, -1, 4243, -1, 4245, -1, -1, -1, 4249, -1,
    4251, -1, 4253, -1, 4255, -1, 4257, -1, 4259, -1, 4261, -1, 4263, -1, 4265, -1, 4267, -1, 4269, -1, 4271, -1, 4273, -1, 4275,
    -1, 4277, -1, 4279, -1, 4281, -1, 4283, -1, 4285, -1, 4287, -1, 4289, -1, 4291, -1, 4293, -1, 4295, -1, 4297, -1, 4299, -1,
    4301, -1, 4303, -1, 4305, -1, 4307, -1, 4309, -1, 4311, -1, 4313, -1, 4315, -1, 4317, -1, 4319, -1, 4321, -1, 4323, -1, 4325,
    -1, 4327, -1, 4329, -1, 4331, -1, 4333, -1, 4335, -1, 4337, -1, 4339, -1, 4341, -1, 4343, -1, 4345, -1, 4347, -1, 4349, -1,
    4351, -1, 4353, -1, 4355, -1, 4357, -1, 4359, -1, 4361, -1, 4363, -1, 4365, -1, 4367, -1, 4369, -1, 4371, -1, 4373, -1, 4375,
    -1, 4377, -1, 4379, -1, 4381, -1, 4383, -1, 4385, -1, 4387, -1, 4389, -1, 4391, -1, 4393, -1, 4395, -1, 4397, -1, 4399, -1,
    4401, -1, 4403, -1, 4405, -1, 4407, -1, 4409, -1, 4411, -1, 4413, -1, 4415, -1, 4417, -1, 4419, -1, 4421, -1, 4423, -1, 4425,
    -1, 4427, -1, 4429, -1, 4431, -1, 4433, -1, 4435, -1, 4437, -1, 4439, -1, 4441, -1, 4443, -1, 4445, -1, 4447, -1, 4449, -1,
    4451, -1, 4453, -1, 4455, -1, 4457, -1, 4459, -1, 4461, -1, 4463, -1, 4465, -1, 4467, -1, 4469, -1, 4471, -1, 4473, -1, 4475,
    -1, 4477, -1, 4479, -1, 4481, -1, 4483, -1, 4485, -1, 4487, -1, 4489, -1, 4491, -1, 4493, -1, 4495, -1, 4497, -1, 4499, -1,
    4501, -1, 4503, -1, 4505, -1, 4507, -1, 4509, -1, 4511, -1, 4513, -1, 4515, -1, 4517, -1, 4519, -1, 4521, -1, 4523, -1, 4525,
    -1, 4527, -1, 4529, -1, 4531, -1, 4533, -1, 4535, -1, 4537, -1, 4539, -1, 4541, -1, 4543, -1, 4545, -1, 4547, -1, 4549, -1,
    4551, -1, 4553, -1, 4555, -1, 4557, -1, 4559, -1, 4561, -1, 4563, -1, 4565, -1, 4567, -1, 4569, -1, 4571, -1, 4573, -1, 4575,
    -1, 4577, -1, 4579, -1, 4581, -1, 4583, -1, 4585, -1, 4587, -1, 4589, -1, 4591, -1, 4593, -1, 4595, -1, 4597, -1, 4599, -1,
    4601, -1, 4603, -1, 4605, -1, 4607, -1, 4609, -1, 4611, -1, 4613, -1, 4615, -1, 4617, -1, 4619, -1, 4621, -1, 4623, -1, 4625,
    -1, 4627, -1, 4629, -1, 4631, -1, 4633, -1, 4635, -1, 4637, -1, 4639, -1, 4641, -1, 4643, -1, 4645, -1, 4647, -1, 4649, -1,
    4651, -1, 4653, -1, 4655, -1, 4657, -1, 4659, -1, 4661, -1, 4663, -1, 4665, -1, 4667, -1, 4669, -1, 4671, -1, 4673, -1, 4675,
    -1, 4677, -1, 4679, -1, 4681, -1, 4683, -1, 4685, -1, 4687, -1, 4689, -1, 4691, -1, 4693, -1, 4695, -1, 4697, -1, 4699, -1,
    4701, -1, 4703, -1, 4705, -1, 4707, -1, 4709, -1, 4711, -1, 4713, -1, 4715, -1, 4717, -1, 4719, -1, 4721, -1, 4723, -1, 4725,
    -1, 4727, -1, 4729, -1, 4731, -1, 4733, -1, 4735, -1, 4737, -1, 4739, -1, 4741, -1, 4743, -1, 4745, -1, 4747, -1, 4749, -1,
    4751, -1, 4753, -1, 4755, -1, 4757, -1, 4759, -1, 4761, -1, 4763, -1, 4765, -1, 4767, -1, 4769, -1, 4771, -1, 4773, -1, 4775,
    -1, 4777, -1, 4779, -1, 4781, -1, 4783, -1, 4785, -1, 4787, -1, 4789, -1, 4791, -1, 4793, -1, 4795, -1, 4797, -1, 4799, -1,
    4801, -1, 4803, -1, 4805, -1, 4807, -1, 4809, -1, 4811, -1, 4813, -1, 4815, -1, 4817, -1, 4819, -1, 4821, -1, 4823, -1, 4825,
    -1, 4827, -1, 4829, -1, 4831, -1, 4833, -1, 4835, -1, 4837, -1, 4839, -1, 4841, -1, 4843, -1, 4845, -1, 4847, -1, 4849, -1,
    4851, -1, 4853, -1, 4855, -1, 4857, -1, 4859, -1, 4861, -1, 4863, -1, 4865, -1, 4867, -1, 4869, -1, 4871, -1, 4873, -1, 4875,
    -1, 4877, -1, 4879, -1, 4881, -1, 4883, -1, 4885, -1, 4887, -1, 4889, -1, 4891, -1, 4893, -1, 4895, -1, 4897, -1, 4899, -1,
    4901, -1, 4903, -1, 4905, -1, 4907, -1, 4909, -1, 4911, -1, 4913, -1, 4915, -1, 4917, -1, 4919, -1, 4921, -1, 4923, -1, 4925,
    -1, 4927, -1, 4929, -1, 4931, -1, 4933, -1, 4935, -1, 4937, -1, 4939, -1, 4941, -1, 4943, -1, 4945, -1, 4947, -1, 4949, -1,
    4951, -1, 4953, -1, 4955, -1, 4957, -1, 4959, -1, 4961, -1, 4963, -1, 4965, -1, 4967, -1, 4969, -1, 4971, -1, 4973, -1, 4975,
    -1, 4977, -1, 4979, -1, 4981, -1, 4983, -1, 4985, -1, 4987, -1, 4989, -1, 4991, -1, 4993, -1, 4995, -1, 4997, -1, 4999, -1,
    5001, -1, 5003, -1, 5005, -1, 5007, -1, 5009, -1, 5011, -1, 5013, -1, 5015, -1, 5017, -1, 5019, -1, 5021, -1, 5023, -1, 5025,
    -1, 5027, -1, 5029, -1, 5031, -1, 5033, -1, 5035, -1, 5037, -1, 5039, -1, 5041, -1, 5043, -1, 5045, -1, 5047, -1, 5049, -1,
    5051, -1, 5053, -1, 5055, -1, 5057, -1, 5059, -1, 5061, -1, 5063, -1, 5065, -1, 5067, -1, 5069, -1, 5071, -1, 5073, -1, 5075,
    -1, 5077, -1, 5079, -1, 5081, -1, 5083, -1, 5085, -1, 5087, -1, 5089, -1, 5091, -1, 5093, -1, 5095, -1, 5097, -1, 5099, -1,
    5101, -1, 5103, -1, 5105, -1, 5107, -1, 5109, -1, 5111, -1, 5113, -1, 5115, -1, 5117, -1, 5119, -1, 5121, -1, 5123, -1, 5125,
    -1, 5127, -1, 5129, -1, 5131, -1, 5133, -1, 5135, -1, 5137, -1, 5139, -1, 5141, -1, 5143, -1, 5145, -1, 5147, -1, 5149, -1,
    5151, -1, 5153, -1, 5155, -1, 5157, -1, 5159, -1, 5161, -1, 5163, -1, 5165, -1, 5167, -1, 5169, -1, 5171, -1, 5173, -1, 5175,
    -1, 5177, -1, 5179, -1, 5181, -1, 5183, -1, 5185, -1, 5187, -1, 5189, -1, 5191, -1, 5193, -1, 5195, -1, 5197, -1, 5199, -1,
    5201, -1, 5203, -1, 5205, -1, 5207, -1, 5209, -1, 5211, -1, 5213, -1, 5215, -1, 5217, -1, 5219, -1, 5221, -1, 5223, -1, 5225,
    -1, 5227, -1, 5229, -1, 5231, -1, 5233, -1, 5235, -1, 5237, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 5621, -1, 5623, -1, 5625,
    -1, 5627, -1, 5629, -1, 5631, -1, 5633, -1, 5635, -1, 5637, -1, 5639, -1, 5641, -1, 5643, -1, 5645, -1, 5647, -1, 5649, -1,
    5651, -1, 5653, -1, 5655, -1, 5657, -1, 5659, -1, 5661, -1, 5663, -1, 5665, -1, 5667, -1, 5669, -1, 5671, -1, 5673, -1, 5675,
    -1, 5677, -1, 5679, -1, 5681, -1, 5683, -1, 5685, -1, 5687, -1, 5689, -1, 5691, -1, 5693, -1, 5695, -1, 5697, -1, 5699, -1,
    5701, -1, 5703, -1, 5705, -1, 5707, -1, 5709, -1, 5711, -1, 5713, -1, 5715, -1, 5717, -1, 5719, -1, 5721, -1, 5723, -1, 5725,
    -1, 5727, -1, 5729, -1, 5731, -1, 5733, -1, 5735, -1, 5737, -1, 5739, -1, 5741, -1, 5743, -1, 5745, -1, 5747, -1, 5749, -1,
    5751, -1, 5753, -1, 5755, -1, 5757, -1, 5759, -1, 5761, -1, 5763, -1, 5765, -1, 5767, -1, 5769, -1, 5771, -1, 5773, -1, 5775,
    -1, 5777, -1, 5779, -1, 5781, -1, 5783, -1, 5785, -1, 5787, -1, 5789, -1, 5791, -1, 5793, -1, 5795, -1, 5797, -1, 5799, -1,
    5801, -1, 5803, -1, 5805, -1, 5807, -1, 5809, -1, 5811, -1, 5813, -1, 5815, -1, 5817, -1, 5819, -1, 5821, -1, 5823, -1, 5825,
    -1, 5827, -1, 5829, -1, 5831, -1, 5833, -1, 5835, -1, 5837, -1, 5839, -1, 5841, -1, 5843, -1, 5845, -1, 5847, -1, 5849, -1,
    5851, -1, 5853, -1, 5855, -1, 5857, -1, 5859, -1, 5861, -1, 5863, -1, 5865, -1, 5867, -1, 5869, -1, 5871, -1, 5873, -1, 5875,
    -1, 5877, -1, 5879, -1, 5881, -1, 5883, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, 5904, 5904, 5904, 5904, 5904, 5904, 5904, 5904, 5904, 5904, 5903, 5903, 5904, 5904, 5904, 5904, 5904, 5904,
    5904, 5903, 5905, 5903, 5903, 5905, 5903, 5906, 5903, 5904, 5906, 5904, 5904, 5905, 5905, 5905, 5906, 5905, 5906, 5906, 5906, 5905, 5905, 5905, 5905,
    5904, 5904, 5903, 5904, 5904, 5905, 5903, 5906, 5905, 5906, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 5964, -1,
    5969, 5970, 5971, 5972, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 5965, 5966, 5967, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, 5968, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 6097, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, 6107, 6107, 6107, 6107, 6107, 6107, 6107, 6107, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 7109, -1, -1, -1, -1, -1, -1, -1, -1, -1, 7119, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
    -1, -1, -1, -1, -1, -1, -1, -1
};
new const EditorMapaBloqueadoIC[EDITOR_MAPA_TOTAL] = {
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0,
    1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1,
    0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0,
    1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1,
    0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0,
    1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1,
    0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0,
    1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1,
    0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0,
    1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1,
    0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0,
    1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1,
    0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0,
    1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1,
    0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0,
    1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1,
    0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0,
    1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1,
    0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0,
    1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 0, 0, 1,
    0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0,
    1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1,
    0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0,
    1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1,
    0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0,
    1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1,
    0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0,
    1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1,
    0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0,
    1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1,
    0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0,
    1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1,
    0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0,
    1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1,
    0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0,
    1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1,
    0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0,
    1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1,
    0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0,
    1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1,
    0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0,
    1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1,
    0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0,
    1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1,
    0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0,
    1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1,
    0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0,
    1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1,
    0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0,
    1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1,
    0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0,
    1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1,
    0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0,
    1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1,
    0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0,
    1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1,
    0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0,
    1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1,
    0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0,
    1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 1, 0,
    1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1,
    0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0,
    1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1,
    0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0,
    1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1,
    0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0,
    1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1,
    0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0,
    1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1,
    0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0,
    1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0,
    1, 1, 1, 1, 1, 1, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0
};

new DB:EditorMapaDB;
new bool:EditorMapaDBOk;
new bool:EditorMapaRemovidoIC[EDITOR_MAPA_TOTAL];
new EditorMapaQtdOffIC;
new EditorMapaPendenteIC[MAX_PLAYERS]; // indice+1; zero = nenhum
new EditorMapaChamadasIC[MAX_PLAYERS]; // quota por jogador ate reconectar

stock EditorMapaExecutarSQLIC(const sql[])
{
    if(!EditorMapaDBOk) return 0;
    new DBResult:r = db_query(EditorMapaDB, sql);
    if(!r) return 0;
    db_free_result(r);
    return 1;
}
stock EditorMapaIniciarBancoIC()
{
    EditorMapaDBOk = false;
    EditorMapaDB = db_open("imperio_editor_mapa.db");
    if(!EditorMapaDB) return 0;
    EditorMapaDBOk = true;
    if(!EditorMapaExecutarSQLIC("CREATE TABLE IF NOT EXISTS meta (id INTEGER PRIMARY KEY, hash TEXT NOT NULL)")) {EditorMapaDBOk=false;return 0;}
    if(!EditorMapaExecutarSQLIC("CREATE TABLE IF NOT EXISTS removidos (idx INTEGER PRIMARY KEY)")) {EditorMapaDBOk=false;return 0;}
    if(!EditorMapaExecutarSQLIC("INSERT OR IGNORE INTO meta (id, hash) VALUES (1, '"EDITOR_MAPA_HASH"')")) {EditorMapaDBOk=false;return 0;}
    new DBResult:r=db_query(EditorMapaDB,"SELECT hash FROM meta WHERE id = 1");
    if(!r) {EditorMapaDBOk=false;return 0;}
    new hash[65];
    if(db_num_rows(r)!=1) {db_free_result(r);EditorMapaDBOk=false;return 0;}
    db_get_field(r,0,hash,sizeof(hash));db_free_result(r);
    if(strcmp(hash,EDITOR_MAPA_HASH)) {EditorMapaDBOk=false;print("[EDITOR] Banco pertence a outro catalogo; remocoes desativadas.");return 0;}
    r=db_query(EditorMapaDB,"SELECT idx FROM removidos");
    if(!r) {EditorMapaDBOk=false;return 0;}
    new s[20];EditorMapaQtdOffIC=0;
    for(new i=0,n=db_num_rows(r);i<n;i++)
    {
        db_get_field(r,0,s,sizeof(s));new indice=strval(s);
        if(indice<0 || indice>=EDITOR_MAPA_TOTAL) {db_free_result(r);EditorMapaDBOk=false;return 0;}
        if(!EditorMapaRemovidoIC[indice]) {EditorMapaRemovidoIC[indice]=true;EditorMapaQtdOffIC++;}
        db_next_row(r);
    }
    db_free_result(r);
    if(EditorMapaQtdOffIC>EDITOR_MAPA_LIMITE_OFF) {EditorMapaDBOk=false;return 0;}
    return 1;
}
stock EditorMapaLimparPendenteIC(playerid) {EditorMapaPendenteIC[playerid]=0;return 1;}
stock EditorMapaFecharBancoIC() {if(EditorMapaDB) db_close(EditorMapaDB);EditorMapaDB=DB:0;EditorMapaDBOk=false;return 1;}
stock EditorMapaAplicarUmIC(playerid,indice)
{
    new ok=RemoveBuildingForPlayer(playerid,EditorMapaModelIC[indice],EditorMapaPosIC[indice][0],EditorMapaPosIC[indice][1],EditorMapaPosIC[indice][2],0.25);
    if(ok) EditorMapaChamadasIC[playerid]++;
    return ok;
}
stock EditorMapaAplicarPlayerIC(playerid)
{
    if(!EditorMapaDBOk) return 0;
    EditorMapaChamadasIC[playerid]=0;
    for(new i=0;i<EDITOR_MAPA_TOTAL;i++) if(EditorMapaRemovidoIC[i]) EditorMapaAplicarUmIC(playerid,i);
    return 1;
}
stock EditorMapaPodeRemoverIC(playerid,indice)
{
    if(!EditorMapaPodeUsarIC(playerid)) return 0;
    if(!EditorMapaDBOk || indice<0 || indice>=EDITOR_MAPA_TOTAL) return 0;
    if(EditorMapaIntIC[indice]!=0 || EditorMapaBloqueadoIC[indice] || EditorMapaRemovidoIC[indice]) return 0;
    new lod=EditorMapaLodIC[indice],n=1;
    if(lod>=0 && !EditorMapaRemovidoIC[lod]) n++;
    if(EditorMapaQtdOffIC+n>EDITOR_MAPA_LIMITE_OFF) return 0;
    for(new p=0;p<MAX_PLAYERS;p++) if(IsPlayerConnected(p) && EditorMapaChamadasIC[p]+n>EDITOR_MAPA_LIMITE_OFF) return 0;
    return 1;
}
stock EditorMapaRemoverConfirmadoIC(playerid,indice)
{
    if(!EditorMapaPodeRemoverIC(playerid,indice)) return SCM(playerid,-1,"[EDITOR] Remocao indisponivel: estado, permissao, LOD ou limite.");
    new lod=EditorMapaLodIC[indice],bool:addLod=(lod>=0 && !EditorMapaRemovidoIC[lod]),sql[160];
    if(!EditorMapaExecutarSQLIC("BEGIN IMMEDIATE TRANSACTION")) return SCM(playerid,-1,"[EDITOR] Falha ao iniciar gravacao. Nada foi removido.");
    format(sql,sizeof(sql),"INSERT INTO removidos (idx) VALUES (%d)",indice);
    if(!EditorMapaExecutarSQLIC(sql)) {EditorMapaExecutarSQLIC("ROLLBACK");return SCM(playerid,-1,"[EDITOR] Falha ao gravar. Nada foi removido.");}
    if(addLod)
    {
        format(sql,sizeof(sql),"INSERT INTO removidos (idx) VALUES (%d)",lod);
        if(!EditorMapaExecutarSQLIC(sql)) {EditorMapaExecutarSQLIC("ROLLBACK");return SCM(playerid,-1,"[EDITOR] Falha ao gravar LOD. Nada foi removido.");}
    }
    if(!EditorMapaExecutarSQLIC("COMMIT")) {EditorMapaExecutarSQLIC("ROLLBACK");return SCM(playerid,-1,"[EDITOR] Falha ao confirmar gravacao. Nada foi removido.");}
    EditorMapaRemovidoIC[indice]=true;EditorMapaQtdOffIC++;
    if(addLod) {EditorMapaRemovidoIC[lod]=true;EditorMapaQtdOffIC++;}
    for(new p=0;p<MAX_PLAYERS;p++) if(IsPlayerConnected(p))
    {
        EditorMapaAplicarUmIC(p,indice);
        if(addLod) EditorMapaAplicarUmIC(p,lod);
    }
    return SCM(playerid,-1,"[EDITOR] Remocao gravada. Verifique o resultado no jogo.");
}
CMD:edmap_delete(playerid,params[])
{
    if(!EditorMapaPodeUsarIC(playerid)) return SCM(playerid,-1,"[EDITOR] Apenas administradores logados.");
    new indice;
    if(sscanf(params,"d",indice) || !EditorMapaPodeRemoverIC(playerid,indice))
        return SCM(playerid,-1,"[EDITOR] Remocao indisponivel: estado, permissao, LOD ou limite.");
    EditorMapaPendenteIC[playerid]=indice+1;
    new texto[200];format(texto,sizeof(texto),"Remover permanentemente o modelo %d (item %d)?\nConfira que voce esta no objeto correto.\nOutras partes ou a colisao podem nao ser removidas.",EditorMapaModelIC[indice],indice);
    ShowPlayerDialog(playerid,EDITOR_MAPA_D_CONFIRMA,DIALOG_STYLE_MSGBOX,"CONFIRMAR REMOCAO",texto,"Remover","Cancelar");
    return 1;
}
stock EditorMapaRespostaIC(playerid,response)
{
    new indice=EditorMapaPendenteIC[playerid]-1;EditorMapaPendenteIC[playerid]=0;
    if(response) return EditorMapaRemoverConfirmadoIC(playerid,indice);
    return 1;
}

// Lixeira para remocoes criadas neste editor. Admin logado, sem confiar no APK.
stock EditorMapaAbrirIC(playerid)
{
    if(!EditorMapaPodeUsarIC(playerid) || !EditorMapaDBOk) return 0;
    // Maximo 250 inteiros; bem abaixo do limite de bytes do dialogo SA-MP.
    new dados[1800] = "editor_mapa|2|[", parte[12], bool:primeiro=true;
    for(new i=0;i<EDITOR_MAPA_TOTAL;i++)
    {
        // IDs auxiliares de LOD nao aparecem como itens na lixeira.
        if(EditorMapaRemovidoIC[i] && EditorMapaIntIC[i]==0 && !EditorMapaBloqueadoIC[i])
        {
            format(parte,sizeof(parte),"%s%d",primeiro ? "" : ",",i);
            if(strlen(dados)+strlen(parte)+2>=sizeof(dados)) return SCM(playerid,-1,"[EDITOR] Lixeira excede limite de dados.");
            strcat(dados,parte);primeiro=false;
        }
    }
    strcat(dados,"]");
    ShowPlayerDialog(playerid,9493,DIALOG_STYLE_MSGBOX,"IMPERIO_EDITOR_MAPA",dados,"","Fechar");
    return 1;
}

stock EditorMapaRestaurarIC(playerid,indice)
{
    if(!EditorMapaPodeUsarIC(playerid)) return SCM(playerid,-1,"[EDITOR] Apenas administradores logados.");
    if(!EditorMapaDBOk || indice<0 || indice>=EDITOR_MAPA_TOTAL) return SCM(playerid,-1,"[EDITOR] ID invalido.");
    if(EditorMapaIntIC[indice]!=0 || EditorMapaBloqueadoIC[indice] || !EditorMapaRemovidoIC[indice])
        return SCM(playerid,-1,"[EDITOR] Este ID nao esta na lixeira do exterior.");
    new lod=EditorMapaLodIC[indice], bool:removeLod=(lod>=0 && EditorMapaRemovidoIC[lod]),sql[160];
    if(!EditorMapaExecutarSQLIC("BEGIN IMMEDIATE TRANSACTION")) return SCM(playerid,-1,"[EDITOR] Falha ao iniciar restauracao.");
    format(sql,sizeof(sql),"DELETE FROM removidos WHERE idx=%d",indice);
    if(!EditorMapaExecutarSQLIC(sql)) {EditorMapaExecutarSQLIC("ROLLBACK");return SCM(playerid,-1,"[EDITOR] Falha ao restaurar objeto.");}
    if(removeLod)
    {
        format(sql,sizeof(sql),"DELETE FROM removidos WHERE idx=%d",lod);
        if(!EditorMapaExecutarSQLIC(sql)) {EditorMapaExecutarSQLIC("ROLLBACK");return SCM(playerid,-1,"[EDITOR] Falha ao restaurar LOD.");}
    }
    if(!EditorMapaExecutarSQLIC("COMMIT")) {EditorMapaExecutarSQLIC("ROLLBACK");return SCM(playerid,-1,"[EDITOR] Falha ao confirmar restauracao.");}
    EditorMapaRemovidoIC[indice]=false;EditorMapaQtdOffIC--;
    if(removeLod) {EditorMapaRemovidoIC[lod]=false;EditorMapaQtdOffIC--;}
    SCM(playerid,-1,"[EDITOR] Restaurado no servidor. Os jogadores precisam reconectar para o objeto voltar a aparecer.");
    return 1;
}
CMD:restaurar(playerid,params[])
{
    if(!EditorMapaPodeUsarIC(playerid)) return SCM(playerid,-1,"[EDITOR] Apenas administradores logados.");
    new indice;
    if(sscanf(params,"d",indice)) return SCM(playerid,-1,"[EDITOR] Use /restaurar [id].");
    return EditorMapaRestaurarIC(playerid,indice);
}

// Seta individual e temporaria para o administrador. Posicoes aproximadas do DFF.
new const Float:EditorSetaOffsetIC[EDITOR_MAPA_TOTAL][3] = {
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {-1.6664, -2.8905, 2.2518},
    {-1.6036, -2.3007, 2.2555},
    {-0.3453, -0.2040, 28.2690},
    {-0.4517, -0.9128, 22.2827},
    {-0.8115, -0.7053, 16.5198},
    {-0.0105, -0.4307, 4.9421},
    {-0.5848, -0.4406, 2.4082},
    {-0.3463, -0.8202, 29.6948},
    {-0.7292, -0.7056, 8.8268},
    {-0.4032, -0.2752, 36.4665},
    {-0.7296, -0.1941, 30.4288},
    {-0.6754, -0.6586, 7.5940},
    {-0.0552, -0.8317, 30.9706},
    {-0.8276, -0.2638, 23.1421},
    {-0.1470, -0.2611, 11.3438},
    {-0.7271, -0.7234, 17.7545},
    {-0.9943, -0.9907, 24.6369},
    {-0.1683, -0.3928, 18.2958},
    {-0.5626, -0.4226, 25.1042},
    {-0.9188, -0.8913, 23.2811},
    {-0.6802, -0.0590, 2.3451},
    {-0.7688, -0.9385, 26.2280},
    {-0.4421, -0.7950, 34.1469},
    {-0.0825, -0.7464, 32.1038},
    {-0.9914, -0.2196, 26.5615},
    {-0.7133, -0.2014, 6.8917},
    {-0.6729, -0.4632, 2.6565},
    {-0.0452, -0.7680, 51.4269},
    {-0.8473, -0.2619, 40.6238},
    {-0.4170, -0.1741, 46.8573},
    {-0.1332, -0.4657, 23.7969},
    {-0.0518, -0.2406, 23.9182},
    {-0.4474, -0.0654, 31.9562},
    {-0.6586, -0.0241, 27.5864},
    {-0.9840, -0.7495, 12.2217},
    {-0.2171, -0.7074, 2.5212},
    {-0.1923, -0.8380, 1.0786},
    {-0.6548, -0.8381, 30.1191},
    {-1.7649, 12.9665, 16.6875},
    {-0.6566, -0.9983, 24.0882},
    {-0.6727, -0.6117, 26.1235},
    {-0.3682, 5.0220, 28.9734},
    {-0.6203, -0.7848, 39.6465},
    {-0.7575, -0.9367, 27.1155},
    {-0.6605, -0.1501, 3.1155},
    {-0.1922, -0.0880, 1.5226},
    {-0.5320, -0.3379, 3.0907},
    {-0.7397, -0.1747, 39.9050},
    {-0.7765, -0.1380, 4.4286},
    {-0.4587, -0.8904, 4.4286},
    {-0.1379, -0.6644, 64.8122},
    {-0.6548, -0.3394, 45.4108},
    {-0.2865, -0.0230, 60.3295},
    {-0.7540, -0.3259, 30.1844},
    {-0.2139, -0.7312, 2.1155},
    {-0.9992, -0.6957, 29.9286},
    {-0.4587, -0.5713, 58.8491},
    {-0.3889, -0.6092, 20.3295},
    {-0.1512, -0.2185, 63.4567},
    {-0.0552, -0.4163, 59.3863},
    {-0.6942, -0.9405, 33.2368},
    {-0.4556, -0.0165, 26.2531},
    {-0.1210, -0.0543, 40.2699},
    {-0.1160, -0.9003, 31.8413},
    {-0.4707, -0.7397, 25.9575},
    {-0.8344, -0.8289, 26.1533},
    {-0.0694, -0.2172, 27.1613},
    {-0.9110, -0.8518, 2.9849},
    {-0.1461, -0.6853, 2.5051},
    {-0.9921, -0.2493, 2.5754},
    {-0.1572, -0.7324, 2.2604},
    {-0.7130, -0.0685, 2.4817},
    {-0.3936, -0.0841, 2.0474},
    {-0.8009, -0.0961, 2.5364},
    {-0.2082, -0.9375, 2.2682},
    {-0.9309, -0.8540, 2.0553},
    {-0.2721, -0.2797, 4.1819},
    {-0.0000, 0.0000, 1.5000},
    {-0.7117, -0.9111, 1.7281},
    {-0.6267, -0.1791, 0.9550},
    {-0.8671, -0.5563, 1.2696},
    {-0.5681, -0.3580, 12.5810},
    {-0.6849, -0.0500, 0.9286},
    {-0.4774, -0.3298, 1.2950},
    {-0.4576, -0.4882, 12.4454},
    {-0.2362, -0.3127, 4.6534},
    {-0.2524, -0.3155, 3.9683},
    {-0.3195, -0.3576, 22.7968},
    {-0.8428, -0.9655, 2.8668},
    {-0.8536, -0.4175, 1.2555},
    {-0.5300, -0.3244, 9.4829},
    {-0.4237, -0.3739, 7.7390},
    {-1.4323, -0.2177, 2.0683},
    {-0.9883, -0.7778, 9.6901},
    {-0.3970, -0.2486, 1.6537},
    {-0.5163, -0.2493, 2.7180},
    {-0.4437, -0.4401, 1.2574},
    {-0.3211, -0.2751, 8.4444},
    {-0.5574, -0.9028, 4.3687},
    {-0.8838, -0.2599, 2.4952},
    {-0.5388, -0.3801, 1.2811},
    {-0.1752, -0.0567, 10.7377},
    {-0.2384, -0.0099, 6.1101},
    {-0.5356, -0.7846, 1.0555},
    {-0.9288, -0.0640, 1.0555},
    {-0.9308, -0.5670, 1.5212},
    {-0.0734, -0.2511, 1.0555},
    {-0.1387, -0.0108, 1.2103},
    {-0.1985, -0.6531, 13.8387},
    {-0.3467, -0.2537, 10.3494},
    {-0.9534, -0.8287, 18.3296},
    {-0.7352, -0.6228, 10.0080},
    {-0.1785, -0.2951, 1.4972},
    {-0.3340, -0.7223, 1.5665},
    {-0.1922, -0.8379, 1.0807},
    {-0.1446, -0.8379, 1.0790},
    {-0.1891, -0.8380, 1.0786},
    {-0.1954, -0.8412, 1.0786},
    {-0.9357, -0.8731, 5.1042},
    {-0.1562, -0.7661, 1.1042},
    {-0.1508, -0.4732, 7.2517},
    {-0.8363, -0.8672, 1.2381},
    {-0.1922, -0.8379, 1.0786},
    {-0.1351, -0.2275, 2.0786},
    {-0.1921, -0.8379, 1.0786},
    {-0.1689, -0.6329, 1.3422},
    {-0.8908, -0.7980, 1.2727},
    {-0.3977, -0.6903, 1.2727},
    {-0.9741, -0.9144, 25.5127},
    {-0.8484, -0.0208, 1.1271},
    {-0.1710, -0.9819, 2.5597},
    {-0.6038, -0.7719, 1.0684},
    {-0.9207, -0.5941, 0.9158},
    {-0.1582, -0.4373, 2.0678},
    {-0.9936, -0.1641, 7.1668},
    {-0.8151, -0.4636, 17.4129},
    {-0.5413, -0.5359, 35.0893},
    {-0.6148, -0.0665, 6.9286},
    {-0.0039, -0.5586, 5.9286},
    {-0.6450, -0.6303, 15.1959},
    {-0.2873, -0.8930, 1.5154},
    {-0.1550, -0.7156, 1.4652},
    {-0.4864, -0.0666, 0.5789},
    {-0.2037, -0.1425, 1.1700},
    {-0.6789, -0.2927, 1.5599},
    {-0.3594, -0.5178, 5.5789},
    {-0.4973, -0.4493, 1.5000},
    {-0.2423, -0.3705, 1.2339},
    {-0.5616, -0.7476, 5.3551},
    {-0.5818, -0.9454, 15.6137},
    {-0.0490, -0.8706, 5.7125},
    {-0.8206, -0.8115, 2.4951},
    {-0.1670, -0.4999, 7.3747},
    {-0.5739, -0.7343, 7.4629},
    {-0.9670, -0.0866, 5.5089},
    {-0.2968, -0.1392, 9.9204},
    {-0.5489, -0.1800, 4.9793},
    {-0.0760, -0.1203, 1.8186},
    {-0.0142, -0.8480, 6.7712},
    {-0.6487, -0.9869, 4.5198},
    {-0.7621, -0.2377, 4.5274},
    {-0.0908, -0.8783, 5.7951},
    {-0.6148, -0.9877, 5.0139},
    {-0.8245, -1.1030, 0.9163},
    {-0.2936, -0.9112, 16.0016},
    {-0.0609, -0.2550, 5.2514},
    {-0.7606, -0.0115, 49.9212},
    {-0.1153, -0.2319, 86.8849},
    {-0.8606, -0.3072, 101.7679},
    {-0.0600, -0.1737, 110.1057},
    {-0.4259, -0.2520, 72.5323},
    {-0.4322, -0.8567, 76.3517},
    {-0.2077, -0.8810, 53.3461},
    {-0.1898, -0.7512, 33.3403},
    {-0.7941, -0.1594, 4.1978},
    {-0.0503, -0.3259, 4.2973},
    {-0.5828, -0.5332, 6.0555},
    {-0.3586, -0.6371, 3.3950},
    {-0.8290, -0.0909, 4.1290},
    {-0.9714, -0.7040, 4.0555},
    {-0.1721, -0.6112, 4.0555},
    {-0.5059, -0.9881, 9.3065},
    {-0.7821, -0.2204, 7.8085},
    {-0.6317, -0.7222, 4.5555},
    {-0.4405, -0.0094, 5.0607},
    {-0.1958, -0.4762, 5.2555},
    {-0.3417, -0.8084, 6.6073},
    {-0.0341, -0.0864, 5.6637},
    {-0.4544, -0.5384, 4.5224},
    {-0.9508, -0.5499, 4.7037},
    {-0.0839, -0.5061, 5.0555},
    {-0.6242, -0.0196, 5.5555},
    {-0.1671, -0.7570, 5.2973},
    {-0.3679, -0.9833, 4.6768},
    {-0.3161, -0.3405, 2.4491},
    {-0.1921, -0.8342, 7.2039},
    {-0.1920, -0.0455, 6.0786},
    {-0.1772, -0.9990, 5.0963},
    {-0.7965, -0.6172, 4.5786},
    {-0.2071, -0.3466, 4.2807},
    {-0.2120, -0.3248, 4.6583},
    {-0.1836, -0.3331, 4.2807},
    {-0.1787, -0.3627, 4.6583},
    {-0.1411, -0.5211, 5.8461},
    {-0.8897, -0.2797, 4.1303},
    {-0.6399, -0.9061, 5.1185},
    {-0.1503, -0.5738, 3.0033},
    {-0.4843, -0.3886, 2.7471},
    {-0.3114, -0.4012, 3.1435},
    {-0.3630, -0.5096, 2.6065},
    {-0.7129, -0.4984, 2.6602},
    {-0.4576, -0.4044, 3.2845},
    {-0.9850, -0.6453, 6.2786},
    {-0.2487, -0.4345, 6.0786},
    {-0.0059, -0.4207, 2.8953},
    {-0.6961, -0.3383, 3.9707},
    {-0.6907, -0.1958, 6.2210},
    {-0.6960, -0.3379, 3.9707},
    {-0.9050, -0.6033, 4.8799},
    {-0.3780, -0.6033, 4.8799},
    {-0.8688, -0.9118, 3.7174},
    {-0.7586, -0.8579, 3.6121},
    {-0.5555, -0.8579, 3.6121},
    {-0.6404, -0.3009, 6.0731},
    {-0.4512, -0.8646, 15.6607},
    {-0.9633, -0.6948, 6.1822},
    {-0.8305, -0.1401, 6.1822},
    {-0.2776, -0.8652, 6.1204},
    {-0.0801, -0.7933, 5.7870},
    {-0.8536, -0.0627, 6.1744},
    {-0.8800, -0.8842, 6.2012},
    {-0.7549, -0.4652, 12.4801},
    {-0.0159, -0.9030, 12.6052},
    {-0.5176, -0.5355, 5.7557},
    {-0.0397, -0.1563, 5.7870},
    {-0.9260, -0.5115, 12.4801},
    {-0.1922, -0.7909, 6.5786},
    {-0.1923, -0.4643, 8.1039},
    {-0.0068, -0.4840, 4.5048},
    {-0.4766, -0.3970, 3.2940},
    {0.5555, 0.8579, 3.6121},
    {0.5555, 0.8579, 3.6121},
    {0.5555, 0.8579, 3.6121},
    {0.0000, 0.0000, 3.5000},
    {0.5555, 0.8579, 3.6121},
    {0.0000, 0.0000, 3.5000},
    {0.5555, 0.8579, 3.6121},
    {-0.0456, -0.3885, 2.5107},
    {-0.7776, -0.6415, 2.5107},
    {-0.2430, -0.4272, 2.1107},
    {-0.1608, -0.3846, 2.1107},
    {-0.0412, -0.0095, 2.1106},
    {-0.3381, -0.9791, 2.1105},
    {-0.2652, -0.1728, 2.1105},
    {-0.3415, -0.1306, 8.6105},
    {-0.4577, -0.3326, 2.1105},
    {-0.4729, -0.7051, 2.1105},
    {-0.5158, -0.9238, 2.1106},
    {-0.0980, -0.5421, 2.1106},
    {-0.0068, -0.3323, 2.1106},
    {-0.7554, -0.5456, 2.5107},
    {-0.6811, -0.7962, 2.1107},
    {-0.6556, -0.7713, 2.1107},
    {-0.6251, -0.6656, 2.1106},
    {-0.9004, -0.4611, 2.1107},
    {-0.5712, -0.1834, 2.1107},
    {-0.1888, -0.4167, 2.2951},
    {-0.1577, -0.8748, 2.2951},
    {-0.5638, -0.6378, 2.2951},
    {-0.4893, -0.6378, 2.2951},
    {-0.2985, -0.1899, 2.2950},
    {-0.5099, -0.7252, 2.2950},
    {-0.4459, -0.6723, 2.2952},
    {-0.7730, -0.8955, 2.2951},
    {-0.6314, -0.2094, 4.2951},
    {-0.4291, -0.1638, 2.2950},
    {-0.6012, -0.6078, 3.2944},
    {-0.2659, -0.1271, 2.2950},
    {-0.5941, -0.9133, 4.2950},
    {-0.0993, -0.0908, 2.2950},
    {-0.6916, -0.3246, 2.2950},
    {-0.1703, -0.1271, 2.2950},
    {-0.8406, -0.6570, 2.2950},
    {-0.8262, -0.2203, 2.2950},
    {-0.8578, -0.9471, 2.2950},
    {-0.8406, -0.6570, 2.2950},
    {-3.4485, 2.9415, 2.2950},
    {-0.2790, -0.6570, 2.2950},
    {-0.2489, -0.3123, 2.2950},
    {-0.3041, -0.6772, 2.2950},
    {-0.7819, -0.2553, 2.2950},
    {-0.7061, -0.7587, 2.2950},
    {-0.8613, -0.6061, 2.2949},
    {-0.3108, -0.3118, 2.2950},
    {-0.9076, -0.6626, 2.2949},
    {-0.1556, -0.6859, 2.2950},
    {-0.9831, -0.0445, 2.2950},
    {-0.3497, -0.0869, 2.2950},
    {-0.0158, -0.8348, 2.2950},
    {-0.3378, -0.3826, 7.5284},
    {-0.4366, -0.9260, 2.7066},
    {-0.6205, -0.3836, 6.9300},
    {-0.2351, -0.0972, 4.6976},
    {-0.3252, -0.5386, 7.0211},
    {-0.7566, -0.3837, 6.9300},
    {-0.7791, -0.8874, 6.9342},
    {-0.6788, -0.6195, 7.3093},
    {-0.3384, -0.6326, 7.2752},
    {-0.5085, -0.0127, 2.3172},
    {-0.0964, -0.9348, 6.8361},
    {-0.7641, -0.8812, 6.7960},
    {-0.0448, -0.4897, 7.3093},
    {-0.1090, -0.8194, 7.3093},
    {-0.5234, -0.8540, 6.7716},
    {-0.9529, -0.1637, 6.7960},
    {-0.6733, -0.3417, 2.0715},
    {-0.6140, -0.7134, 2.0715},
    {-0.6733, -0.1864, 3.0715},
    {-0.7008, -0.8250, 2.0715},
    {-0.2348, -0.1191, 2.0715},
    {-0.4371, -0.1094, 6.5810},
    {-0.4090, -0.3520, 2.0715},
    {-0.4090, -0.6300, 2.0715},
    {-0.9399, -0.7715, 2.5987},
    {-0.8753, -0.2200, 7.8980},
    {-0.2432, -0.3165, 5.9220},
    {-0.0732, -0.0515, 4.4282},
    {-0.8629, -0.3964, 6.9282},
    {-0.7759, -0.2542, 2.4282},
    {-0.8904, -0.4857, 2.4282},
    {-0.3013, -0.5306, 2.4283},
    {-0.1170, -0.8409, 3.2289},
    {-0.3866, -0.8190, 4.3415},
    {-0.4107, -0.7481, 3.3415},
    {-0.6751, -0.0069, 2.4282},
    {-0.3611, -0.5470, 2.3415},
    {-0.9221, -0.7146, 2.4283},
    {-0.9014, -0.0786, 2.3415},
    {-0.0309, -0.0041, 2.4283},
    {-0.9020, -0.3657, 2.3415},
    {-0.4440, -0.8295, 2.4282},
    {-0.7427, -0.4833, 4.4283},
    {-6.6153, -2.6673, 5.4227},
    {-0.0481, -0.3622, 6.9706},
    {-0.2280, -0.6463, 2.3415},
    {-0.7108, -0.9678, 7.3010},
    {-0.7740, -0.3931, 8.8415},
    {-0.2247, -0.0555, 6.8987},
    {-0.1689, -0.1306, 6.8320},
    {-0.2109, -0.3941, 7.3049},
    {-0.4814, -0.5842, 7.8980},
    {-0.5105, -0.4620, 2.4283},
    {-0.0317, -0.5651, 2.4283},
    {-0.5654, -0.8118, 6.8980},
    {-0.3712, -0.1131, 6.8026},
    {-0.9187, -0.5723, 3.2039},
    {-0.8291, -0.9997, 4.0597},
    {-0.6867, -0.7464, 5.2859},
    {-0.3140, -0.4146, 5.2860},
    {-0.8125, -0.3606, 5.2859},
    {-0.3319, -0.0409, 5.1264},
    {-0.8309, -0.7043, 5.2859},
    {-0.3791, -0.5216, 3.4950},
    {-0.8033, -0.5264, 5.0431},
    {-0.2719, -0.6513, 5.0424},
    {-0.5931, -0.3502, 5.2859},
    {-0.8630, -0.4612, 5.2859},
    {-0.3056, -0.6124, 5.2858},
    {-0.5999, -0.7466, 5.2859},
    {-0.2752, -0.8103, 5.2858},
    {-0.2982, -0.1887, 3.4949},
    {-0.5215, -0.9457, 5.1016},
    {-0.0594, -0.0205, 3.0311},
    {-0.1065, -0.4038, 4.4192},
    {-0.0516, -0.5979, 2.1152},
    {-0.3917, -0.9093, 3.0715},
    {-0.7111, -0.9301, 3.0714},
    {-0.3494, -0.1982, 4.4192},
    {-0.4385, -0.9070, 4.4191},
    {-0.1250, -0.3673, 4.4192},
    {-0.0156, -0.7054, 4.4192},
    {-0.7782, -0.7763, 4.3324},
    {-0.1195, -0.5901, 4.4192},
    {-0.1078, -0.7927, 4.5788},
    {-0.5361, -0.1449, 4.9397},
    {-0.6510, -0.4830, 4.4192},
    {-0.3664, -0.3115, 4.4191},
    {-0.3924, -0.7033, 3.0715},
    {-0.4511, -0.6345, 3.0715},
    {-0.4664, -0.2995, 3.0715},
    {-0.0403, -0.8468, 5.0807},
    {-0.8678, -0.2104, 3.0714},
    {-0.6394, -0.9713, 2.5260},
    {-0.1044, -0.5722, 4.6795},
    {-0.8281, -0.2812, 3.0715},
    {-0.5976, -0.1295, 5.2301},
    {-0.4749, -0.8368, 4.3852},
    {-0.9016, -0.4681, 4.4192},
    {-0.1419, -0.0779, 4.5733},
    {-0.6922, -0.9953, 4.4191},
    {-0.7874, -0.0801, 4.4191},
    {-0.8761, -0.1906, 4.4192},
    {-0.1225, -0.9901, 4.4192},
    {-0.7446, -0.1097, 4.4192},
    {-0.2714, -0.4220, 3.2715},
    {-0.1336, -0.4377, 3.5415},
    {-0.1336, -0.4377, 3.5415},
    {-0.1550, -0.1823, 3.2715},
    {-0.1033, -0.7306, 2.6174},
    {-0.2577, -0.2029, 2.0471},
    {-0.4399, -0.3329, 2.0471},
    {-0.3071, -1.4361, 3.2278},
    {-0.3072, -1.4365, 3.2278},
    {0.0000, -0.0000, 4.0000},
    {0.0000, -0.0000, 5.3812},
    {-0.8192, -0.3389, 2.3584},
    {-0.8192, -0.3389, 2.3574},
    {-0.3033, -1.4256, 2.2278},
    {0.0000, -0.0000, 4.0000},
    {0.0000, -0.0000, 4.7069},
    {-0.1110, -0.8971, 3.2278},
    {-0.4899, -0.2126, 3.8960},
    {-0.1209, -0.4297, 2.2278},
    {-0.6806, -0.0882, 3.8960},
    {-0.8984, -0.9306, 2.2278},
    {-0.9014, -0.3579, 2.1500},
    {-0.1594, -0.8039, 3.2278},
    {-0.1594, -0.8039, 3.2278},
    {-0.1594, -0.8039, 3.2278},
    {-0.1594, -0.8039, 2.2278},
    {-0.1594, -0.8039, 2.2278},
    {-0.1594, -0.8039, 2.2278},
    {-0.1594, -0.8039, 2.2278},
    {-0.5852, -0.6412, 3.2278},
    {-0.5853, -0.6412, 3.2278},
    {-0.5853, -0.6412, 3.2278},
    {-0.5853, -0.6412, 2.2278},
    {-0.9654, -0.9604, 3.8960},
    {-0.7104, -0.8420, 2.3584},
    {-0.7104, -0.8420, 2.3574},
    {-0.0925, -0.8551, 10.2130},
    {0.1006, 0.3799, 14.2518},
    {-0.7145, 0.2604, 3.8766},
    {-0.3325, -0.6750, 3.1932},
    {-0.5623, -0.0771, 3.2278},
    {-0.5623, -0.0771, 3.2278},
    {-0.1158, -0.4263, 3.2278},
    {-0.1158, -0.4263, 2.2278},
    {-0.1158, -0.4263, 2.2278},
    {-0.1158, -0.4263, 2.2278},
    {-0.3904, -0.7382, 3.2278},
    {-0.3904, -0.7382, 3.2278},
    {-0.8963, -0.9425, 3.2278},
    {-0.6872, -0.1113, 3.8960},
    {-0.9134, -0.3600, 4.2630},
    {-0.7797, -0.3864, 2.2130},
    {-0.7648, -0.3902, 1.2278},
    {-0.7648, -0.3902, 1.2278},
    {-0.7630, -0.0829, 1.2278},
    {-0.7630, -0.0829, 1.2278},
    {-0.7630, -0.0829, 1.2278},
    {-0.9310, -0.6315, 2.2130},
    {-0.9311, -0.6315, 1.2278},
    {-0.9311, -0.6315, 1.2278},
    {-0.6397, -0.5693, 1.2278},
    {-0.2714, -0.1245, 1.8812},
    {-0.7266, -0.9759, 4.3421},
    {-0.2310, -0.8549, 8.2130},
    {-0.5076, -0.3667, 3.1741},
    {0.1484, 0.6429, 17.2976},
    {0.5078, -1.0093, 17.1369},
    {-0.6422, -0.3658, 17.2673},
    {-0.6331, -0.0640, 17.2997},
    {-0.6100, 0.0367, 17.2950},
    {-0.5416, -0.3031, 17.2907},
    {0.0163, 0.8269, 17.2151},
    {-0.4521, 0.3349, 17.2333},
    {0.0987, 0.7462, 17.2700},
    {0.5462, -0.4002, 17.2965},
    {-1.0853, 0.0309, 17.2301},
    {-0.2636, -0.9788, 17.2300},
    {0.3251, 0.6356, 17.2876},
    {-0.0414, 0.7526, 17.2579},
    {-0.6202, 0.4687, 17.2548},
    {-1.0105, 0.2504, 17.2378},
    {0.8038, 0.3933, 17.1408},
    {0.3290, -1.0760, 17.1590},
    {-0.9913, -0.2249, 17.2201},
    {-0.3063, -0.6293, 17.2919},
    {0.0821, -0.5984, 17.2821},
    {-0.5987, -0.7898, 17.2193},
    {0.5014, -0.8169, 17.1985},
    {0.4709, 0.5935, 17.2673},
    {0.0356, 0.8456, 16.8610},
    {-0.8091, 0.6046, 17.2285},
    {0.5283, -0.3058, 17.2860},
    {0.0356, 0.8456, 16.8610},
    {-0.5728, 0.6231, 16.8610},
    {-0.5728, 0.6231, 16.8610},
    {0.6434, 0.2895, 17.2848},
    {0.8838, 0.3574, 17.1748},
    {0.3613, -1.0656, 17.1590},
    {0.6090, 0.1708, 17.2994},
    {-0.0117, 0.6170, 17.2893},
    {0.8310, 0.7058, 17.2270},
    {-0.9246, -0.0340, 21.4181},
    {0.3978, 0.6917, 21.4473},
    {-0.4813, 0.2185, 21.4623},
    {-0.1574, -0.6895, 21.4554},
    {0.3609, -0.6940, 21.4378},
    {-0.3461, -0.3995, 21.4623},
    {0.4357, -0.6972, 21.4117},
    {0.2180, 0.6541, 21.4281},
    {0.1519, 0.7640, 21.4393},
    {0.6298, -0.0468, 21.4379},
    {0.7313, -0.5730, 21.4292},
    {-0.0716, 0.5759, 21.4367},
    {0.3919, 0.5801, 21.4330},
    {0.7912, -0.4723, 21.4102},
    {-0.5277, 0.0690, 21.4561},
    {-0.1659, 0.5176, 21.4635},
    {-0.5787, -0.0918, 21.4069},
    {-0.2829, 0.4447, 21.4678},
    {0.6025, -0.6713, 21.4131},
    {-0.2018, 0.6122, 21.4008},
    {0.2846, -0.2526, 21.6925},
    {0.2180, 0.3009, 21.6522},
    {-0.2976, 0.2006, 21.6635},
    {-0.8149, 0.6355, 21.5269},
    {0.3949, 0.0300, 21.6305},
    {-0.1653, -0.8024, 21.4141},
    {-0.0430, 0.9683, 21.5706},
    {-0.7222, 0.8683, 21.6273},
    {-0.6825, 0.8917, 21.6340},
    {0.5759, 0.0150, 21.6366},
    {1.0838, -0.2337, 21.5690},
    {-0.1191, 0.5375, 21.4591},
    {0.1270, -0.6991, 21.4372},
    {0.7594, 0.4222, 21.4102},
    {0.7560, -0.4543, 21.3917},
    {-0.1303, -0.8176, 21.4068},
    {-0.5854, 0.7414, 21.5956},
    {0.4524, -0.2883, 21.4674},
    {0.3681, -0.0977, 21.6440},
    {-0.8422, 0.7505, 21.6205},
    {-0.2592, 0.4751, 21.6179},
    {-0.6019, 0.0517, 21.6492},
    {0.2841, 0.4437, 21.6017},
    {0.6422, -0.3854, 21.6781},
    {0.3921, -0.4028, 21.6295},
    {-0.6194, -0.1792, 21.4436},
    {-0.3306, -0.1388, 21.7009},
    {-0.4800, 0.1387, 21.6223},
    {-0.9785, -0.1878, 21.6202},
    {-0.2972, 0.1529, 21.6875},
    {1.0645, 0.2635, 21.5427},
    {0.2751, 0.7914, 21.6645},
    {-0.1002, 0.3365, 21.7032},
    {-0.4543, -0.4184, 21.5689},
    {1.0052, -0.1817, 21.5968},
    {0.1529, -0.2995, 21.7062},
    {0.5427, 0.7203, 21.3753},
    {0.3646, -0.7810, 21.4167},
    {0.9212, 0.0233, 21.4102},
    {0.8813, 0.0333, 21.3956},
    {0.4612, 0.5126, 21.4281},
    {-0.0710, 0.5541, 21.4535},
    {0.4378, 0.6480, 21.4490},
    {-0.4964, -0.3269, 21.4142},
    {-0.0095, 0.5700, 21.4449},
    {-0.5832, -0.2062, 21.4310},
    {-0.5643, -0.3189, 21.4449},
    {0.8700, -0.1671, 21.3903},
    {-0.5009, 0.1992, 21.4463},
    {0.2260, -0.7455, 21.4393},
    {-0.5065, -0.4733, 21.4548},
    {0.4844, -0.7849, 21.4317},
    {0.8472, 0.5407, 21.6129},
    {0.4710, 0.2458, 21.4692},
    {-0.7761, -0.3041, 21.4016},
    {-0.0712, 0.5681, 21.4429},
    {0.4389, 0.5896, 21.4446},
    {-0.1393, 0.7149, 21.2204},
    {-0.0812, 0.5427, 21.4339},
    {0.1525, -0.5290, 21.4591},
    {-0.0539, -0.8344, 21.4344},
    {-0.7679, -0.1081, 21.4493},
    {0.8695, -0.1798, 21.3875},
    {-0.5009, 0.1992, 21.4463},
    {-0.3934, -0.5552, 21.6091},
    {0.1038, 0.5850, 21.4249},
    {-0.2086, 0.5387, 21.4388},
    {-0.5621, -0.7302, 21.4102},
    {0.1171, -0.8700, 21.3870},
    {0.4566, 0.6064, 21.4471},
    {-0.7344, -0.1775, 21.4482},
    {-0.8300, 0.2856, 21.4007},
    {-0.7669, 0.4957, 21.3945},
    {0.6062, -0.7912, 21.5368},
    {0.9008, -0.6750, 21.6351},
    {0.8082, -0.7890, 21.6287},
    {0.3765, -0.7758, 21.6518},
    {-0.2133, 0.8327, 21.3724},
    {0.0759, 0.7067, 21.4553},
    {0.0008, -0.8416, 21.4314},
    {-0.0991, -0.7792, 21.4362},
    {-0.5014, 0.1731, 21.4588},
    {0.7963, -0.1649, 21.4437},
    {0.5705, 0.4467, 21.4418},
    {-0.0952, 0.5462, 21.4565},
    {-0.5448, 0.0484, 21.4361},
    {0.8284, -0.4073, 21.4135},
    {-0.1332, 0.6171, 21.3904},
    {0.5172, -0.3332, 21.4058},
    {-0.4335, -0.4819, 21.4449},
    {0.8599, 0.3036, 21.3923},
    {-0.4145, -0.3989, 21.4021},
    {-0.5388, -0.3040, 21.4310},
    {0.3804, -0.5751, 21.4281},
    {0.0912, -0.8619, 21.3746},
    {0.6293, 0.3994, 21.4467},
    {-0.5354, 0.7500, 21.4311},
    {0.5377, 0.2116, 21.3991},
    {0.3693, 0.5080, 21.3936},
    {0.3116, -0.8159, 21.4056},
    {0.3363, -0.4250, 21.4645},
    {0.3548, 0.4878, 21.4210},
    {-0.9085, 0.1216, 21.4008},
    {-0.1494, -0.6983, 21.4384},
    {-0.4574, -0.3932, 21.4210},
    {-0.8617, -0.3021, 21.3945},
    {0.5252, -0.0552, 21.4633},
    {0.6637, -0.5385, 21.3787},
    {0.5600, -0.6553, 21.3692},
    {0.9043, 0.0811, 21.3853},
    {-0.6130, -0.0547, 21.4292},
    {-0.2241, 0.4934, 21.4645},
    {0.6101, -0.0502, 21.4087},
    {-0.4514, 0.2750, 21.4623},
    {0.2373, -0.4881, 14.1673},
    {-0.7312, -0.0081, 14.1485},
    {-0.1298, 0.3437, 14.1976},
    {0.0534, -0.3733, 14.1605},
    {0.1560, -0.7035, 14.1148},
    {-0.1422, 0.2920, 14.1771},
    {0.4818, 0.0012, 14.1159},
    {-0.3099, -0.1117, 14.1932},
    {-0.3881, -0.2283, 14.1460},
    {0.3334, -0.1955, 14.1676},
    {0.5212, 0.2976, 14.1229},
    {0.5116, 0.1419, 14.1735},
    {-0.0016, 0.3654, 14.1497},
    {-0.2426, 0.5060, 14.0916},
    {-0.7252, -0.1802, 14.1325},
    {-0.3839, -0.2570, 14.1354},
    {-0.2263, 0.5315, 14.1433},
    {0.2712, 0.3706, 14.1903},
    {0.3068, 0.3730, 14.1886},
    {0.6288, -0.4475, 14.1496},
    {0.0008, -0.3294, 14.1932},
    {0.0873, 0.4982, 14.0896},
    {0.0076, -0.6939, 14.1616},
    {-0.0083, -0.6766, 14.1605},
    {0.7126, -0.2206, 14.1390},
    {-0.5534, 0.0306, 13.8439},
    {-0.3881, -0.2283, 14.1460},
    {-0.4946, -0.2502, 13.8439},
    {0.4232, 0.6522, 14.0822},
    {0.0201, 0.3735, 14.1579},
    {1.3373, -0.3367, 26.9561},
    {-1.1387, 0.4388, 27.0361},
    {0.4013, 0.7265, 27.0508},
    {-0.5922, -0.8581, 27.1463},
    {-0.3001, 0.5128, 27.0167},
    {-0.3423, -1.1899, 27.1065},
    {-1.2943, 0.2750, 27.0272},
    {-0.3026, -0.9641, 27.1537},
    {-0.1828, 0.3866, 27.1954},
    {0.3620, -1.2871, 26.9979},
    {-0.0654, -0.5126, 27.1626},
    {-1.0894, 0.9349, 27.0911},
    {0.3034, 0.8017, 27.1505},
    {0.3143, 0.9394, 26.8561},
    {-0.8032, -0.0786, 26.7972},
    {-1.1013, 0.2885, 26.7756},
    {-0.8209, -0.6702, 26.8516},
    {-0.7724, -0.8058, 26.8070},
    {1.1170, -0.9023, 27.0932},
    {-1.1309, 0.1487, 26.7718},
    {1.0049, -1.0262, 27.0999},
    {1.0605, -0.9675, 27.0911},
    {-0.3779, 0.1944, 27.1716},
    {-0.2204, -0.7079, 26.8499},
    {1.1197, 0.1708, 27.1424},
    {-0.2613, -1.2459, 26.9724},
    {0.6737, -0.1406, 27.0832},
    {0.6345, -0.5257, 26.8102},
    {-0.5523, -0.4997, 26.8470},
    {0.9161, -0.0399, 26.8579},
    {-1.0297, -0.0941, 27.1377},
    {0.6468, -1.1384, 26.9610},
    {-0.2888, 1.1443, 26.8385},
    {-0.1609, 0.6542, 26.8824},
    {0.8723, 0.0081, 26.8397},
    {0.6962, 0.2132, 26.8606},
    {0.4112, 0.5728, 26.8779},
    {-1.1338, -0.1443, 26.8184},
    {-0.4221, 0.1172, 27.1937},
    {-0.9201, 0.5965, 27.1262},
    {-0.6498, -0.7078, 27.1594},
    {-0.7056, -0.7110, 27.1301},
    {-1.2353, 0.1910, 27.0988},
    {1.3997, -0.3225, 27.0985},
    {-1.2107, 0.7426, 27.0981},
    {-0.9380, -0.3273, 27.1278},
    {-0.4824, 0.0893, 27.1108},
    {0.9266, 0.0200, 27.1594},
    {0.5828, -1.2930, 27.0404},
    {-0.6233, -0.1959, 27.0612},
    {-0.1243, 1.2500, 26.9949},
    {-0.1690, -1.1205, 27.1066},
    {-1.2096, -0.4593, 27.0616},
    {0.2228, -1.1230, 26.7713},
    {0.0738, 0.7276, 26.8581},
    {0.2315, -0.9962, 26.8380},
    {-0.1422, 0.6785, 26.8856},
    {0.6949, -0.3767, 26.8058},
    {0.5441, 0.3914, 26.8922},
    {0.5448, -0.7491, 26.5777},
    {1.4011, 1.6344, 27.6777},
    {-0.8035, -0.1776, 26.7434},
    {1.0301, -0.3744, 26.8274},
    {0.6829, 0.0350, 26.8909},
    {1.0725, -0.4959, 26.8450},
    {0.6328, -0.2367, 26.8792},
    {0.2237, 0.7181, 26.8211},
    {-0.6910, 0.8698, 26.7834},
    {-0.0415, -1.0408, 26.8592},
    {-0.8392, 0.8246, 26.8484},
    {0.0192, 0.9821, 26.8597},
    {0.6831, -0.0752, 26.8891},
    {-0.9674, -0.5219, 26.7704},
    {-1.1314, -0.0244, 26.8064},
    {-0.5268, -0.1147, 27.0675},
    {0.5448, -0.7491, 26.5777},
    {0.9240, -0.0642, 26.5777},
    {0.5448, -0.7491, 26.5777},
    {0.5448, -0.7491, 26.5777},
    {-1.0005, 0.1138, 26.8477},
    {0.7538, -0.0914, 26.8345},
    {0.9240, -0.0642, 26.5777},
    {-1.1159, 0.1874, 26.7867},
    {0.0516, 0.7362, 26.8527},
    {-1.0776, 0.0751, 26.8396},
    {-0.1969, -0.0297, 10.4802},
    {0.1557, 0.1241, 10.4802},
    {0.0727, 0.1853, 10.4802},
    {-0.1105, -0.2815, 11.5690},
    {-0.4445, -0.1721, 15.7625},
    {0.0000, 0.0000, 7.5000},
    {0.0000, 0.0000, 7.5000},
    {0.0000, 0.0000, 7.5000},
    {0.0000, 0.0000, 7.5000},
    {0.0000, 0.0000, 7.5000},
    {0.0000, 0.0000, 7.5000},
    {0.0000, 0.0000, 7.5000},
    {0.0000, 0.0000, 7.5000},
    {0.0000, 0.0000, 7.5000},
    {0.0000, 0.0000, 7.5000},
    {0.0000, 0.0000, 7.5000},
    {0.0000, 0.0000, 7.5000},
    {0.0000, 0.0000, 7.5000},
    {0.0000, 0.0000, 7.5000},
    {-0.0057, -0.0035, 19.0331},
    {-0.0057, -0.0035, 19.0331},
    {-0.0057, -0.0035, 19.0331},
    {-0.0057, -0.0035, 19.0331},
    {-0.0057, -0.0035, 19.0331},
    {-0.0057, -0.0035, 19.0331},
    {-0.0057, -0.0035, 19.0331},
    {-0.0057, -0.0035, 19.0331},
    {-0.0057, -0.0035, 19.0331},
    {-0.0057, -0.0035, 19.0331},
    {-0.0057, -0.0035, 19.0331},
    {-0.0057, -0.0035, 19.0331},
    {-0.0057, -0.0035, 19.0331},
    {-0.0057, -0.0035, 19.0331},
    {0.0036, 0.0011, 36.6008},
    {0.0035, -0.0061, 10.7083},
    {-0.0111, 0.0118, 41.9672},
    {-0.0000, -0.0000, 15.0509},
    {0.8579, -0.4925, 6.8980},
    {0.6977, 0.7013, 6.8980},
    {-0.8579, 0.4925, 6.8980},
    {-0.2392, -0.3055, 6.8026},
    {-0.0544, -0.3842, 6.8026},
    {0.0722, -0.2199, 6.8987},
    {-0.8753, -0.2200, 7.8980},
    {-0.1846, -0.3539, 5.9220},
    {-0.2945, -0.2695, 5.9220},
    {-0.7810, -0.5402, 6.9282},
    {-0.8942, -0.3197, 6.9282},
    {-0.1894, -0.7329, 7.8980},
    {-0.0000, 0.0000, 8.8918},
    {4.6361, -1.2781, 25.0243},
    {0.0000, -0.0000, 4.0477},
    {-0.0000, -0.0000, 4.0477},
    {0.0383, -0.4384, 8.2820},
    {-0.0648, -0.0152, 7.0507},
    {0.0458, 0.0698, 6.4887},
    {-0.2396, 0.2356, 7.2580},
    {-0.0000, 0.0000, 5.2375},
    {-0.0000, -0.0000, 6.2745},
    {-0.0000, -0.0000, 4.3984},
    {0.0000, 0.0000, 4.0477},
    {-0.0083, 0.3930, 7.2580},
    {-0.0571, 0.6205, 8.2820},
    {0.1592, -0.0030, 6.2745},
    {-0.0711, -0.1124, 7.0507},
    {0.0000, -0.0000, 4.0477},
    {0.1103, 0.0313, 4.3984},
    {0.0063, -0.0076, 5.2375},
    {0.0610, -1.5266, 7.2580},
    {0.1265, -1.2895, 8.2820},
    {-0.1644, 0.0223, 6.2745},
    {-0.0000, 0.0000, 7.0507},
    {-0.6487, -0.2855, 6.2864},
    {0.0000, 0.0000, 6.4887},
    {0.3209, 0.1153, 6.2864},
    {0.0079, 0.1742, 6.2745},
    {-0.0000, 0.0000, 7.0507},
    {-0.6487, -0.2855, 6.2864},
    {-0.0610, 1.5266, 7.2580},
    {-0.3080, 1.2495, 8.2820},
    {0.0000, 0.0000, 4.0192},
    {-0.0000, -0.0000, 3.6301},
    {-0.0000, 0.0000, 24.9552},
    {-0.0000, 0.0000, 28.8737},
    {-0.0000, 0.0000, 28.7244},
    {-0.0000, 0.0000, 4.6095},
    {-0.0000, -0.0000, 34.9904},
    {0.0000, -0.0000, 2.5150},
    {-0.0000, -0.0000, 2.5150},
    {0.0000, 0.0000, 2.5150},
    {0.0000, -0.0000, 3.6274},
    {-0.0000, -0.0000, 5.0250},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 3.5000},
    {0.0000, 0.0000, 11.0791},
    {-0.2413, -0.3045, 3.0897},
    {-0.2362, -0.3961, 3.7256},
    {-0.3656, -0.7569, 3.9548},
    {-0.0425, -0.7559, 4.1873},
    {-0.7582, -0.1613, 2.8553},
    {-0.0330, -0.1996, 2.8762},
    {-0.9486, -0.5855, 2.7251},
    {-0.1870, -0.7690, 3.9746},
    {-0.5764, -0.5781, 5.2836},
    {-0.5828, -0.6187, 3.0988},
    {-0.0536, -0.3206, 2.3707},
    {-0.8850, -0.0787, 2.6917},
    {-0.2540, -0.3499, 5.6013},
    {-0.3303, -0.2550, 3.1694},
    {-0.9305, -0.3325, 8.4722},
    {-0.5442, -0.0701, 2.5724},
    {-0.6986, -0.8180, 4.6579},
    {-0.6022, -0.0141, 3.3780},
    {-0.1722, -0.3600, 3.1930},
    {-0.9003, -0.0447, 3.8318},
    {-0.5704, -0.6755, 3.0057},
    {-0.8077, -0.3527, 2.8783},
    {-0.5722, -0.2176, 2.8421},
    {-0.5427, -0.6639, 2.7683},
    {-0.5817, -0.1509, 1.8552},
    {-0.5582, -0.2432, 5.5773},
    {-0.5817, -0.3254, 1.7703},
    {-0.2250, -0.1468, 2.4006},
    {-0.4756, -0.0385, 8.5038},
    {-0.8143, -0.6048, 2.9494},
    {-0.1308, -0.2952, 3.0822},
    {-0.7815, -0.2813, 2.9064},
    {-0.3530, -0.8692, 2.3200},
    {-0.8403, -0.3369, 4.0462},
    {-0.8664, -0.8187, 2.5134},
    {-0.4783, -0.4949, 2.4085},
    {-0.2448, -0.4597, 2.4574},
    {-0.3708, -0.9761, 1.6145},
    {-0.1738, -0.7319, 1.5233},
    {-0.9192, -0.6520, 1.4841},
    {-0.0337, -0.7429, 2.1526},
    {-0.2727, -0.9381, 2.2103},
    {-0.8081, -0.3993, 2.4948},
    {-0.9288, -0.3612, 4.2508},
    {-0.1938, -0.1737, 5.2711},
    {-0.2982, -0.3344, 3.6826},
    {-0.1958, -0.8815, 1.4412},
    {-0.9100, -0.6881, 3.9118},
    {-0.1110, -0.6601, 4.3396},
    {-0.0354, -0.9050, 5.2913},
    {-0.6628, -0.5097, 2.6032},
    {-0.9979, -0.8443, 1.1161},
    {-0.1584, -0.8369, 1.1161},
    {-0.4919, -0.5701, 2.1854},
    {-0.5497, -0.6696, 3.9588},
    {-0.2856, -0.6044, 2.7060},
    {-0.9898, -0.3440, 2.6474},
    {-0.9046, -0.9511, 3.0493},
    {-0.1098, -0.8332, 5.3491},
    {-0.9410, -0.7656, 1.1161},
    {-0.7154, -0.1405, 3.0180},
    {-0.2618, -0.7507, 1.1161},
    {-0.3205, -0.2784, 4.4315},
    {-0.0063, -0.3827, 1.1161},
    {-0.2868, -0.9302, 3.3623},
    {-0.0134, -0.2155, 3.2221},
    {-0.8708, -0.6473, 2.8859},
    {-0.8131, -0.4717, 2.9577},
    {-0.0119, -0.9695, 2.3528},
    {-0.5992, -0.4915, 2.7751},
    {-0.0754, -0.6844, 4.2107},
    {-0.2666, -0.7652, 4.0604},
    {-0.3987, -0.1955, 2.7713},
    {-0.1075, -0.8290, 1.5159},
    {-0.0859, -0.3643, 2.0426},
    {-0.0726, -0.5282, 1.7875},
    {-0.6284, -0.6974, 1.9541},
    {-0.3281, -0.2381, 2.5900},
    {-0.9915, -0.7631, 1.9379},
    {-0.6481, -0.9001, 2.0648},
    {-0.4939, -0.7755, 2.0566},
    {-0.6856, -0.6970, 2.5424},
    {-0.8460, -0.0505, 2.0682},
    {-0.5378, -0.8857, 2.2710},
    {-0.5390, -0.1378, 2.2613},
    {-0.2058, -0.0366, 6.2183},
    {-0.6142, -0.6757, 2.5480},
    {-0.1823, -0.7346, 2.0263},
    {-0.9658, -0.0681, 2.9671},
    {-0.5874, -0.5388, 1.1161},
    {-0.7478, -0.5313, 1.1161},
    {-0.7817, -0.7016, 2.0618},
    {-0.0012, -0.7041, 2.6760},
    {-0.9083, -0.5239, 1.1161},
    {-0.0918, -0.1462, 1.5212},
    {-0.1480, 0.0890, 1.5212},
    {-0.5947, -0.2449, 2.3219},
    {-0.2997, -0.1699, 1.5915},
    {-0.4822, -0.9189, 1.4732},
    {-0.8990, -0.1349, 1.6443},
    {-0.8781, -0.0585, 1.6443},
    {-0.5271, -0.9903, 1.4752},
    {-0.3208, 0.0019, 1.8811},
    {-0.8045, -0.5662, 4.3913},
    {-0.6458, -0.1251, 3.5974},
    {-0.7823, -0.7264, 3.4774},
    {0.1563, -0.2374, 1.3064},
    {-1.1474, -0.7372, 1.6047},
    {0.1700, -0.6289, 1.1012},
    {-0.0385, -0.1771, 1.3212},
    {-0.3286, -0.3129, 1.3064},
    {-0.8259, -0.5451, 1.0783},
    {-0.6387, -1.1900, 1.9974},
    {-0.4580, -0.2246, 1.1017},
    {-0.8717, -0.9891, 1.9151},
    {-0.6821, -0.9643, 1.3591},
    {-0.8088, -0.3153, 1.7047},
    {-0.1251, -0.2278, 1.1485},
    {-0.9949, -0.0872, 0.7594},
    {-0.8407, -0.4988, 1.0205},
    {-0.4757, -0.4498, 0.5987},
    {-0.1995, -0.0315, 1.0484},
    {-0.4971, -0.4498, 1.3695},
    {-0.1335, -0.7132, 1.1485},
    {-0.6857, -0.2264, 1.1485},
    {-0.0068, -0.9180, 1.3523},
    {-0.2461, -0.2250, 1.1485},
    {-0.5730, -0.7147, 1.1485},
    {-0.0126, -0.7161, 1.1485},
    {-0.6899, -0.8531, 1.3763},
    {-0.1088, -0.5868, 1.8096},
    {-0.7050, -0.9846, 1.7184},
    {-0.5174, -0.5468, 2.8148},
    {-0.5100, -0.9499, 2.3090},
    {-0.3275, -0.4526, 2.8242},
    {-0.7895, -0.8570, 3.1398},
    {-0.6897, -0.6277, 2.4776},
    {-0.5947, -0.0244, 2.8094},
    {-0.3838, -0.3701, 1.9572},
    {-0.5987, -0.2538, 1.5642},
    {-0.4168, -0.4801, 1.6732},
    {-0.7111, -0.6713, 1.1291},
    {0.0000, 0.0000, 2.0000},
    {-0.7195, -0.6891, 2.0986},
    {-0.7195, -0.6891, 2.0986},
    {-0.7195, -0.6891, 2.0986},
    {-0.2927, -0.2002, 1.3812},
    {-0.7857, -0.9916, 1.3025},
    {-0.7284, -0.4306, 1.8385},
    {-0.4029, -0.5583, 2.0009},
    {-0.6568, -0.4511, 1.7278},
    {-0.8917, -0.6811, 1.3025},
    {-0.2067, -0.4837, 1.8385},
    {-0.8121, -0.5865, 2.8812},
    {-0.2394, -0.8483, 1.9119},
    {0.0000, 0.0000, 5.0016},
    {-0.0000, 0.0000, 11.7523},
    {0.0000, 0.0000, 11.1013},
    {-0.0000, 0.0000, 21.0236},
    {-0.0000, 0.0000, 11.5898},
    {0.0000, -3.3656, 21.0720},
    {0.0000, -0.0000, 18.4857},
    {-0.0000, 0.0000, 4.0406},
    {0.0000, -0.0000, 11.8122},
    {-0.0000, -0.0000, 24.7577},
    {3.7162, 8.0732, 18.9091},
    {-0.0000, -0.0000, 7.3300},
    {-0.0001, 0.0000, 9.6385},
    {0.0000, 0.0000, 8.3090},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {-0.0171, -0.0011, 7.5274},
    {-0.0132, 0.0109, 7.5274},
    {-0.0132, 0.0109, 7.5274},
    {-0.0171, -0.0011, 7.5274},
    {-0.0042, -0.0166, 7.5274},
    {-0.0042, -0.0166, 7.5274},
    {-0.0108, -0.0133, 7.5274},
    {-0.0108, -0.0133, 7.5274},
    {0.0086, -0.0107, 6.0276},
    {-0.0086, 0.0107, 6.0276},
    {0.0015, 0.0137, 6.0276},
    {0.0086, -0.0107, 6.0276},
    {0.0102, 0.0093, 6.0276},
    {0.0107, 0.0086, 6.0276},
    {-0.0015, -0.0137, 6.0276},
    {-0.0015, -0.0137, 6.0276},
    {0.0107, 0.0086, 6.0276},
    {0.0086, -0.0107, 6.0276},
    {-0.0004, 0.0137, 6.0276},
    {-0.0137, 0.0015, 6.0276},
    {-0.0004, 0.0137, 6.0276},
    {-0.0137, 0.0003, 6.0276},
    {0.0107, -0.0087, 6.0276},
    {0.0093, 0.0101, 6.0276},
    {-0.0095, -0.0099, 6.0276},
    {-0.0137, 0.0015, 6.0276},
    {0.0086, -0.0107, 6.0276},
    {0.0137, -0.0015, 6.0276},
    {0.0065, 0.0121, 6.0276},
    {-0.0137, 0.0015, 6.0276},
    {-0.0015, -0.0137, 6.0276},
    {-0.0086, 0.0107, 6.0276},
    {-0.0107, -0.0086, 6.0276},
    {-0.0086, 0.0107, 6.0276},
    {0.0137, -0.0015, 6.0276},
    {-0.0107, -0.0086, 6.0276},
    {-0.0107, -0.0086, 6.0276},
    {0.0033, 0.0133, 6.0276},
    {0.0132, 0.0040, 6.0276},
    {-0.0065, -0.0121, 6.0276},
    {0.0086, -0.0107, 6.0276},
    {-0.0040, 0.0132, 6.0276},
    {-0.0121, 0.0065, 6.0276},
    {0.0132, 0.0040, 6.0276},
    {-0.0065, -0.0121, 6.0276},
    {-0.0065, -0.0121, 6.0276},
    {0.0065, 0.0121, 6.0276},
    {0.0121, -0.0065, 6.0276},
    {0.0086, -0.0107, 6.0276},
    {0.0095, -0.0099, 6.0276},
    {0.0121, -0.0065, 6.0276},
    {0.0104, -0.0090, 6.0276},
    {-0.0121, 0.0065, 6.0276},
    {0.0065, 0.0121, 6.0276},
    {-0.0132, -0.0040, 6.0276},
    {-0.0132, -0.0040, 6.0276},
    {0.0065, 0.0121, 6.0276},
    {0.0137, -0.0003, 6.0276},
    {-0.0033, -0.0133, 6.0276},
    {-0.0065, -0.0121, 6.0276},
    {0.0100, -0.0094, 6.0276},
    {0.0003, 0.0137, 6.0276},
    {0.0086, -0.0107, 6.0276},
    {-0.0086, 0.0107, 6.0276},
    {-0.0107, -0.0086, 6.0276},
    {0.0107, 0.0087, 6.0276},
    {0.0118, -0.0071, 6.0276},
    {-0.0121, 0.0065, 6.0276},
    {-0.0065, -0.0121, 6.0276},
    {0.0065, 0.0121, 6.0276},
    {-0.0040, 0.0132, 6.0276},
    {-0.0065, -0.0121, 6.0276},
    {-0.0065, -0.0121, 6.0276},
    {0.0121, -0.0065, 6.0276},
    {0.0065, 0.0121, 6.0276},
    {-0.0115, 0.0075, 6.0276},
    {-0.0032, 0.0134, 6.0276},
    {0.0003, 0.0137, 6.0276},
    {0.0078, -0.0113, 6.0276},
    {0.0040, -0.0132, 6.0276},
    {0.0086, -0.0107, 6.0276},
    {-0.0065, -0.0121, 6.0276},
    {-0.0040, 0.0132, 6.0276},
    {0.0065, 0.0121, 6.0276},
    {-0.0040, 0.0132, 6.0276},
    {0.0107, 0.0086, 6.0276},
    {-0.0110, -0.0082, 6.0276},
    {0.0065, 0.0121, 6.0276},
    {0.0040, -0.0132, 6.0276},
    {-0.0132, -0.0040, 6.0276},
    {-0.0132, -0.0040, 6.0276},
    {-0.0050, -0.0128, 6.0276},
    {0.0122, -0.0063, 6.0276},
    {0.0065, 0.0121, 6.0276},
    {-0.0082, 0.0110, 6.0276},
    {0.0086, -0.0107, 6.0276},
    {0.0040, -0.0132, 6.0276},
    {-0.0136, -0.0016, 6.0276},
    {-0.0107, -0.0086, 6.0276},
    {-0.0086, 0.0107, 6.0276},
    {0.0121, -0.0065, 6.0276},
    {0.0121, -0.0065, 6.0276},
    {-0.0086, 0.0107, 6.0276},
    {-0.0121, 0.0065, 6.0276},
    {0.0111, -0.0081, 6.0276},
    {0.0100, -0.0094, 6.0276},
    {0.0065, 0.0121, 6.0276},
    {-0.0121, 0.0065, 6.0276},
    {0.0065, 0.0121, 6.0276},
    {0.0040, -0.0132, 6.0276},
    {-0.0111, 0.0081, 6.0276},
    {0.0121, -0.0065, 6.0276},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {-0.0593, 0.0859, 14.0286},
    {-0.0995, 0.0313, 14.0286},
    {0.1960, 0.0669, 14.0638},
    {0.2068, 0.0781, 14.0694},
    {0.0466, -0.5508, 14.0933},
    {-0.0801, 0.0669, 14.0286},
    {-0.0706, 0.0769, 14.0286},
    {-0.3740, 0.3908, 14.0885},
    {0.2763, 0.3359, 14.0616},
    {-0.0801, 0.0669, 14.0286},
    {0.1960, 0.0669, 14.0638},
    {-0.3740, 0.3908, 14.0885},
    {0.1960, 0.0669, 14.0638},
    {-0.0801, -0.3908, 14.0720},
    {-0.0801, -0.3908, 14.0720},
    {-0.0801, 0.0669, 14.0286},
    {-0.3740, 0.3908, 14.0885},
    {-0.0801, -0.3908, 14.0720},
    {-0.3740, 0.3908, 14.0885},
    {0.0711, 0.0764, 14.0286},
    {-0.0414, 0.0958, 14.0286},
    {0.0575, 0.0871, 14.0286},
    {-0.0414, -0.5378, 14.1079},
    {-0.2218, 0.4694, 14.0839},
    {0.4948, 0.0870, 14.0701},
    {-0.0455, 0.0939, 14.0286},
    {-0.4502, 0.2067, 14.0689},
    {-0.0527, 0.0901, 14.0286},
    {0.0576, -0.4410, 14.0832},
    {-0.1517, -0.4490, 14.0724},
    {-0.0414, 0.0958, 14.0286},
    {0.0575, 0.0871, 14.0286},
    {0.5278, 0.0871, 14.0706},
    {0.0575, 0.0871, 14.0286},
    {0.0575, 0.0871, 14.0286},
    {0.0466, -0.4393, 14.0922},
    {0.2774, -0.1646, 14.0833},
    {-0.0082, 0.1040, 14.0286},
    {-0.3299, 0.4154, 14.0967},
    {0.0575, 0.0871, 14.0286},
    {-0.4488, 0.0870, 14.0803},
    {-0.0801, -0.1881, 14.0615},
    {-0.0801, 0.0669, 14.0286},
    {-0.0713, 0.0762, 14.0286},
    {-0.1669, 0.0237, 14.0556},
    {0.1736, 0.0197, 14.0808},
    {0.0012, 0.1043, 14.0286},
    {0.0524, -0.1665, 14.0690},
    {0.1893, 0.0029, 14.0623},
    {-0.4326, 0.2412, 14.0689},
    {0.1960, 0.0669, 14.0638},
    {-0.1024, -0.4377, 14.0950},
    {0.1889, -0.0119, 14.0623},
    {0.0049, 0.1042, 14.0286},
    {0.0049, 0.1042, 14.0286},
    {0.2352, 0.4033, 14.0788},
    {-0.2651, -0.3928, 14.0724},
    {-0.2473, 0.2718, 14.0726},
    {0.0134, 0.1035, 14.0286},
    {-0.4534, 0.2040, 14.0752},
    {-0.0455, 0.0939, 14.0286},
    {0.0048, -0.3126, 14.1005},
    {-0.0455, 0.0939, 14.0286},
    {-0.0455, 0.0939, 14.0286},
    {-0.4326, 0.2412, 14.0689},
    {-0.2651, -0.3928, 14.0724},
    {0.1889, -0.0119, 14.0623},
    {-0.0334, -0.2353, 14.0892},
    {-0.0801, 0.0669, 14.0286},
    {-0.0801, -0.3908, 14.0720},
    {-0.0801, 0.0669, 14.0286},
    {-0.2394, -0.1042, 14.0750},
    {-0.3740, 0.3908, 14.0885},
    {0.1878, -0.0242, 14.0623},
    {-0.0455, 0.0939, 14.0286},
    {-0.4408, 0.2259, 14.0689},
    {0.1889, -0.0119, 14.0623},
    {-0.0366, 0.0977, 14.0286},
    {-0.2651, -0.3928, 14.0724},
    {-0.2512, -0.4019, 14.0724},
    {-0.1657, 0.0309, 14.0556},
    {-0.4876, 0.0871, 14.0689},
    {-0.0566, 0.0877, 14.0286},
    {-0.2651, -0.3928, 14.0724},
    {0.1893, -0.0053, 14.0623},
    {-0.3740, 0.3908, 14.0885},
    {-0.0492, -0.3657, 14.0961},
    {-0.0801, -0.3908, 14.0720},
    {-0.0801, 0.0669, 14.0286},
    {-0.3740, 0.3908, 14.0885},
    {-0.5244, -0.1329, 14.0885},
    {-0.3213, 0.5768, 14.0856},
    {-0.1830, -0.5171, 14.0881},
    {-0.4070, -0.5171, 14.1042},
    {-0.0801, 0.0669, 14.0286},
    {-0.0801, 0.0669, 14.0286},
    {-0.0801, 0.0669, 14.0286},
    {-0.3757, 0.3887, 14.0884},
    {0.2269, 0.0920, 14.0759},
    {0.0796, -0.0120, 14.0647},
    {0.2874, 0.3849, 14.1005},
    {-0.0801, 0.0669, 14.0286},
    {0.2068, 0.0781, 14.0694},
    {-0.0801, 0.0669, 14.0286},
    {-0.0801, 0.0669, 14.0286},
    {0.1960, 0.0669, 14.0638},
    {-0.0693, 0.0780, 14.0286},
    {-0.0801, -0.3908, 14.0720},
    {-0.0801, -0.3908, 14.0720},
    {-0.0801, 0.0669, 14.0286},
    {-0.3740, 0.3908, 14.0885},
    {0.0871, 0.3893, 14.0720},
    {0.1034, -0.3574, 14.0571},
    {0.1034, -0.3574, 14.0571},
    {0.3649, -0.1282, 14.0946},
    {-0.2336, -0.4124, 14.0724},
    {-0.3965, 0.3436, 14.0752},
    {-0.3913, 0.3620, 14.0826},
    {-0.1025, 0.0197, 14.0286},
    {-0.0801, 0.0669, 14.0286},
    {-0.3740, 0.3908, 14.0885},
    {-0.0801, -0.3908, 14.0720},
    {0.1960, 0.0669, 14.0638},
    {0.1960, 0.0669, 14.0638},
    {-0.0801, 0.0669, 14.0286},
    {-0.0801, 0.0669, 14.0286},
    {-0.2218, 0.4694, 14.0839},
    {-0.0801, 0.0669, 14.0286},
    {-0.0801, -0.3908, 14.0720},
    {-0.3740, 0.3908, 14.0885},
    {-0.0366, 0.0977, 14.0286},
    {-0.2651, -0.3928, 14.0724},
    {-0.4326, 0.2412, 14.0689},
    {0.1889, -0.0119, 14.0623},
    {-0.0455, 0.0939, 14.0286},
    {0.1889, -0.0119, 14.0623},
    {-0.0455, 0.0939, 14.0286},
    {-0.1645, 0.0367, 14.0556},
    {-0.0527, 0.0901, 14.0286},
    {0.1889, -0.0119, 14.0623},
    {-0.2651, -0.3928, 14.0724},
    {-0.0455, 0.0939, 14.0286},
    {-0.2336, -0.4124, 14.0724},
    {-0.0527, 0.0901, 14.0286},
    {0.1893, 0.0029, 14.0623},
    {-0.2336, -0.4124, 14.0724},
    {-0.1935, -0.5048, 14.0884},
    {-0.4326, 0.2412, 14.0689},
    {-0.0527, 0.0901, 14.0286},
    {-0.0455, 0.0939, 14.0286},
    {-0.1645, 0.0367, 14.0556},
    {0.1893, 0.0029, 14.0623},
    {0.1893, 0.0029, 14.0623},
    {-0.0400, 0.0964, 14.0286},
    {-0.0315, 0.0995, 14.0286},
    {-0.1043, 0.0044, 14.0286},
    {0.0000, 0.0000, 2.0000},
    {-0.1288, -0.0457, 1.8283},
    {-0.0288, -0.6494, 7.5514},
    {-0.8686, -0.8802, 1.2301},
    {-0.0265, -0.2656, 1.4858},
    {-0.6285, -0.9550, 1.5597},
    {-0.9653, -0.2098, 1.2628},
    {-0.4320, -0.4329, 1.6534},
    {-0.0032, -0.7218, 1.4056},
    {-0.8083, -0.2187, 1.2542},
    {-0.4652, -0.7146, 0.7296},
    {-0.7421, -0.8140, 2.3799},
    {-0.8685, -0.2881, 3.2967},
    {-0.7329, -0.8759, 2.1743},
    {-0.8367, -0.6575, 2.6067},
    {-0.8655, -0.2223, 2.6190},
    {-0.7131, -0.8268, 2.6190},
    {-0.8655, -0.2223, 2.1095},
    {-0.7131, -0.8268, 2.1095},
    {-0.8655, -0.2223, 2.5960},
    {-0.7131, -0.8268, 2.5960},
    {-0.8404, -0.9543, 2.6067},
    {-0.8662, -0.6655, 2.6067},
    {-0.4108, -0.9818, 2.6067},
    {-0.4071, -0.6850, 2.6067},
    {-0.3551, -0.9429, 2.6067},
    {-0.8655, -0.8077, 2.5764},
    {-0.4869, -0.6648, 0.9624},
    {-0.5336, -0.8947, 0.9656},
    {-0.5637, -0.6906, 0.9624},
    {-0.4869, -0.0973, 0.9624},
    {-0.5637, -0.1232, 0.9624},
    {-0.4869, -0.5840, 0.9624},
    {-0.5637, -0.6099, 0.9624},
    {-0.4869, -0.0737, 0.9624},
    {-0.5637, -0.0995, 0.9624},
    {-0.2675, -0.0409, 4.0423},
    {-0.7172, -0.9204, 2.8736},
    {-0.6107, -0.9285, 2.1173},
    {-0.4688, -0.6686, 2.5180},
    {-0.2644, -0.6227, 2.5606},
    {-0.6107, -0.1329, 2.5180},
    {-0.4112, -0.5902, 2.5180},
    {-0.7692, -0.0039, 2.5180},
    {-0.8364, -0.0486, 2.5180},
    {-0.4686, -0.8205, 2.5180},
    {-0.8364, -0.5594, 2.5180},
    {-0.4112, -0.0794, 2.5180},
    {-0.4686, -0.2227, 2.6740},
    {-0.7490, -0.9399, 2.5180},
    {-0.4686, -0.2227, 2.5606},
    {-0.6107, -0.9285, 2.6740},
    {-0.7768, -0.6227, 2.6740},
    {-0.2644, -0.6227, 2.6740},
    {-0.7768, -0.6227, 2.1173},
    {-0.2644, -0.6227, 2.1173},
    {-0.6107, -0.9285, 2.5606},
    {-0.7768, -0.6227, 2.5606},
    {-0.4686, -0.2227, 2.1173},
    {0.0000, 0.0000, 2.7745},
    {0.0000, 0.0000, 2.7745},
    {0.0000, 0.0000, 2.7745},
    {0.0000, 0.0000, 2.7745},
    {-0.0000, 0.0000, 2.7792},
    {-0.0000, 0.0000, 2.7792},
    {-0.0000, 0.0000, 2.7792},
    {-0.0000, 0.0000, 2.7792},
    {-0.0000, 0.0000, 2.7792},
    {-0.0000, 0.0000, 2.7792},
    {-0.0000, 0.0000, 2.7792},
    {-0.0000, 0.0000, 2.7792},
    {-0.0000, 0.0000, 2.7792},
    {-0.0000, -0.0000, 2.7792},
    {-0.0000, -0.0000, 2.7792},
    {0.0000, -0.0000, 2.7792},
    {0.0000, -0.0000, 2.7792},
    {-0.0000, 0.0000, 2.7792},
    {-0.0000, 0.0000, 2.7792},
    {0.0000, -0.0000, 2.7792},
    {-0.0000, 0.0000, 2.7792},
    {-0.0000, -0.0000, 2.7500},
    {0.0000, -0.0000, 2.7500},
    {0.0000, -0.0000, 2.7500},
    {-0.0000, -0.0000, 2.7500},
    {-0.0773, 0.0212, 9.5996},
    {-0.0031, -0.0049, 7.4162},
    {-0.0031, -0.0049, 7.4162},
    {-0.0031, -0.0049, 7.4162},
    {0.0049, -0.0031, 7.4162},
    {0.0049, -0.0031, 7.4162},
    {0.0049, -0.0031, 7.4162},
    {0.0031, 0.0049, 7.4162},
    {0.0031, 0.0049, 7.4162},
    {0.0031, 0.0049, 7.4162},
    {-72.8950, -60.5464, 7.2569},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {-0.8412, 0.6602, 1.0866},
    {-0.5844, -0.8956, 1.0866},
    {-0.0000, 0.0000, 2.2467},
    {-0.4324, 0.2525, 2.2342},
    {0.0044, 0.0130, 6.0276},
    {0.0044, 0.0130, 6.0276},
    {0.0042, 0.0131, 6.0276},
    {-0.0573, -0.5612, 2.8882},
    {-0.7693, -0.4484, 3.3126},
    {-0.7618, -0.7575, 2.7919},
    {-0.1752, -0.7993, 3.3405},
    {-0.4292, -0.5275, 1.9980},
    {-0.0000, 0.0000, 2.1491},
    {-0.0000, 0.0000, 2.1491},
    {-0.0000, 0.0000, 2.1491},
    {-0.0938, 0.8427, 2.3847},
    {-0.8313, -0.1669, 2.3847},
    {-0.8313, -0.1669, 2.3847},
    {-0.4017, 0.0031, 4.4192},
    {-0.4017, 0.0031, 4.4192},
    {0.4016, -0.0073, 4.4192},
    {0.0000, 0.0000, 2.5152},
    {-0.0005, -0.0002, 2.3793},
    {0.0000, 0.0000, 2.3793},
    {0.0000, -0.0000, 2.5152},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {-0.6084, 0.3886, 9.1051},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0064, -0.0866, 4.4307},
    {0.0064, -0.0866, 4.4307},
    {0.0064, -0.0866, 4.4307},
    {0.0064, -0.0866, 4.4307},
    {0.0064, -0.0866, 4.4307},
    {0.0064, -0.0866, 4.4307},
    {0.0064, -0.0866, 4.4307},
    {0.0064, -0.0866, 4.4307},
    {0.0064, -0.0866, 4.4307},
    {0.0269, -0.0825, 4.4307},
    {0.0336, -0.0801, 4.4307},
    {0.0355, -0.0792, 4.4307},
    {0.0416, -0.0762, 4.4307},
    {0.0440, -0.0748, 4.4307},
    {0.0369, -0.0786, 4.4307},
    {0.0168, -0.0851, 4.4307},
    {0.0196, -0.0846, 4.4307},
    {0.0172, -0.0851, 4.4307},
    {0.0141, -0.0856, 4.4307},
    {0.0028, -0.0868, 4.4307},
    {0.0108, -0.0861, 4.4307},
    {-0.0017, -0.0868, 4.4307},
    {-0.0029, -0.0867, 4.4307},
    {-0.0208, -0.0843, 4.4307},
    {-0.0105, -0.0862, 4.4307},
    {-0.0162, -0.0853, 4.4307},
    {-0.0290, -0.0818, 4.4307},
    {-0.0286, -0.0820, 4.4307},
    {-0.0292, -0.0817, 4.4307},
    {-0.0310, -0.0811, 4.4307},
    {-0.0286, -0.0820, 4.4307},
    {-0.0496, -0.0712, 4.4307},
    {-0.0467, -0.0732, 4.4307},
    {-0.2247, -0.1025, 5.3744},
    {-0.2334, -0.0806, 5.3744},
    {-0.2395, -0.0604, 5.3744},
    {-0.2449, -0.0321, 5.3744},
    {-0.2459, -0.0223, 5.3744},
    {-0.2455, 0.0264, 5.3744},
    {-0.2437, 0.0399, 5.3744},
    {-0.2308, 0.0879, 5.3744},
    {-0.2385, 0.0642, 5.3744},
    {-0.2263, 0.0989, 5.3744},
    {-0.2195, 0.1132, 5.3744},
    {-0.2120, 0.1267, 5.3744},
    {-0.1953, 0.1512, 5.3744},
    {-0.1807, 0.1683, 5.3744},
    {-0.1666, 0.1823, 5.3744},
    {-0.1586, 0.1893, 5.3744},
    {-0.1462, 0.1990, 5.3744},
    {-0.1000, 0.2258, 5.3744},
    {-0.1018, 0.2250, 5.3744},
    {-0.0666, 0.2378, 5.3744},
    {-0.0450, 0.2428, 5.3744},
    {-0.0432, 0.2431, 5.3744},
    {-0.0070, 0.2469, 5.3744},
    {0.0284, 0.2453, 5.3744},
    {0.0140, 0.2466, 5.3744},
    {0.0699, 0.2368, 5.3744},
    {0.1012, 0.2253, 5.3744},
    {0.0882, 0.2307, 5.3744},
    {0.0026, -0.0037, 2.1301},
    {0.0026, -0.0037, 2.1301},
    {-0.0006, 0.0045, 2.1301},
    {0.0005, -0.0045, 2.1301},
    {0.1320, 0.2714, 3.0488},
    {-0.0170, 0.0036, 2.9534},
    {-0.0170, 0.0036, 2.9534},
    {-0.2474, -0.1728, 3.0488},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.4998, -0.2609, 22.2461},
    {0.4998, -0.2609, 22.2461},
    {0.4998, -0.2609, 22.2461},
    {0.4998, -0.2609, 22.2461},
    {0.4998, -0.2609, 22.2461},
    {0.4998, -0.2609, 22.2461},
    {0.4998, -0.2609, 22.2461},
    {0.4998, -0.2609, 22.2461},
    {0.4998, -0.2609, 22.2461},
    {0.4998, -0.2609, 22.2461},
    {0.4998, -0.2609, 22.2461},
    {0.4998, -0.2609, 22.2461},
    {0.4998, -0.2609, 22.2461},
    {0.4998, -0.2609, 22.2461},
    {0.4998, -0.2609, 22.2461},
    {0.4998, -0.2609, 22.2461},
    {0.4998, -0.2609, 22.2461},
    {0.5634, -0.0213, 22.2461},
    {0.5610, 0.0563, 22.2461},
    {0.5610, 0.0563, 22.2461},
    {0.5610, 0.0563, 22.2461},
    {0.5416, 0.1567, 22.2461},
    {0.4998, -0.2609, 22.2461},
    {0.4998, -0.2609, 22.2461},
    {0.4998, -0.2609, 22.2461},
    {0.4998, -0.2609, 22.2461},
    {0.4998, -0.2609, 22.2461},
    {0.4998, -0.2609, 22.2461},
    {0.4998, -0.2609, 22.2461},
    {0.4998, -0.2609, 22.2461},
    {0.4998, -0.2609, 22.2461},
    {0.4998, -0.2609, 22.2461},
    {0.4998, -0.2609, 22.2461},
    {0.4998, -0.2609, 22.2461},
    {0.4998, -0.2609, 22.2461},
    {0.4998, -0.2609, 22.2461},
    {0.4998, -0.2609, 22.2461},
    {0.0131, 0.0003, 2.2732},
    {0.0131, -0.0007, 2.2732},
    {0.0128, -0.0026, 2.2732},
    {0.0123, -0.0044, 2.2732},
    {0.0118, -0.0056, 2.2732},
    {0.0114, -0.0065, 2.2732},
    {0.0105, -0.0078, 2.2732},
    {0.0101, -0.0084, 2.2732},
    {0.0102, -0.0081, 2.2732},
    {0.0079, -0.0104, 2.2732},
    {0.0073, -0.0109, 2.2732},
    {0.0052, -0.0120, 2.2732},
    {0.0049, -0.0122, 2.2732},
    {0.0037, -0.0126, 2.2732},
    {0.0032, -0.0127, 2.2732},
    {0.0100, -0.0136, 4.2030},
    {0.0110, -0.0128, 4.2030},
    {-0.0127, 0.0101, 2.2854},
    {0.0135, 0.0095, 1.9852},
    {0.0135, 0.0095, 1.9852},
    {-0.0063, -0.0069, 3.0001},
    {-0.0054, -0.0076, 3.0001},
    {0.0113, 0.0120, 1.9852},
    {0.0113, 0.0120, 1.9852},
    {0.0113, 0.0120, 1.9852},
    {-0.0061, -0.0150, 2.2854},
    {-0.0033, -0.0087, 3.0001},
    {-0.0033, -0.0087, 3.0001},
    {-0.0001, -0.0162, 2.2854},
    {-0.0001, -0.0162, 2.2854},
    {-0.0001, -0.0162, 2.2854},
    {0.0057, 0.0176, 13.9478},
    {0.0038, -0.0158, 2.2854},
    {0.0038, -0.0158, 2.2854},
    {-0.1678, -0.0980, 19.9283},
    {-0.1678, -0.0980, 19.9283},
    {-0.1678, -0.0980, 19.9283},
    {-0.1678, -0.0980, 19.9283},
    {-0.1678, -0.0980, 19.9283},
    {-0.0995, -0.1669, 19.9283},
    {-0.0995, -0.1669, 19.9283},
    {-0.0995, -0.1669, 19.9283},
    {-0.0995, -0.1669, 19.9283},
    {-0.0995, -0.1669, 19.9283},
    {-0.0995, -0.1669, 19.9283},
    {-0.0995, -0.1669, 19.9283},
    {-0.0995, -0.1669, 19.9283},
    {-0.0995, -0.1669, 19.9283},
    {-0.0995, -0.1669, 19.9283},
    {-0.0995, -0.1669, 19.9283},
    {0.0000, 0.0000, 2.0000},
    {-0.1619, -0.7212, 8.0768},
    {-0.3697, -0.6786, 10.2068},
    {0.2031, 0.7107, 8.0768},
    {0.6851, 0.2775, 8.0768},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0020, 0.0010, 2.2938},
    {-0.0020, -0.0009, 2.2938},
    {0.0135, -0.0040, 2.5290},
    {0.0052, 0.0134, 3.4037},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {-0.0011, -0.0012, 2.8643},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0157, 0.0060, 3.3282},
    {0.0157, 0.0060, 3.3282},
    {0.0000, 0.0000, 2.0000},
    {1.5714, -1.4781, 8.0931},
    {0.0140, 0.0086, 1.9852},
    {0.0140, 0.0089, 2.0154},
    {0.0140, 0.0090, 2.0264},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {-0.0010, -0.0021, 2.3785},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0025, 0.0010, 2.8007},
    {0.0000, 0.0000, 2.0000},
    {0.0068, 0.0052, 4.3539},
    {-0.0307, -0.2416, 5.5797},
    {-0.0446, 0.2395, 5.4568},
    {0.2455, -0.0265, 5.4792},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {-0.0958, -0.5825, 2.8361},
    {0.5092, -2.0964, 8.0931},
    {0.5092, -2.0964, 8.0931},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0157, 0.0060, 3.3282},
    {0.0157, 0.0060, 3.3282},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0032, 0.0029, 9.4543},
    {0.0167, -0.0187, 2.7836},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {-0.0020, -0.0009, 2.2938},
    {-1.8932, -1.0345, 8.0931},
    {0.0000, 0.0000, 2.0000},
    {-0.0003, 0.0035, 6.8350},
    {0.0033, 0.0130, 2.3065},
    {-0.0001, 0.0136, 2.1418},
    {0.5100, 0.3896, 1.9686},
    {0.5100, 0.3896, 1.9686},
    {0.0003, 0.0134, 2.3017},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.5100, 0.3896, 1.9686},
    {0.0038, 0.0134, 2.1585},
    {0.0112, 0.0084, 2.2930},
    {0.5100, 0.3896, 1.9686},
    {0.5100, 0.3896, 1.9686},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0045, 0.0134, 2.4936},
    {0.0142, -0.0019, 3.0491},
    {0.5100, 0.3896, 1.9686},
    {0.5100, 0.3896, 1.9686},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0033, 0.0134, 2.0003},
    {0.0077, 0.0114, 2.0003},
    {0.5100, 0.3896, 1.9686},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {-0.0018, 0.0136, 2.0471},
    {0.0033, 0.0134, 2.0003},
    {0.0029, 0.0134, 2.1158},
    {0.5100, 0.3896, 1.9686},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.5100, 0.3896, 1.9686},
    {0.5100, 0.3896, 1.9686},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.5100, 0.3896, 1.9686},
    {0.5100, 0.3896, 1.9686},
    {0.0000, 0.0000, 2.0000},
    {0.5100, 0.3896, 1.9686},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {-0.0016, 0.0137, 2.0003},
    {0.0000, 0.0000, 2.0000},
    {-0.0105, -0.0089, 2.0003},
    {0.0131, 0.0041, 2.0003},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.5100, 0.3896, 1.9686},
    {-0.0017, -0.0137, 2.0003},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.5100, 0.3896, 1.9686},
    {-0.0099, 0.0096, 2.0003},
    {-0.0002, 0.0138, 2.0003},
    {-0.0099, 0.0096, 2.0003},
    {0.0112, 0.0081, 2.0003},
    {0.0112, 0.0081, 2.0003},
    {0.5100, 0.3896, 1.9686},
    {0.5100, 0.3896, 1.9686},
    {0.5100, 0.3896, 1.9686},
    {0.0056, 0.0126, 2.0003},
    {0.0118, 0.0071, 2.0003},
    {-0.0107, 0.0087, 2.0003},
    {0.5100, 0.3896, 1.9686},
    {0.5100, 0.3896, 1.9686},
    {0.5100, 0.3896, 1.9686},
    {-0.0056, -0.0126, 2.0003},
    {-0.0090, -0.0104, 2.0003},
    {0.0000, 0.0000, 2.0000},
    {-0.0020, 0.0136, 2.0003},
    {0.5100, -0.2248, 5.5869},
    {0.5100, 0.3896, 1.9686},
    {0.0000, 0.0000, 2.0000},
    {0.5100, 0.3896, 1.9686},
    {0.5100, 0.3896, 1.9686},
    {0.5100, 0.3896, 1.9686},
    {0.0112, -0.0080, 6.0276},
    {0.0104, -0.0090, 6.0276},
    {0.0088, 0.0106, 6.0276},
    {0.0095, 0.0099, 6.0276},
    {0.0101, -0.0093, 6.0276},
    {0.0106, -0.0088, 6.0276},
    {0.0106, -0.0088, 6.0276},
    {0.0092, 0.0103, 6.0276},
    {-0.0097, -0.0098, 6.0276},
    {-0.0041, 0.0131, 6.0276},
    {-0.0092, -0.0103, 6.0276},
    {0.0076, 0.0114, 6.0276},
    {-0.0046, -0.0129, 6.0276},
    {-0.0058, -0.0125, 6.0276},
    {-0.0066, -0.0121, 6.0276},
    {-0.0070, -0.0118, 6.0276},
    {-0.0118, 0.0070, 6.0276},
    {0.0082, 0.0110, 6.0276},
    {0.0103, -0.0091, 6.0276},
    {-0.0104, 0.0090, 6.0276},
    {0.0114, -0.0076, 6.0276},
    {-0.0018, -0.0136, 6.0276},
    {-0.0126, 0.0055, 6.0276},
    {-0.0135, 0.0026, 6.0276},
    {-0.0124, 0.0060, 6.0276},
    {-0.0021, -0.0136, 6.0276},
    {-0.0128, 0.0051, 6.0276},
    {0.0033, 0.0134, 6.0276},
    {0.0137, 0.0003, 6.0276},
    {0.0137, 0.0008, 6.0276},
    {-0.0098, 0.0097, 6.0276},
    {0.0106, -0.0088, 6.0276},
    {-0.0018, -0.0136, 6.0276},
    {0.0030, 0.0134, 6.0276},
    {0.0021, 0.0136, 6.0276},
    {0.0103, -0.0086, 6.0526},
    {-0.0104, 0.0090, 6.0276},
    {-0.0101, 0.0093, 6.0276},
    {-0.0103, 0.0091, 6.0276},
    {-0.0094, 0.0100, 6.0276},
    {-0.0107, 0.0086, 6.0276},
    {-0.0096, 0.0098, 6.0276},
    {-0.0096, 0.0098, 6.0276},
    {-0.0093, 0.0102, 6.0276},
    {-0.0087, 0.0106, 6.0276},
    {-0.0081, 0.0111, 6.0276},
    {-0.0067, 0.0120, 6.0276},
    {0.0007, 0.0137, 6.0276},
    {0.0053, 0.0127, 6.0276},
    {0.0098, 0.0096, 6.0276},
    {0.0124, 0.0059, 6.0276},
    {0.0135, 0.0027, 6.0276},
    {0.0137, 0.0001, 6.0276},
    {0.0134, -0.0033, 6.0276},
    {0.0101, -0.0092, 6.0540},
    {0.0063, -0.0122, 6.0276},
    {0.0063, -0.0122, 6.0276},
    {0.0129, -0.0046, 6.0276},
    {-0.0137, -0.0008, 6.0276},
    {-0.0130, -0.0045, 6.0276},
    {-0.0088, -0.0106, 6.0276},
    {0.0137, -0.0014, 6.0276},
    {0.0108, 0.0085, 6.0276},
    {-0.0042, -0.0131, 6.0276},
    {0.0027, -0.0135, 6.0276},
    {0.0137, -0.0009, 6.0276},
    {-0.0041, 0.0131, 6.0276},
    {-0.0020, 0.0136, 6.0276},
    {0.0017, -0.0136, 6.0276},
    {-0.0018, -0.0136, 6.0276},
    {0.0122, -0.0064, 6.0276},
    {-0.0124, 0.0060, 6.0276},
    {0.0121, -0.0066, 6.0276},
    {0.0104, -0.0090, 6.0276},
    {0.0109, -0.0084, 6.0276},
    {0.0008, -0.0137, 6.0276},
    {-0.0130, 0.0044, 6.0276},
    {-0.0121, 0.0066, 6.0276},
    {0.0119, -0.0068, 6.0276},
    {0.0014, 0.0137, 6.0276},
    {-0.0130, 0.0044, 6.0276},
    {-0.0130, 0.0044, 6.0276},
    {-0.0123, 0.0062, 6.0276},
    {0.0124, -0.0060, 6.0276},
    {-0.0009, -0.0137, 6.0276},
    {-0.0134, 0.0030, 6.0276},
    {0.0003, -0.0137, 6.0276},
    {-0.0023, -0.0136, 6.0276},
    {-0.0135, 0.0026, 6.0276},
    {-0.0029, 0.0134, 6.0276},
    {-0.0031, 0.0134, 6.0276},
    {0.0029, -0.0134, 6.0276},
    {-0.0082, -0.0110, 6.0276},
    {0.0132, -0.0040, 6.0276},
    {-0.0113, 0.0078, 6.0276},
    {-0.0068, -0.0119, 6.0276},
    {-0.0118, 0.0070, 6.0276},
    {-0.0076, -0.0114, 6.0276},
    {0.0080, 0.0112, 6.0276},
    {-0.0075, 0.0115, 6.0276},
    {-0.0077, 0.0114, 6.0276},
    {0.0083, -0.0109, 6.0276},
    {0.0064, 0.0122, 6.0276},
    {0.0073, -0.0116, 6.0276},
    {0.0081, -0.0111, 6.0276},
    {0.0098, -0.0097, 6.0276},
    {0.0110, -0.0082, 6.0276},
    {0.0098, -0.0097, 6.0276},
    {0.0113, -0.0078, 6.0276},
    {0.0121, -0.0066, 6.0276},
    {0.0129, -0.0049, 6.0276},
    {-0.0121, 0.0066, 6.0276},
    {-0.0099, 0.0095, 6.0276},
    {-0.0099, 0.0095, 6.0276},
    {-0.0093, 0.0102, 6.0276},
    {-0.0071, 0.0118, 6.0276},
    {-0.0091, 0.0103, 6.0276},
    {-0.0137, -0.0003, 6.0276},
    {0.0033, 0.0134, 6.0276},
    {0.0009, 0.0137, 6.0276},
    {0.0030, 0.0134, 6.0276},
    {0.0007, 0.0137, 6.0276},
    {-0.0030, -0.0134, 6.0276},
    {0.0023, 0.0135, 6.0276},
    {0.0119, -0.0068, 6.0276},
    {-0.0051, -0.0128, 6.0276},
    {0.0107, -0.0086, 6.0276},
    {-0.0096, 0.0098, 6.0276},
    {0.0096, -0.0098, 6.0276},
    {-0.0087, 0.0106, 6.0276},
    {0.0093, -0.0102, 6.0276},
    {-0.0093, 0.0102, 6.0276},
    {0.0085, -0.0108, 6.0276},
    {0.0098, -0.0097, 6.0276},
    {0.0093, -0.0102, 6.0276},
    {0.0087, -0.0106, 6.0276},
    {0.0079, -0.0112, 6.0276},
    {0.0087, -0.0106, 6.0276},
    {0.0085, -0.0108, 6.0276},
    {0.0073, -0.0116, 6.0276},
    {0.0095, 0.0099, 6.0276},
    {-0.0088, -0.0106, 6.0276},
    {-0.0049, -0.0129, 6.0276},
    {0.0037, 0.0132, 6.0276},
    {-0.0122, 0.0064, 6.0276},
    {-0.0129, 0.0046, 6.0276},
    {0.0124, -0.0060, 6.0276},
    {0.0046, 0.0129, 6.0276},
    {-0.0046, -0.0129, 6.0276},
    {-0.0129, 0.0049, 6.0276},
    {0.0092, 0.0103, 6.0276},
    {-0.0084, -0.0109, 6.0276},
    {-0.0110, 0.0081, 6.0366},
    {0.0110, -0.0082, 6.0276},
    {-0.0116, 0.0073, 6.0537},
    {0.0137, -0.0014, 6.0276},
    {0.0109, -0.0084, 6.0276},
    {-0.0114, 0.0076, 6.0276},
    {-0.0112, 0.0080, 6.0276},
    {0.0107, -0.0086, 6.0276},
    {0.0099, -0.0095, 6.0276},
    {-0.0107, 0.0086, 6.0276},
    {-0.0137, -0.0013, 6.0276},
    {0.0104, -0.0090, 6.0276},
    {0.0103, -0.0091, 6.0276},
    {-0.0107, 0.0086, 6.0276},
    {-0.0112, 0.0080, 6.0276},
    {0.0104, -0.0090, 6.0276},
    {-0.0002, -0.0137, 6.0276},
    {-0.0106, 0.0088, 6.0276},
    {0.0014, 0.0137, 6.0276},
    {0.0107, -0.0086, 6.0276},
    {-0.0112, 0.0080, 6.0276},
    {-0.0103, 0.0091, 6.0276},
    {0.0104, -0.0090, 6.0276},
    {0.0085, -0.0108, 6.0276},
    {-0.0103, 0.0091, 6.0276},
    {0.0037, 0.0132, 6.0276},
    {0.0119, -0.0068, 6.0276},
    {-0.0070, -0.0118, 6.0276},
    {-0.0074, -0.0116, 6.0276},
    {0.0060, 0.0124, 6.0276},
    {0.0064, 0.0122, 6.0276},
    {-0.0076, -0.0114, 6.0276},
    {0.0064, 0.0122, 6.0276},
    {-0.0074, -0.0116, 6.0276},
    {0.0064, 0.0122, 6.0276},
    {0.0043, -0.0130, 6.0310},
    {-0.0110, 0.0082, 6.0276},
    {0.0036, -0.0133, 6.0276},
    {-0.0113, 0.0078, 6.0276},
    {0.0110, -0.0082, 6.0276},
    {0.0114, -0.0076, 6.0276},
    {-0.0116, 0.0074, 6.0276},
    {0.0119, -0.0068, 6.0276},
    {0.0109, -0.0084, 6.0276},
    {-0.0001, 0.0137, 6.0276},
    {0.0030, 0.0134, 6.0276},
    {0.0026, 0.0135, 6.0276},
    {-0.0120, -0.0067, 6.0276},
    {0.0056, -0.0125, 6.0276},
    {0.0003, -0.0137, 6.0276},
    {0.0130, -0.0044, 6.0276},
    {0.0111, 0.0081, 6.0276},
    {-0.0137, 0.0009, 6.0276},
    {-0.0111, -0.0081, 6.0276},
    {0.0085, -0.0108, 6.0276},
    {-0.0130, 0.0044, 6.0276},
    {0.0131, 0.0043, 6.0276},
    {-0.0106, 0.0088, 6.0276},
    {0.0091, -0.0103, 6.0276},
    {-0.0101, 0.0093, 6.0276},
    {0.0026, 0.0135, 6.0276},
    {0.0068, 0.0119, 6.0276},
    {-0.0074, -0.0116, 6.0276},
    {0.0112, -0.0080, 6.0276},
    {0.0064, 0.0122, 6.0276},
    {-0.0066, -0.0121, 6.0276},
    {0.0043, -0.0131, 6.0276},
    {-0.0028, -0.0135, 6.0276},
    {0.0137, -0.0014, 6.0276},
    {0.0097, 0.0098, 6.0276},
    {-0.0112, 0.0080, 6.0276},
    {0.0106, -0.0088, 6.0276},
    {0.0122, -0.0064, 6.0276},
    {-0.0137, -0.0003, 6.0276},
    {0.0112, -0.0080, 6.0276},
    {-0.0112, -0.0079, 6.0276},
    {-0.0037, -0.0132, 6.0276},
    {0.0131, -0.0042, 6.0276},
    {-0.0118, 0.0070, 6.0276},
    {0.0073, -0.0116, 6.0276},
    {-0.0026, -0.0135, 6.0276},
    {0.0030, 0.0134, 6.0276},
    {-0.0120, -0.0067, 6.0276},
    {0.0137, -0.0004, 6.0276},
    {0.0002, 0.0137, 6.0276},
    {0.0128, -0.0051, 6.0276},
    {-0.0015, 0.0137, 6.0276},
    {-0.0116, -0.0073, 6.0276},
    {-0.0137, 0.0002, 6.0276},
    {0.0072, 0.0117, 6.0276},
    {-0.0112, 0.0080, 6.0276},
    {-0.0072, -0.0117, 6.0276},
    {-0.0106, 0.0088, 6.0276},
    {0.0001, -0.0137, 6.0276},
    {0.0111, 0.0081, 6.0276},
    {0.0107, -0.0086, 6.0276},
    {-0.0122, 0.0064, 6.0276},
    {-0.0112, 0.0080, 6.0276},
    {-0.0078, -0.0113, 6.0276},
    {-0.0118, 0.0070, 6.0276},
    {0.0060, 0.0124, 6.0276},
    {0.0080, 0.0112, 6.0276},
    {0.0068, 0.0119, 6.0276},
    {0.0072, 0.0117, 6.0276},
    {0.0113, -0.0079, 6.0556},
    {0.0112, -0.0080, 6.0276},
    {-0.0074, -0.0116, 6.0276},
    {-0.0078, -0.0113, 6.0276},
    {-0.0070, -0.0118, 6.0276},
    {0.0064, 0.0122, 6.0276},
    {-0.0076, -0.0114, 6.0276},
    {0.0112, -0.0080, 6.0276},
    {0.0107, -0.0086, 6.0276},
    {0.0098, -0.0097, 6.0276},
    {0.0022, -0.0136, 6.0276},
    {0.0116, -0.0074, 6.0276},
    {-0.0076, -0.0114, 6.0276},
    {0.0068, 0.0119, 6.0276},
    {-0.0135, -0.0027, 6.0276},
    {-0.0129, 0.0049, 6.0276},
    {0.0083, -0.0109, 6.0276},
    {0.0091, -0.0103, 6.0276},
    {0.0025, -0.0135, 6.0276},
    {-0.0133, -0.0036, 6.0276},
    {-0.0137, -0.0005, 6.0276},
    {-0.0004, -0.0137, 6.0276},
    {0.0075, -0.0115, 6.0276},
    {-0.0095, -0.0099, 6.0276},
    {0.0074, 0.0116, 6.0276},
    {-0.0051, -0.0128, 6.0276},
    {-0.0101, 0.0093, 6.0276},
    {-0.0103, 0.0091, 6.0276},
    {0.0095, 0.0099, 6.0276},
    {-0.0107, 0.0086, 6.0276},
    {-0.0110, 0.0082, 6.0276},
    {-0.0035, -0.0133, 6.0276},
    {-0.0030, -0.0134, 6.0276},
    {-0.0105, -0.0089, 6.0276},
    {-0.0134, -0.0029, 6.0276},
    {0.0113, -0.0078, 6.0276},
    {0.0127, 0.0052, 6.0276},
    {-0.0109, 0.0084, 6.0276},
    {0.0093, -0.0102, 6.0276},
    {-0.0104, 0.0090, 6.0276},
    {0.0091, -0.0103, 6.0276},
    {-0.0137, -0.0008, 6.0276},
    {-0.0104, 0.0090, 6.0276},
    {0.0103, -0.0091, 6.0276},
    {0.0113, -0.0078, 6.0276},
    {-0.0093, 0.0102, 6.0276},
    {0.0081, -0.0111, 6.0276},
    {-0.0099, 0.0095, 6.0276},
    {0.0117, -0.0072, 6.0276},
    {-0.0131, 0.0042, 6.0276},
    {0.0137, -0.0016, 6.0276},
    {-0.0137, -0.0008, 6.0276},
    {0.0130, -0.0044, 6.0276},
    {-0.0132, 0.0040, 6.0276},
    {-0.0133, -0.0036, 6.0276},
    {0.0111, 0.0081, 6.0276},
    {-0.0132, -0.0038, 6.0276},
    {0.0137, 0.0008, 6.0276},
    {0.0005, -0.0137, 6.0276},
    {0.0055, 0.0126, 6.0276},
    {0.0013, -0.0137, 6.0276},
    {-0.0036, 0.0133, 6.0276},
    {0.0091, -0.0103, 6.0276},
    {-0.0109, 0.0084, 6.0276},
    {0.0110, -0.0082, 6.0276},
    {-0.0103, 0.0091, 6.0276},
    {0.0083, -0.0109, 6.0276},
    {-0.0076, -0.0114, 6.0276},
    {-0.0112, 0.0080, 6.0276},
    {0.0112, -0.0080, 6.0276},
    {0.0064, 0.0122, 6.0276},
    {0.0122, -0.0064, 6.0276},
    {-0.0129, 0.0046, 6.0276},
    {0.0137, 0.0015, 6.0276},
    {-0.0123, 0.0062, 6.0276},
    {0.0118, -0.0070, 6.0276},
    {0.0127, -0.0053, 6.0276},
    {-0.0126, 0.0055, 6.0276},
    {0.0000, 0.0000, 3.4066},
    {0.0000, 0.0000, 3.4066},
    {0.0000, 0.0000, 3.4066},
    {0.0000, 0.0000, 3.4066},
    {0.0000, 0.0000, 3.4066},
    {0.0000, 0.0000, 3.4066},
    {-0.0000, 0.0000, 3.4066},
    {0.0000, -0.0000, 3.4066},
    {-0.0000, 0.0000, 3.4066},
    {-0.0000, 0.0000, 8.1649},
    {0.0000, 0.0000, 6.0000},
    {-0.0000, -0.0000, 5.3017},
    {0.0000, 0.0000, 5.3017},
    {-0.0000, -0.0000, 5.3017},
    {0.0000, 0.0000, 5.3017},
    {0.0000, -0.0000, 3.3116},
    {0.0000, 0.0000, 3.2462},
    {-0.0000, 0.0000, 3.2462},
    {-0.0000, -0.0000, 9.8801},
    {0.0000, 0.0000, 12.2039},
    {0.0000, -0.0000, 12.2039},
    {-0.0000, 0.0000, 9.8801},
    {0.0000, -0.0000, 12.2039},
    {-0.0000, 0.0000, 9.8801},
    {-0.0000, 0.0000, 12.2039},
    {0.0000, -0.0000, 9.8801},
    {-0.0000, 0.0000, 12.2039},
    {0.0000, -0.0000, 9.8801},
    {-0.0000, 0.0000, 12.2039},
    {0.0000, -0.0000, 9.8801},
    {0.0000, -0.0000, 12.2039},
    {-0.0000, 0.0000, 9.8801},
    {0.3533, 0.9707, 6.5000},
    {0.0000, -0.0000, 11.3020},
    {0.0000, -0.0000, 12.3244},
    {0.0000, -0.0000, 9.8801},
    {-0.0000, 0.0000, 12.2039},
    {0.0000, -0.0000, 8.1649},
    {0.0000, -0.0000, 2.8492},
    {0.0000, -0.0000, 33.3147},
    {-0.0000, -0.0000, 4.6491},
    {-0.0295, 0.0084, 3.1598},
    {0.0000, -0.0000, 3.0338},
    {0.0000, 0.0000, 3.9723},
    {-0.0000, -0.0000, 1.8666},
    {-0.0000, 0.0000, 7.4339},
    {-0.0111, 0.0047, 7.3671},
    {0.0000, 0.0000, 3.5206},
    {-0.0003, -0.0004, 3.1384},
    {-0.0000, 0.0000, 7.4339},
    {0.0063, 0.0026, 7.3838},
    {-0.0000, 0.0000, 10.6200},
    {-0.0486, 0.0371, 10.4257},
    {0.0000, -0.0000, 12.0961},
    {0.0442, -0.0653, 11.7836},
    {0.0000, -0.0000, 12.1084},
    {-0.1222, 0.2484, 11.7960},
    {0.0000, -0.0000, 11.9655},
    {-0.0246, -0.0065, 11.9239},
    {-0.0000, -0.0000, 11.9655},
    {-0.3046, 0.1060, 11.9639},
    {-0.0000, 0.0000, 41.4604},
    {0.0090, -0.0289, 41.0530},
    {0.0001, -0.0000, 5.2290},
    {0.0324, -0.0199, 5.0612},
    {-0.0000, 0.0000, 6.2628},
    {0.0661, 0.0898, 6.1197},
    {-0.0000, 0.0000, 7.4339},
    {-0.0001, -0.0013, 7.3837},
    {-0.0000, 0.0000, 13.0775},
    {-0.0124, 0.0538, 12.9153},
    {0.0000, -0.0000, 13.0775},
    {0.0104, -0.0234, 12.9153},
    {-0.0000, 0.0000, 24.2500},
    {0.0003, -0.0003, 24.2099},
    {0.0000, 0.0000, 6.4726},
    {-0.0019, -0.0077, 6.2301},
    {-0.0000, 0.0000, 7.4339},
    {-0.0000, -0.0006, 7.4340},
    {0.0000, -0.0000, 8.7209},
    {0.0055, 0.0447, 8.5566},
    {0.0000, 0.0000, 6.9069},
    {0.0038, 0.0299, 6.7227},
    {0.0000, -0.0000, 18.9445},
    {-0.0188, -0.0154, 18.9443},
    {-0.0000, 0.0000, 7.8956},
    {-0.0129, 0.0067, 7.7639},
    {-0.0000, 0.0000, 6.2091},
    {-0.0214, -0.0142, 6.0420},
    {0.0000, 0.0000, 9.4344},
    {-0.0153, 0.0086, 9.2720},
    {0.0000, -0.0000, 8.6637},
    {-0.0072, -0.0097, 8.6235},
    {-0.0000, 0.0000, 12.6000},
    {-0.0120, 0.0084, 12.5499},
    {-0.0000, -0.0001, 8.9770},
    {0.0259, -0.0008, 8.9769},
    {0.0000, -0.0000, 6.9680},
    {0.0059, 0.0011, 6.9680},
    {-0.0000, 0.0000, 14.7211},
    {-0.0001, -0.0000, 13.2192},
    {0.0000, 0.0000, 5.8130},
    {0.2959, -0.0707, 5.9128},
    {0.0000, -0.0000, 6.9680},
    {-0.0361, 0.0270, 6.9679},
    {0.0000, 0.0001, 8.9770},
    {-0.0169, 0.0251, 8.9770},
    {0.0000, -0.0000, 4.9360},
    {0.2462, 0.0372, 3.9359},
    {-0.0000, -0.0000, 9.4354},
    {0.0098, 0.0105, 9.3856},
    {-0.0000, -0.0000, 15.7964},
    {0.0007, -0.0000, 15.7465},
    {0.0000, 0.0000, 40.4490},
    {-0.0002, -0.0001, 40.3990},
    {-0.0000, -0.0000, 19.6500},
    {-0.1665, -0.1571, 18.3134},
    {-0.0000, 0.0000, 7.0074},
    {0.0008, 0.0108, 6.8708},
    {-0.0000, 0.0000, 3.5206},
    {0.0003, 0.0001, 3.0806},
    {-0.0000, -0.0000, 4.8648},
    {-0.0049, -0.0105, 4.8648},
    {0.0000, -0.0000, 6.5136},
    {0.0386, 0.0002, 6.4129},
    {-0.0001, 0.0000, 4.6179},
    {0.1591, -0.0043, 2.8969},
    {-0.0000, 0.0001, 6.0802},
    {0.0018, -0.0002, 6.0301},
    {0.0000, -0.0000, 7.1907},
    {0.0140, 0.0073, 7.0965},
    {0.0000, -0.0000, 7.1907},
    {0.0163, 0.0616, 7.0647},
    {0.0000, 0.0000, 7.1907},
    {12.8468, 0.1522, 7.0647},
    {0.0000, 0.0000, 4.4858},
    {0.0000, 0.0000, 4.4858},
    {0.0000, -0.0000, 4.2158},
    {1.3279, 0.0149, 3.1797},
    {0.0000, -0.0000, 14.4716},
    {0.0000, -0.0000, 14.4716},
    {0.0000, -0.0000, 4.6394},
    {0.0580, -0.0040, 4.5893},
    {0.0050, 0.0050, -58.5000},
    {0.0050, 0.0050, -58.5000},
    {0.0050, 0.0050, -58.5000},
    {0.0050, 0.0050, -58.5000},
    {-0.0000, -0.0000, 3.8690},
    {0.0587, 0.0268, 3.8960},
    {-0.0000, 0.0000, 7.0074},
    {-0.0000, 0.0000, 7.0074},
    {0.0000, -0.0000, 7.0074},
    {-0.0495, 0.1113, 6.8715},
    {0.0000, 0.0001, 6.4290},
    {0.0586, 0.0079, 6.3847},
    {-0.0000, -0.0000, 5.6739},
    {-0.0320, -0.0090, 5.6236},
    {-0.0000, 0.0001, 9.7246},
    {-0.0289, -0.0065, 9.7870},
    {0.0000, 0.0000, 9.7246},
    {0.0003, -0.0003, 9.7869},
    {0.0000, 0.0001, 9.7246},
    {0.0141, 0.0133, 6.8724},
    {0.0000, -0.0001, 9.7246},
    {-0.0016, 0.0059, 9.7870},
    {0.0000, -0.0001, 7.0074},
    {0.0160, -0.0214, 6.8717},
    {-0.0000, 0.0001, 4.0868},
    {0.0600, 0.0122, 4.0368},
    {0.0000, -0.0001, 12.1689},
    {-0.0286, -0.1016, 10.2883},
    {0.0000, -0.0001, 4.6394},
    {0.0109, 0.0112, 4.5893},
    {0.0000, -0.0001, 11.2108},
    {0.0000, -0.0001, 11.2108},
    {0.0000, -0.0001, 6.1886},
    {0.0000, -0.0001, 6.1886},
    {0.0000, -0.0001, 22.3003},
    {0.0000, -0.0001, 22.3003},
    {0.0000, 0.0000, 3.0000},
    {0.0000, 0.0000, 3.0000},
    {0.0000, 0.0000, 4.4858},
    {0.0000, 0.0000, 4.4858},
    {-0.0000, -0.0000, 2.9783},
    {-0.1668, -0.0595, 2.9420},
    {0.0000, 0.0000, 16.0049},
    {0.0000, 0.0000, 16.0049},
    {0.0000, -0.0001, 18.0079},
    {0.0000, -0.0001, 18.0079},
    {0.0000, -0.0000, 4.4858},
    {0.0000, -0.0000, 4.4858},
    {-0.0000, -0.0000, 4.4858},
    {-0.0000, -0.0000, 4.4858},
    {0.0000, 0.0000, 3.0000},
    {0.0000, 0.0000, 3.0000},
    {0.0000, 0.0000, 3.0000},
    {0.0000, 0.0000, 3.0000},
    {-0.0000, -0.0000, 3.5206},
    {-0.0366, -0.0009, 3.1093},
    {0.0000, -0.0001, 4.4555},
    {0.0157, 0.0832, 4.4555},
    {-0.0000, -0.0001, 4.8648},
    {0.0033, -0.2265, 4.8649},
    {-0.0000, 0.0001, 7.0074},
    {-0.1158, -0.0416, 6.8718},
    {-0.0000, 0.0000, 4.5745},
    {-0.0000, 0.0000, 4.5745},
    {0.0924, 0.1351, 3.7554},
    {-0.0000, -0.0000, 3.7554},
    {0.0000, 0.0000, 5.6767},
    {0.0000, 0.0000, 5.6767},
    {0.0001, 0.0000, 3.0747},
    {0.0001, 0.0000, 3.0747},
    {0.0000, 0.0000, 5.6833},
    {-0.0014, 0.0056, 5.5035},
    {0.0000, 0.0000, 5.6833},
    {-0.0014, 0.0054, 5.5035},
    {-0.0000, 0.0000, 6.1527},
    {-0.0011, -0.2221, 5.8672},
    {-0.0000, 0.0000, 6.1527},
    {-0.0009, -0.2218, 5.8671},
    {-0.0000, 0.0000, 5.8622},
    {0.0046, -0.0000, 5.5755},
    {-0.0000, 0.0000, 5.8622},
    {0.0041, -0.0000, 5.5754},
    {0.0000, 0.0000, 5.6833},
    {0.0205, 0.0054, 5.5006},
    {0.0000, -0.0000, 6.1527},
    {0.0011, 0.0067, 5.8671},
    {0.0000, 0.0000, 5.6833},
    {0.0208, 0.0054, 5.5006},
    {-0.0001, 0.0001, 4.0403},
    {-0.0331, 0.1391, 3.5487},
    {0.0000, -0.0001, 2.9397},
    {0.0000, -0.0001, 2.9397},
    {-0.0000, -0.0000, 8.5831},
    {-0.0288, 0.0014, 8.1972},
    {-0.0001, -0.0001, 3.1458},
    {-0.0001, -0.0001, 3.1458},
    {-0.0000, -0.0000, 5.1305},
    {0.0002, -0.0108, 4.6865},
    {-0.0000, -0.0001, 2.0679},
    {-0.0000, -0.0001, 2.0679},
    {-0.0000, -0.0001, 4.7899},
    {0.0002, 0.0572, 4.7397},
    {0.0001, 0.0001, 2.8163},
    {0.0001, 0.0001, 2.8163},
    {0.0000, -0.0001, 5.0509},
    {-0.0229, 0.0164, 5.0010},
    {-0.0000, -0.0001, 2.0540},
    {-0.0000, -0.0001, 2.0540},
    {0.0000, -0.0000, 6.7353},
    {-0.0259, -0.0222, 6.6852},
    {-0.0000, 0.0000, 11.8399},
    {0.1906, 0.1113, 11.4853},
    {0.0000, -0.0000, 11.8399},
    {-0.1904, -0.1215, 11.4854},
    {-0.0000, 0.0000, 4.8648},
    {-1.1578, 0.0092, 4.8648},
    {-0.0001, 0.0000, 5.0509},
    {-0.0142, 0.0033, 5.0008},
    {0.0000, -0.0000, 8.5831},
    {-0.0016, 0.1239, 8.2662},
    {0.0001, 0.0000, 11.5774},
    {0.0005, -0.0122, 11.6445},
    {-0.0000, 0.0001, 11.5774},
    {0.0119, -0.0002, 11.5686},
    {-0.0000, 0.0000, 4.5916},
    {0.0081, 0.0404, 4.5415},
    {0.0000, 0.0000, 6.3130},
    {0.0000, 0.0000, 6.3130},
    {0.0000, 0.0000, 3.9862},
    {0.0000, 0.0000, 3.9862},
    {0.0000, 0.0000, 3.7601},
    {0.0000, 0.0000, 3.7601},
    {0.0000, -0.0000, 5.6508},
    {0.0000, -0.0000, 5.6508},
    {-0.0000, 0.0000, 3.6533},
    {-0.0000, 0.0000, 3.6533},
    {0.0000, 0.0000, 6.3130},
    {0.0000, 0.0000, 6.3130},
    {0.0000, 0.0000, 3.7601},
    {0.0000, 0.0000, 3.7601},
    {0.0000, 0.0000, 3.7601},
    {0.0000, 0.0000, 3.7601},
    {-0.0000, 0.0000, 6.3130},
    {-0.0000, 0.0000, 6.3130},
    {-0.0000, -0.0001, 2.7933},
    {-0.0164, 0.0140, 2.8134},
    {-0.0000, 0.0000, 3.1090},
    {0.0397, 0.0407, 3.0036},
    {-0.0001, 0.0000, 3.1090},
    {0.0079, 0.0093, 2.9929},
    {0.0000, -0.0000, 4.1010},
    {0.0727, 0.0585, 3.9233},
    {-0.0000, 0.0000, 4.1010},
    {0.0047, -0.0073, 3.9234},
    {0.0000, 0.0000, 4.1010},
    {-0.0587, 0.0725, 3.9233},
    {0.0000, 0.0000, 4.1010},
    {-0.0585, 0.0723, 3.9234},
    {-0.0000, -0.0000, 5.6739},
    {0.0000, -0.0002, 5.6237},
    {0.0000, 0.0000, 8.7595},
    {-0.0056, 0.0058, 8.7615},
    {0.0000, -0.0000, 8.4741},
    {-0.0099, -0.0035, 7.4821},
    {-0.0000, 0.0000, 5.8704},
    {0.0068, 0.0386, 5.8707},
    {-0.0000, 0.0000, 6.0850},
    {0.0226, -0.0003, 6.1192},
    {-0.0000, 0.0000, 4.3674},
    {0.0014, -0.0002, 3.9698},
    {-0.0000, 0.0000, 4.7983},
    {-0.0054, -0.0340, 4.2962},
    {0.0000, -0.0000, 5.3324},
    {0.0356, -0.0048, 5.3323},
    {0.0000, -0.0000, 5.6833},
    {-0.0156, -0.0055, 5.1712},
    {-0.0000, 0.0000, 4.9640},
    {0.0162, -0.1544, 4.9139},
    {0.0000, 0.0000, 4.7922},
    {0.0824, 0.0386, 4.7920},
    {0.0000, -0.0000, 4.8944},
    {0.0022, 0.0529, 4.4148},
    {0.0000, 0.0000, 3.9291},
    {-0.0005, 0.0092, 3.5340},
    {-0.0000, -0.0000, 3.9291},
    {0.0112, 0.0615, 3.8193},
    {-0.0000, -0.0000, 3.9291},
    {0.0109, 0.0616, 3.8193},
    {0.0000, -0.0000, 5.6833},
    {-0.0157, -0.0053, 5.1712},
    {0.0000, 0.0000, 4.9640},
    {0.0161, -0.1545, 4.9138},
    {-0.0000, -0.0000, 3.9291},
    {0.0114, 0.0616, 3.8194},
    {-0.0000, -0.0000, 3.9291},
    {0.0112, 0.0616, 3.8193},
    {-0.0000, -0.0000, 5.3324},
    {0.0355, -0.0048, 5.3323},
    {0.0000, 0.0000, 4.7922},
    {0.0828, 0.0382, 4.7921},
    {0.0000, -0.0000, 4.8944},
    {0.0020, 0.0526, 4.4149},
    {0.0000, 0.0000, 3.9291},
    {-0.0005, 0.0093, 3.5340},
    {-0.0000, -0.0000, 3.9291},
    {0.0114, 0.0616, 3.8192},
    {-0.0000, -0.0000, 3.9291},
    {0.0110, 0.0616, 3.8193},
    {0.0000, -0.0000, 3.9291},
    {0.0110, 0.0616, 3.8193},
    {0.0000, -0.0000, 3.9291},
    {0.0112, 0.0615, 3.8193},
    {0.0000, 0.0000, 5.3324},
    {-0.0090, 0.0310, 5.3322},
    {0.0000, -0.0000, 4.9640},
    {-0.0197, 0.1762, 4.9138},
    {0.0000, 0.0000, 4.9640},
    {0.0161, -0.1544, 4.9139},
    {-0.0000, 0.0000, 4.7983},
    {-0.0055, -0.0338, 4.2962},
    {-0.0000, 0.0000, 4.3674},
    {0.0010, 0.0001, 3.9699},
    {0.0000, -0.0000, 4.8944},
    {0.0026, 0.0526, 4.4149},
    {-0.0000, 0.0000, 3.9291},
    {-0.0008, 0.0095, 3.5340},
    {0.0000, 0.0000, 3.9291},
    {-0.0007, 0.0093, 3.5340},
    {-0.0000, 0.0001, 11.5774},
    {-0.0103, -0.0265, 11.5538},
    {-0.0000, 0.0001, 11.5774},
    {-0.0116, -0.0001, 11.5539},
    {0.0000, -0.0001, 2.7933},
    {0.0806, -0.0473, 2.7702},
    {-0.0000, -0.0000, 2.7933},
    {0.0049, -0.0303, 2.7931},
    {-0.0000, -0.0000, 3.5206},
    {0.0001, 0.0070, 3.0742},
    {0.0000, 0.0000, 2.7933},
    {0.0018, 0.1216, 2.6879},
    {0.0000, 0.0000, 7.9407},
    {0.0223, 0.4172, 7.8759},
    {0.0000, -0.0000, 7.1064},
    {0.0442, -0.3199, 6.8918},
    {-0.0000, 0.0001, 7.4911},
    {0.2937, 0.0102, 7.2765},
    {0.0000, -0.0000, 7.2069},
    {-0.1753, 0.0526, 6.8315},
    {0.0001, -0.0001, 7.9407},
    {0.0095, 0.4371, 7.8765},
    {-0.0001, -0.0000, 7.1064},
    {0.0041, -0.3422, 6.8918},
    {0.0000, -0.0001, 7.2091},
    {0.1037, 0.0358, 6.8353},
    {0.0000, -0.0000, 7.9416},
    {0.0502, 0.2661, 7.8759},
    {-0.0000, -0.0000, 6.9715},
    {0.0720, 0.0487, 6.8475},
    {-0.0000, -0.0000, 7.2596},
    {-0.0284, 0.0239, 7.0602},
    {0.0000, -0.0001, 7.2316},
    {-0.0382, -0.0187, 7.0461},
    {-0.0000, 0.0000, 7.2596},
    {0.0501, 0.0418, 6.9900},
    {0.0001, -0.0000, 8.8762},
    {-0.0099, 0.0599, 8.5772},
    {-0.0001, 0.0001, 8.8714},
    {-0.0076, 12.7935, 8.7060},
    {0.0001, 0.0000, 8.8173},
    {-0.0332, 0.0025, 8.6362},
    {-0.0000, 0.0000, 7.9407},
    {-0.0582, -0.3271, 7.8762},
    {-0.0000, 0.0001, 7.1064},
    {0.0411, 0.3704, 6.8918},
    {-0.0000, -0.0000, 7.5863},
    {0.0008, 1.2231, 7.5863},
    {-0.0000, -0.0000, 7.5863},
    {0.0002, 1.1714, 7.5863},
    {-0.0000, 0.0000, 7.9407},
    {0.0221, 0.4172, 7.8759},
    {0.0000, -0.0000, 7.1064},
    {-0.0703, -0.3681, 6.8919},
    {0.0000, 0.0000, 2.3486},
    {0.0000, 0.0000, 2.3486},
    {0.0000, -0.0000, 8.6796},
    {0.0000, -0.0000, 8.6796},
    {0.0000, -0.0000, 10.1146},
    {0.0000, -0.0000, 10.1146},
    {-0.0000, 0.0000, 11.7561},
    {-0.0000, 0.0000, 11.7561},
    {0.0000, -0.0000, 11.8311},
    {0.0000, -0.0000, 11.8311},
    {-0.0000, 0.0000, 11.4581},
    {-0.0000, 0.0000, 11.4581},
    {0.0000, 0.0001, 6.0013},
    {0.0000, 0.0001, 6.0013},
    {-0.0000, -0.0000, 4.3666},
    {-0.5279, 0.0462, 4.2753},
    {0.0000, -0.0000, 12.8328},
    {-3.6933, -0.0002, 11.7688},
    {-0.0000, -0.0000, 10.6821},
    {0.0048, -0.6580, 10.4130},
    {0.0001, -0.0000, 7.3072},
    {-0.0619, -0.1308, 6.8653},
    {-0.0000, 0.0000, 6.4183},
    {-0.0572, 0.0821, 6.3026},
    {-0.0000, -0.0000, 6.2044},
    {0.0270, -0.0087, 6.1682},
    {-0.0000, -0.0000, 7.5434},
    {-0.0003, -0.5242, 7.3392},
    {-0.0000, -0.0000, 9.4025},
    {-0.0052, 0.0382, 9.3623},
    {-0.0000, 0.0000, 6.4733},
    {-0.0785, -0.0906, 6.4530},
    {-0.0001, -0.0001, 7.3848},
    {-0.3716, -0.4576, 7.2338},
    {0.0000, 0.0001, 8.8589},
    {-0.0321, -0.0024, 8.8256},
    {0.0000, 0.0001, 7.3152},
    {0.4911, -0.0438, 6.9023},
    {0.0000, -0.0000, 4.9792},
    {0.0005, 0.0037, 4.8141},
    {0.0000, 0.0000, 6.5221},
    {0.0381, -0.0876, 6.4213},
    {0.0000, -0.0000, 24.9610},
    {0.0593, -0.6243, 20.2696},
    {0.0000, 0.0000, 5.4299},
    {0.0336, 0.0143, 5.3800},
    {0.0001, -0.0000, 12.7977},
    {0.0022, 0.0340, 8.7210},
    {-0.0000, -0.0000, 5.4299},
    {0.0426, -0.2336, 5.3798},
    {-0.0000, 0.0000, 6.4734},
    {-0.0219, -0.5535, 6.4532},
    {0.0000, -0.0001, 6.4100},
    {0.0260, -0.0405, 6.2942},
    {-0.0000, 0.0001, 9.3915},
    {-0.5587, 0.0073, 9.0606},
    {-0.0000, 0.0000, 6.4733},
    {0.0071, 0.0352, 6.4543},
    {0.0000, 0.0000, 7.5434},
    {0.1325, -0.0008, 7.3274},
    {0.0000, 0.0000, 5.4299},
    {0.0335, 0.0143, 5.3798},
    {0.0000, 0.0000, 5.4299},
    {0.0333, 0.0143, 5.3798},
    {-0.0000, 0.0001, 6.4100},
    {-0.0403, -0.0153, 6.2942},
    {-0.0000, -0.0000, 5.4216},
    {0.0023, -0.0064, 5.3815},
    {-0.0000, 0.0000, 7.3071},
    {-0.4387, 0.2422, 6.8355},
    {0.0000, -0.0000, 9.4109},
    {0.0215, -0.4799, 9.3708},
    {0.0000, -0.0000, 7.3923},
    {0.1135, 0.4561, 7.1148},
    {0.0000, -0.0001, 5.2289},
    {-0.0020, -0.0020, 4.5863},
    {-0.0000, 0.0000, 9.3917},
    {-0.4493, 0.4287, 9.1816},
    {0.0000, -0.0000, 5.4006},
    {0.6620, 0.0191, 5.1752},
    {0.0000, 0.0001, 9.3917},
    {0.0176, -0.0377, 9.1031},
    {0.0000, 0.0001, 9.4028},
    {0.1109, -0.0049, 9.3527},
    {0.0000, -0.0000, 5.3988},
    {0.0051, 0.0322, 5.2055},
    {-0.0000, -0.0000, 7.3071},
    {-0.4755, -0.4247, 6.9011},
    {-0.0146, -0.0767, 5.4294},
    {-0.0055, 0.1606, 5.3894},
    {0.0001, 0.0000, 11.5774},
    {0.0002, -0.0122, 11.6447},
    {0.0000, -0.0000, 3.5206},
    {0.0000, -0.0000, 3.5206},
    {-0.0000, 0.0001, 6.2343},
    {-0.0000, 0.0001, 6.2343},
    {-0.0000, 0.0001, 2.7933},
    {-0.0000, 0.0001, 2.7933},
    {0.0000, 0.0000, 5.2223},
    {0.0000, 0.0000, 5.2223},
    {0.0000, 0.0000, 5.5279},
    {0.0000, 0.0000, 5.5279},
    {0.0000, -0.0000, 4.5916},
    {0.0000, -0.0000, 4.5916},
    {-0.0000, 0.0001, 3.3426},
    {-0.0000, 0.0001, 3.3426},
    {0.0000, -0.0000, 2.7933},
    {0.0000, -0.0000, 2.7933},
    {0.0001, 0.0001, 2.7933},
    {0.0001, 0.0000, 2.7933},
    {-0.0000, -0.0000, 12.7076},
    {-0.0000, -0.0000, 12.7076},
    {0.0000, 0.0000, 16.6395},
    {0.0000, 0.0000, 16.6395},
    {0.0000, -0.0000, 2.9985},
    {0.0000, -0.0000, 2.9985},
    {0.0000, -0.0000, 9.1464},
    {0.0000, -0.0000, 9.1464},
    {0.0000, -0.0001, 9.3771},
    {0.0000, -0.0001, 9.3771},
    {0.0000, 0.0000, 10.0413},
    {0.0000, 0.0000, 10.0413},
    {-0.0000, 0.0000, 3.7233},
    {-0.0000, 0.0000, 3.7233},
    {0.0000, -0.0000, 4.2456},
    {0.0000, -0.0000, 4.2456},
    {-0.0001, -0.0000, 44.9948},
    {-0.0001, -0.0000, 44.9948},
    {-0.0000, 0.0000, 5.0954},
    {-0.0000, 0.0000, 5.0954},
    {-0.0000, 0.0000, 5.9738},
    {-0.0000, 0.0000, 5.9738},
    {-0.0001, 0.0000, 50.4362},
    {-0.0001, 0.0000, 50.4362},
    {-0.0000, -0.0001, 42.3022},
    {-0.0000, -0.0001, 42.3022},
    {-0.0000, 0.0000, 29.4479},
    {-0.0000, 0.0000, 29.4479},
    {0.0000, -0.0000, 5.6769},
    {0.0000, -0.0000, 5.6769},
    {-0.0000, 0.0000, 2.9576},
    {-0.0000, 0.0000, 2.9576},
    {-0.0000, 0.0000, 6.3301},
    {-0.0000, 0.0000, 6.3301},
    {-0.0000, 0.0000, 6.3301},
    {-0.0000, 0.0000, 6.3301},
    {0.0000, -0.0001, 4.8805},
    {0.0000, -0.0001, 4.8805},
    {0.0000, 0.0000, 6.3300},
    {0.0000, 0.0000, 6.3300},
    {0.0000, 0.0000, 6.3300},
    {0.0000, 0.0000, 6.3300},
    {0.0000, 0.0000, 4.1228},
    {0.0000, 0.0000, 4.1228},
    {-0.0000, -0.0000, 10.0538},
    {-0.0000, -0.0000, 10.0538},
    {-0.0001, 0.0000, 2.6059},
    {-0.0001, 0.0000, 2.6059},
    {0.0001, 0.0000, 10.7322},
    {0.0001, 0.0000, 10.7322},
    {-0.0001, 0.0000, 7.1780},
    {-0.0001, 0.0000, 7.1780},
    {0.0000, 0.0000, 8.1550},
    {0.0000, 0.0000, 8.1550},
    {-0.0000, -0.0000, 11.9244},
    {-0.0000, -0.0000, 11.9244},
    {-0.0000, 0.0000, 4.9506},
    {-0.0000, 0.0000, 4.9506},
    {-0.0001, 0.0000, 9.8715},
    {-0.0001, 0.0000, 9.8715},
    {0.0000, 0.0000, 3.3866},
    {0.0000, 0.0000, 3.3866},
    {0.0000, 0.0001, 8.9037},
    {0.0000, 0.0001, 8.9037},
    {-0.0000, -0.0001, 10.7229},
    {-0.0000, -0.0001, 10.7229},
    {0.0000, 0.0000, 11.6038},
    {0.0000, 0.0000, 11.6038},
    {0.0000, 0.0000, 11.8619},
    {0.0000, 0.0000, 11.8619},
    {-0.0001, 0.0000, 6.7975},
    {-0.0001, 0.0000, 6.7975},
    {0.0000, 0.0000, 4.5967},
    {0.0000, 0.0000, 4.5967},
    {0.0000, 0.0000, 9.8192},
    {0.0000, 0.0000, 9.8192},
    {-0.0000, -0.0000, 7.1001},
    {-0.0000, -0.0000, 11.1367},
    {0.0001, 0.0000, 10.6759},
    {0.0001, 0.0000, 10.6759},
    {0.0000, 0.0000, 8.1922},
    {0.0000, 0.0000, 8.1922},
    {0.0000, -0.0000, 8.3081},
    {0.0000, -0.0000, 8.3081},
    {0.0000, 0.0001, 11.3427},
    {0.0000, 0.0001, 11.3427},
    {0.0000, -0.0000, 6.8314},
    {0.0000, -0.0000, 6.8314},
    {-0.0000, -0.0000, 5.4614},
    {-0.0000, -0.0000, 5.4614},
    {-0.0000, 0.0000, 5.3837},
    {-0.0000, 0.0000, 5.3837},
    {0.0000, -0.0000, 9.9831},
    {0.0000, -0.0000, 9.9831},
    {-0.0000, 0.0000, 11.5445},
    {-0.0000, 0.0000, 11.5445},
    {-0.0000, -0.0001, 3.0902},
    {-0.0000, -0.0001, 3.0902},
    {0.0000, -0.0001, 10.4757},
    {0.0000, -0.0001, 10.4757},
    {0.0000, 0.0001, 8.1841},
    {0.0000, 0.0001, 8.1841},
    {-0.0000, 0.0001, 23.7772},
    {-0.0000, 0.0001, 23.7772},
    {-0.0000, -0.0001, 26.6211},
    {-0.0000, -0.0001, 26.6211},
    {-0.0000, 0.0001, 42.5896},
    {-0.0000, 0.0001, 42.5896},
    {0.0000, 0.0001, 10.7663},
    {0.0000, 0.0001, 10.7663},
    {0.0000, 0.0001, 32.8365},
    {0.0000, 0.0001, 32.8365},
    {-0.0000, 0.0001, 30.2641},
    {-0.0000, 0.0001, 30.2641},
    {-0.0000, 0.0001, 33.9944},
    {-0.0000, 0.0001, 33.9944},
    {-0.0000, -0.0001, 23.9007},
    {-0.0000, -0.0001, 23.9007},
    {-0.0001, 0.0000, 6.3301},
    {-0.0001, 0.0000, 6.3301},
    {-0.0001, 0.0000, 6.3301},
    {-0.0001, 0.0000, 6.3301},
    {0.0001, 0.0001, 6.3300},
    {0.0001, 0.0001, 6.3300},
    {-0.0001, 0.0001, 6.3300},
    {-0.0001, 0.0001, 6.3300},
    {0.0000, 0.0000, 1.5004},
    {0.0000, 0.0000, 1.5004},
    {-0.0000, 0.0000, 6.3300},
    {-0.0000, 0.0000, 6.3300},
    {0.0000, 0.0000, 6.3300},
    {0.0000, 0.0000, 6.3300},
    {-0.0000, 0.0001, 3.8085},
    {-0.0000, 0.0001, 3.8085},
    {0.0001, -0.0000, 3.3680},
    {0.0001, -0.0000, 3.3680},
    {0.0001, -0.0000, 3.3680},
    {0.0001, -0.0000, 3.3680},
    {0.0000, -0.0001, 5.6436},
    {0.0000, -0.0001, 5.6436},
    {-0.0000, 0.0001, 5.2685},
    {-0.0000, 0.0001, 5.2685},
    {-0.0001, -0.0001, 5.2685},
    {-0.0001, -0.0001, 5.2685},
    {-0.0001, -0.0001, 5.6436},
    {-0.0001, -0.0001, 5.6436},
    {0.0000, -0.0000, 4.6735},
    {0.0000, -0.0000, 4.6735},
    {0.0000, -0.0000, 6.3300},
    {0.0000, -0.0000, 6.3300},
    {-0.0000, -0.0000, 6.3300},
    {-0.0000, -0.0000, 6.3300},
    {-0.0000, 0.0001, 6.0802},
    {-0.0000, 0.0001, 6.0802},
    {-0.0000, 0.0000, 2.5349},
    {-0.0000, 0.0000, 2.5349},
    {0.0000, 0.0000, 1.5569},
    {0.0000, 0.0000, 1.5569},
    {-0.0000, 0.0000, 2.1811},
    {-0.0000, 0.0000, 2.1811},
    {0.0000, -0.0000, 3.5275},
    {0.0000, -0.0000, 3.5275},
    {-0.0000, -0.0001, 3.5163},
    {-0.0000, -0.0001, 3.5163},
    {-0.0000, -0.0000, 5.7866},
    {-0.0000, -0.0000, 5.7866},
    {-0.0000, 0.0000, 4.2866},
    {-0.0000, 0.0000, 4.2866},
    {0.0000, 0.0000, 3.8726},
    {0.0000, 0.0000, 3.8726},
    {0.0000, 0.0001, 2.5993},
    {0.0000, 0.0001, 2.5993},
    {0.0000, 0.0001, 2.8655},
    {0.0000, 0.0001, 2.8655},
    {-0.0000, -0.0000, 6.7059},
    {-0.0000, -0.0000, 6.7059},
    {0.0000, 0.0000, 2.8948},
    {0.0000, 0.0000, 2.8948},
    {-0.0000, -0.0000, 3.0126},
    {-0.0000, -0.0000, 3.0126},
    {0.0000, -0.0000, 8.2208},
    {0.0000, -0.0000, 8.2208},
    {0.0001, -0.0000, 2.5930},
    {0.0001, -0.0000, 2.5930},
    {0.0000, 0.0000, 3.8631},
    {0.0000, 0.0000, 3.8631},
    {-0.0001, -0.0001, 4.4700},
    {-0.0001, -0.0001, 4.4700},
    {-0.0000, 0.0000, 4.1148},
    {-0.0000, 0.0000, 4.1148},
    {-0.0001, 0.0000, 4.4700},
    {-0.0001, 0.0000, 4.4700},
    {-0.0000, -0.0001, 3.9907},
    {-0.0000, -0.0001, 3.9907},
    {-0.0000, 0.0000, 1.6542},
    {-0.0000, 0.0000, 1.6542},
    {0.0001, 0.0000, 2.8725},
    {0.0001, 0.0000, 2.8725},
    {0.0000, 0.0000, 2.8326},
    {0.0000, 0.0000, 2.8326},
    {0.0000, 0.0000, 4.0697},
    {0.0000, 0.0000, 4.0697},
    {-0.0000, 0.0000, 1.6435},
    {-0.0000, 0.0000, 1.6435},
    {0.0000, -0.0000, 1.9823},
    {0.0000, -0.0000, 1.9823},
    {0.0000, 0.0000, 8.6775},
    {0.0000, 0.0000, 8.6775},
    {0.0000, 0.0001, 8.4429},
    {0.0000, 0.0001, 8.4429},
    {0.0000, 0.0000, 13.4603},
    {0.0000, 0.0000, 13.4603},
    {-0.0000, -0.0001, 9.6568},
    {-0.0000, -0.0001, 9.6568},
    {0.0000, 0.0001, 9.6346},
    {0.0000, 0.0001, 9.6346},
    {0.0000, -0.0001, 12.7614},
    {0.0000, -0.0001, 12.7614},
    {0.0000, -0.0001, 5.6757},
    {0.0000, -0.0001, 5.6757},
    {-0.0001, 0.0000, 18.0385},
    {-0.0001, 0.0000, 18.0385},
    {-0.0000, 0.0001, 6.4119},
    {-0.0000, 0.0001, 6.4119},
    {-0.0000, 0.0001, 16.9148},
    {-0.0000, 0.0001, 16.9148},
    {-0.0000, 0.0001, 29.5110},
    {-0.0000, 0.0001, 29.5110},
    {0.0000, -0.0001, 21.6106},
    {0.0000, -0.0001, 21.6106},
    {0.0000, -0.0001, 7.6878},
    {0.0000, -0.0001, 7.6878},
    {0.0000, -0.0001, 10.3785},
    {0.0000, -0.0001, 10.3785},
    {0.0000, -0.0001, 20.2110},
    {0.0000, -0.0001, 20.2110},
    {0.0000, 0.0001, 15.6344},
    {0.0000, 0.0001, 15.6344},
    {0.0000, -0.0000, 20.0387},
    {0.0000, -0.0000, 20.0387},
    {0.0000, -0.0001, 20.9831},
    {0.0000, -0.0001, 20.9831},
    {-0.0001, -0.0001, 20.5142},
    {-0.0001, -0.0001, 20.5142},
    {0.0000, 0.0000, 7.7086},
    {0.0000, 0.0000, 7.7086},
    {0.0000, -0.0000, 14.7213},
    {0.0000, -0.0000, 14.7213},
    {0.0000, -0.0000, 16.0046},
    {0.0000, -0.0000, 16.0046},
    {0.0000, -0.0000, 8.6650},
    {0.0000, -0.0000, 8.6650},
    {-0.0000, 0.0000, 8.6570},
    {-0.0000, 0.0000, 8.6570},
    {0.0000, 0.0000, 20.8058},
    {0.0000, 0.0000, 20.8058},
    {0.0000, 0.0000, 28.0051},
    {0.0000, 0.0000, 28.0051},
    {0.0000, -0.0000, 28.5271},
    {0.0000, -0.0000, 28.5271},
    {0.0000, 0.0000, 9.8882},
    {0.0000, 0.0000, 9.8882},
    {0.0000, 0.0000, 3.2358},
    {0.0000, 0.0000, 3.2358},
    {-0.0001, 0.0000, 2.8230},
    {-0.0001, 0.0000, 2.8230},
    {-0.0000, -0.0000, 9.2461},
    {-0.0000, -0.0000, 9.2461},
    {0.0000, 0.0001, 9.4301},
    {0.0000, 0.0001, 9.4301},
    {0.0000, 0.0000, 6.9223},
    {0.0000, 0.0000, 6.9223},
    {0.0000, 0.0000, 4.8385},
    {0.0000, 0.0000, 4.8385},
    {0.0000, -0.0000, 15.9675},
    {0.0000, -0.0000, 15.9675},
    {0.0000, -0.0000, 20.8536},
    {0.0000, -0.0000, 20.8536},
    {0.0000, 0.0001, 21.7485},
    {0.0000, 0.0001, 21.7485},
    {-0.0001, 0.0000, 5.3804},
    {-0.0001, 0.0000, 5.3804},
    {0.0000, -0.0000, 5.3392},
    {0.0000, -0.0000, 5.3392},
    {-0.0000, -0.0001, 8.7950},
    {-0.0000, -0.0001, 8.7950},
    {0.0000, 0.0000, 7.9325},
    {0.0000, 0.0000, 7.9325},
    {0.0000, 0.0000, 9.8819},
    {0.0000, 0.0000, 9.8819},
    {0.0000, 0.0000, 4.5140},
    {0.0000, 0.0000, 4.5140},
    {0.0000, 0.0000, 19.5558},
    {0.0000, 0.0000, 19.5558},
    {0.0000, 0.0001, 16.4708},
    {0.0000, 0.0001, 16.4708},
    {0.0000, 0.0000, 14.9778},
    {0.0000, 0.0000, 14.9778},
    {0.0000, 0.0000, 4.8215},
    {0.0000, 0.0000, 4.8215},
    {-0.0000, 0.0000, 7.3897},
    {-0.0000, 0.0000, 7.3897},
    {0.0000, 0.0000, 29.8243},
    {0.0000, 0.0000, 29.8243},
    {-0.0000, 0.0000, 29.7909},
    {-0.0000, 0.0000, 29.7909},
    {-0.0000, 0.0000, 5.0652},
    {-0.0000, 0.0000, 5.0652},
    {0.0000, -0.0000, 9.3626},
    {0.0000, -0.0000, 9.3626},
    {0.0000, -0.0000, 13.3513},
    {0.0000, -0.0000, 13.3513},
    {0.0000, 0.0000, 12.7414},
    {0.0000, 0.0000, 12.7414},
    {-0.0000, 0.0000, 7.3075},
    {-0.0000, 0.0000, 7.3075},
    {-0.0000, 0.0000, 8.7032},
    {-0.0000, 0.0000, 8.7032},
    {-0.0000, 0.0000, 12.5757},
    {-0.0000, 0.0000, 12.5757},
    {0.0000, 0.0000, 7.2212},
    {0.0000, 0.0000, 7.2212},
    {0.0000, 0.0000, 12.9151},
    {0.0000, 0.0000, 12.9151},
    {0.0000, -0.0000, 10.8195},
    {0.0000, -0.0000, 10.8195},
    {0.0000, 0.0000, 8.1245},
    {0.0000, 0.0000, 8.1245},
    {0.0000, -0.0000, 18.1397},
    {0.0000, -0.0000, 18.1397},
    {0.0000, 0.0000, 5.8709},
    {0.0000, 0.0000, 5.8709},
    {-0.0000, -0.0000, 8.1164},
    {-0.0000, -0.0000, 8.1164},
    {-0.0000, -0.0000, 10.1342},
    {-0.0000, -0.0000, 10.1342},
    {-0.0001, 0.0000, 8.4005},
    {-0.0001, 0.0000, 8.4005},
    {-0.0000, 0.0000, 2.1469},
    {-0.0000, 0.0000, 2.1469},
    {0.0000, 0.0000, 24.2417},
    {0.0000, 0.0000, 24.2417},
    {0.0000, -0.0000, 9.8115},
    {0.0000, -0.0000, 9.8115},
    {-0.0000, 0.0001, 7.2773},
    {-0.0000, 0.0001, 7.2773},
    {-0.0000, 0.0000, 13.1573},
    {-0.0000, 0.0000, 13.1573},
    {0.0000, 0.0001, 6.1190},
    {0.0000, 0.0001, 6.1190},
    {0.0000, -0.0000, 22.0820},
    {0.0000, -0.0000, 22.0820},
    {-0.0000, -0.0001, 8.5941},
    {-0.0000, -0.0001, 8.5941},
    {0.0000, 0.0001, 5.2108},
    {0.0000, 0.0001, 5.2108},
    {0.0000, -0.0001, 6.0000},
    {0.0000, -0.0001, 6.0000},
    {0.0000, -0.0001, 4.8630},
    {0.0000, -0.0001, 4.8630},
    {0.0000, 0.0000, 15.9234},
    {0.0000, 0.0000, 15.9234},
    {0.0000, 0.0000, 18.5941},
    {0.0000, 0.0000, 18.5941},
    {-0.0000, 0.0000, 18.8970},
    {-0.0000, 0.0000, 18.8970},
    {0.0000, -0.0000, 20.7351},
    {0.0000, -0.0000, 20.7351},
    {-0.0001, 0.0000, 27.5598},
    {-0.0001, 0.0000, 27.5598},
    {0.0000, 0.0000, 17.9059},
    {0.0000, 0.0000, 17.9059},
    {0.0000, 0.0000, 21.2421},
    {0.0000, 0.0000, 21.2421},
    {0.0001, 0.0000, 22.5799},
    {0.0001, 0.0000, 22.5799},
    {-0.0001, 0.0000, 20.1896},
    {-0.0001, 0.0000, 20.1896},
    {0.0000, 0.0000, 8.2693},
    {0.0000, 0.0000, 8.2693},
    {-0.0000, 0.0000, 19.5811},
    {-0.0000, 0.0000, 19.5811},
    {-0.0000, 0.0000, 34.9802},
    {-0.0000, 0.0000, 34.9802},
    {0.0001, 0.0000, 18.3182},
    {0.0001, 0.0000, 18.3182},
    {0.0000, 0.0000, 18.8328},
    {0.0000, 0.0000, 18.8328},
    {0.0000, 0.0000, 20.2429},
    {0.0000, 0.0000, 20.2429},
    {0.0001, 0.0000, 28.8541},
    {0.0001, 0.0000, 28.8541},
    {0.0001, 0.0000, 10.0718},
    {0.0001, 0.0000, 10.0718},
    {-0.0000, 0.0000, 11.0043},
    {-0.0000, 0.0000, 11.0043},
    {0.0000, 0.0000, 18.5732},
    {0.0000, 0.0000, 18.5732},
    {0.0000, 0.0000, 36.3981},
    {0.0000, 0.0000, 36.3981},
    {0.0000, 0.0000, 19.2952},
    {0.0000, 0.0000, 19.2952},
    {-0.0000, 0.0000, 3.6976},
    {-0.0000, 0.0000, 3.6976},
    {0.0000, 0.0000, 2.9372},
    {0.0000, 0.0000, 2.9372},
    {-0.0000, 0.0000, 21.8920},
    {-0.0000, 0.0000, 21.8920},
    {0.0000, 0.0000, 10.0802},
    {0.0000, 0.0000, 10.0802},
    {-0.0000, -0.0000, 12.9613},
    {-0.0000, -0.0000, 12.9613},
    {0.0000, 0.0000, 6.6368},
    {0.0000, 0.0000, 6.6368},
    {-0.0000, 0.0000, 21.0054},
    {-0.0000, 0.0000, 21.0054},
    {0.0000, 0.0000, 40.3649},
    {0.0000, 0.0000, 40.3649},
    {0.0001, 0.0000, 1.8062},
    {0.0001, 0.0000, 1.8062},
    {0.0000, 0.0000, 6.4096},
    {0.0000, 0.0000, 6.4096},
    {-0.0000, 0.0000, 8.9035},
    {-0.0000, 0.0000, 8.9035},
    {0.0000, 0.0000, 8.2244},
    {0.0000, 0.0000, 8.2244},
    {-0.0000, 0.0000, 11.5289},
    {-0.0000, 0.0000, 11.5289},
    {0.0000, 0.0000, 10.5208},
    {0.0000, 0.0000, 10.5208},
    {0.0000, -0.0000, 3.5275},
    {0.0000, -0.0000, 3.5275},
    {0.0000, 0.0000, 6.6281},
    {0.0000, 0.0000, 6.6281},
    {-0.0000, 0.0000, 41.1825},
    {-0.0000, 0.0000, 41.1825},
    {0.0001, 0.0000, 40.4519},
    {0.0001, 0.0000, 40.4519},
    {0.0000, -0.0000, 19.0092},
    {0.0000, -0.0000, 19.0092},
    {0.0000, 0.0000, 21.3530},
    {0.0000, 0.0000, 21.3530},
    {0.0000, 0.0000, 7.4215},
    {0.0000, 0.0000, 7.4215},
    {0.0000, -0.0000, 7.1602},
    {0.0000, -0.0000, 7.1602},
    {-0.0000, 0.0000, 17.2842},
    {-0.0000, 0.0000, 17.2842},
    {0.0000, 0.0001, 13.3669},
    {0.0000, 0.0001, 13.3669},
    {-0.0000, 0.0000, 10.0167},
    {-0.0000, 0.0000, 10.0167},
    {0.0001, 0.0000, 29.0634},
    {0.0001, 0.0000, 29.0634},
    {-0.0000, 0.0001, 43.9433},
    {-0.0000, 0.0001, 43.9433},
    {0.0000, -0.0001, 6.4661},
    {0.0000, -0.0001, 6.4661},
    {0.0000, 0.0000, 6.6196},
    {0.0000, 0.0000, 6.6196},
    {0.0000, 0.0001, 10.9004},
    {0.0000, 0.0001, 10.9004},
    {-0.0000, -0.0000, 16.2576},
    {-0.0000, -0.0000, 16.2576},
    {-0.0001, 0.0000, 9.3196},
    {-0.0001, 0.0000, 9.3196},
    {-0.0000, 0.0000, 44.6453},
    {-0.0000, 0.0000, 44.6453},
    {0.0000, 0.0001, 4.3441},
    {0.0000, 0.0001, 4.3441},
    {-0.0000, 0.0000, 15.9599},
    {-0.0000, 0.0000, 15.9599},
    {0.0000, -0.0001, 14.8690},
    {0.0000, -0.0001, 14.8690},
    {0.0000, 0.0001, 10.0803},
    {0.0000, 0.0001, 10.0803},
    {-0.0000, 0.0000, 8.0224},
    {-0.0000, 0.0000, 8.0224},
    {-0.0001, -0.0001, 44.7573},
    {-0.0001, -0.0001, 44.7573},
    {0.0000, 0.0000, 16.4463},
    {0.0000, 0.0000, 16.4463},
    {0.0000, 0.0000, 15.5588},
    {0.0000, 0.0000, 15.5588},
    {0.0000, 0.0000, 8.3341},
    {0.0000, 0.0000, 8.3341},
    {0.0000, 0.0001, 6.8628},
    {0.0000, 0.0001, 6.8628},
    {0.0000, 0.0000, 5.3945},
    {0.0000, 0.0000, 5.3945},
    {0.0000, -0.0001, 2.0800},
    {0.0000, -0.0001, 2.0800},
    {0.0001, 0.0000, 3.4547},
    {0.0001, 0.0000, 3.4547},
    {-0.0000, -0.0001, 6.5008},
    {-0.0000, -0.0001, 6.5008},
    {-0.0000, -0.0001, 4.9563},
    {-0.0000, -0.0001, 4.9563},
    {0.0000, 0.0001, 3.8535},
    {0.0000, 0.0001, 3.8535},
    {0.0000, 0.0000, 12.9887},
    {0.0000, 0.0000, 12.9887},
    {0.0000, 0.0000, 18.8757},
    {0.0000, 0.0000, 18.8757},
    {-0.0000, -0.0000, 11.9297},
    {-0.0000, -0.0000, 11.9297},
    {0.0000, 0.0000, 25.4858},
    {0.0000, 0.0000, 25.4858},
    {0.0000, 0.0000, 17.5371},
    {0.0000, 0.0000, 17.5371},
    {0.0000, 0.0001, 8.9448},
    {0.0000, 0.0001, 8.9448},
    {0.0000, 0.0001, 5.6893},
    {0.0000, 0.0001, 5.6893},
    {0.0000, -0.0001, 5.2666},
    {0.0000, -0.0001, 5.2666},
    {0.0000, 0.0000, 4.9913},
    {0.0000, 0.0000, 4.9913},
    {0.0000, -0.0001, 6.1139},
    {0.0000, -0.0001, 6.1139},
    {0.0000, 0.0000, 1.8252},
    {0.0000, 0.0000, 1.8252},
    {0.0000, 0.0001, 24.1883},
    {0.0000, 0.0001, 24.1883},
    {-0.0000, 0.0001, 19.8171},
    {-0.0000, 0.0001, 19.8171},
    {-0.0000, 0.0000, 21.1622},
    {-0.0000, 0.0000, 21.1622},
    {-0.0000, 0.0000, 24.7980},
    {-0.0000, 0.0000, 24.7980},
    {-0.0001, -0.0001, 11.7705},
    {-0.0001, -0.0001, 11.7705},
    {0.0000, -0.0000, 4.1023},
    {0.0000, -0.0000, 4.1023},
    {0.0000, -0.0001, 7.5680},
    {0.0000, -0.0001, 7.5680},
    {0.0000, 0.0001, 6.0201},
    {0.0000, 0.0001, 6.0201},
    {0.0000, 0.0000, 2.5839},
    {0.0000, 0.0000, 2.5839},
    {0.0001, -0.0000, 15.7553},
    {0.0001, -0.0000, 15.7553},
    {0.0000, 0.0000, 12.4590},
    {0.0000, 0.0000, 12.4590},
    {0.0000, 0.0000, 7.7478},
    {0.0000, 0.0000, 7.7478},
    {-0.0000, 0.0000, 20.1100},
    {-0.0000, 0.0000, 20.1100},
    {-0.0000, 0.0000, 13.0148},
    {-0.0000, 0.0000, 13.0148},
    {-0.0000, -0.0000, 16.1210},
    {-0.0000, -0.0000, 16.1210},
    {0.0000, 0.0000, 14.0025},
    {0.0000, 0.0000, 14.0025},
    {-0.0000, 0.0000, 6.3558},
    {-0.0000, 0.0000, 6.3558},
    {0.0001, 0.0000, 6.2977},
    {0.0001, 0.0000, 6.2977},
    {0.0000, 0.0000, 5.8778},
    {0.0000, 0.0000, 5.8778},
    {0.0000, 0.0001, 6.3356},
    {0.0000, 0.0001, 6.3356},
    {0.0000, 0.0000, 2.2434},
    {0.0000, 0.0000, 2.2434},
    {0.0000, 0.0000, 7.8129},
    {0.0000, 0.0000, 7.8129},
    {0.0000, 0.0000, 2.6079},
    {0.0000, 0.0000, 2.6079},
    {0.0000, 0.0000, 2.2157},
    {0.0000, 0.0000, 2.2157},
    {0.0000, 0.0000, 7.5000},
    {0.0000, 0.0000, 7.5000},
    {0.0000, -0.0000, 1.7701},
    {0.0000, -0.0000, 1.7701},
    {0.0000, -0.0000, 1.7406},
    {0.0000, -0.0000, 1.7406},
    {0.0000, 0.0000, 1.8024},
    {0.0000, 0.0000, 1.8024},
    {0.0000, 0.0000, 1.6647},
    {0.0000, 0.0000, 1.6647},
    {0.0000, -0.0000, 1.6951},
    {0.0000, -0.0000, 1.6951},
    {0.0000, 0.0000, 4.5086},
    {0.0000, 0.0000, 4.5086},
    {-0.0001, -0.0000, 4.4696},
    {-0.0001, -0.0000, 4.4696},
    {0.0000, 0.0000, 4.4435},
    {0.0000, 0.0000, 4.4435},
    {0.0000, -0.0000, 1.6708},
    {0.0000, -0.0000, 1.6708},
    {0.0000, -0.0000, 5.7969},
    {0.0000, -0.0000, 5.7969},
    {0.0000, -0.0001, 3.2935},
    {0.0000, -0.0001, 3.2935},
    {0.0000, 0.0000, 6.8907},
    {0.0000, 0.0000, 6.8907},
    {0.0001, -0.0000, 5.5720},
    {0.0001, -0.0000, 5.5720},
    {0.0001, 0.0000, 4.5827},
    {0.0001, 0.0000, 4.5827},
    {0.0000, -0.0000, 5.5624},
    {0.0000, -0.0000, 5.5624},
    {0.0000, 0.0000, 5.0515},
    {0.0000, 0.0000, 5.0515},
    {0.0001, 0.0000, 4.9163},
    {0.0001, 0.0000, 4.9163},
    {0.0000, 0.0001, 2.6738},
    {0.0000, 0.0001, 2.6738},
    {0.0000, 0.0000, 2.4656},
    {0.0000, 0.0000, 2.4656},
    {0.0000, 0.0000, 3.5065},
    {0.0000, 0.0000, 3.5065},
    {0.0000, 0.0000, 5.1842},
    {0.0000, 0.0000, 5.1842},
    {-0.0001, 0.0000, 4.4727},
    {-0.0001, 0.0000, 4.4727},
    {0.0000, -0.0000, 4.3269},
    {0.0000, -0.0000, 4.3269},
    {0.0000, 0.0000, 3.5075},
    {0.0000, 0.0000, 3.5075},
    {0.0000, 0.0000, 2.0936},
    {0.0000, 0.0000, 2.0936},
    {0.0000, 0.0000, 2.3523},
    {0.0000, 0.0000, 2.3523},
    {0.0000, -0.0000, 1.7492},
    {0.0000, -0.0000, 1.7492},
    {0.0000, 0.0000, 1.8702},
    {0.0000, 0.0000, 1.8702},
    {0.0001, -0.0001, 2.0448},
    {0.0001, -0.0001, 2.0448},
    {0.0000, 0.0000, 4.2206},
    {0.0000, 0.0000, 4.2206},
    {0.0000, 0.0000, 3.5123},
    {0.0000, 0.0000, 3.5123},
    {0.0000, 0.0000, 5.3803},
    {0.0000, 0.0000, 5.3803},
    {0.0000, -0.0000, 3.5123},
    {0.0000, -0.0000, 3.5123},
    {0.0000, -0.0000, 4.8400},
    {0.0000, -0.0000, 4.8400},
    {0.0000, 0.0000, 1.7257},
    {0.0000, 0.0000, 1.7257},
    {0.0000, 0.0000, 5.1169},
    {0.0000, 0.0000, 5.1169},
    {0.0000, 0.0000, 8.6730},
    {0.0000, 0.0000, 8.6730},
    {0.0001, -0.0000, 4.2205},
    {0.0001, -0.0000, 4.2205},
    {0.0000, 0.0001, 2.0448},
    {0.0000, 0.0001, 2.0448},
    {0.0000, -0.0000, 5.0825},
    {0.0000, -0.0000, 5.0825},
    {0.0000, -0.0001, 8.9082},
    {0.0000, -0.0001, 8.9082},
    {0.0001, -0.0000, 6.7184},
    {0.0001, -0.0000, 6.7184},
    {0.0000, -0.0001, 1.8702},
    {0.0000, -0.0001, 1.8702},
    {0.0000, 0.0001, 7.6888},
    {0.0000, 0.0001, 7.6888},
    {0.0001, 0.0001, 7.5635},
    {0.0001, 0.0001, 7.5635},
    {0.0001, -0.0000, 7.6577},
    {0.0001, -0.0000, 7.6577},
    {-0.0001, 0.0000, 7.2758},
    {-0.0001, 0.0000, 7.2758},
    {0.0000, 0.0000, 7.0883},
    {0.0000, 0.0000, 7.0883},
    {0.0001, 0.0000, 6.8214},
    {0.0001, 0.0000, 6.8214},
    {-0.0000, -0.0000, 1.5001},
    {-0.0000, -0.0000, 1.5001},
    {-0.0000, -0.0001, 10.7980},
    {-0.0000, -0.0001, 10.7980},
    {0.0000, 0.0000, 23.6517},
    {0.0000, 0.0000, 23.6517},
    {0.0000, 0.0000, 30.2740},
    {0.0000, 0.0000, 30.2740},
    {0.0000, 0.0000, 35.0515},
    {0.0000, 0.0000, 35.0515},
    {-0.0000, -0.0000, 6.7203},
    {-0.0000, -0.0000, 6.7203},
    {-0.0000, -0.0000, 8.2829},
    {-0.0000, -0.0000, 8.2829},
    {-0.0000, 0.0000, 26.2766},
    {-0.0000, 0.0000, 26.2766},
    {-0.0000, 0.0000, 27.6326},
    {-0.0000, 0.0000, 27.6326},
    {0.0000, 0.0000, 29.7619},
    {0.0000, 0.0000, 29.7619},
    {0.0000, 0.0000, 29.1728},
    {0.0000, 0.0000, 29.1728},
    {0.0000, 0.0000, 5.7531},
    {0.0000, 0.0000, 5.7531},
    {0.0000, 0.0000, 18.9356},
    {0.0000, 0.0000, 18.9356},
    {0.0000, 0.0000, 5.7160},
    {0.0000, 0.0000, 5.7160},
    {0.0000, 0.0000, 7.7311},
    {0.0000, 0.0000, 7.7311},
    {0.0000, -0.0000, 16.2830},
    {0.0000, -0.0000, 16.2830},
    {-0.0000, -0.0000, 34.4615},
    {-0.0000, -0.0000, 34.4615},
    {0.0000, 0.0000, 36.8163},
    {0.0000, 0.0000, 36.8163},
    {0.0000, 0.0000, 15.1880},
    {0.0000, 0.0000, 15.1880},
    {0.0000, -0.0000, 5.2305},
    {0.0000, -0.0000, 5.2305},
    {0.0000, 0.0000, 30.4125},
    {0.0000, 0.0000, 30.4125},
    {-0.0000, 0.0000, 7.0895},
    {-0.0000, 0.0000, 7.0895},
    {0.0000, -0.0001, 14.4027},
    {0.0000, -0.0001, 14.4027},
    {0.0000, 0.0000, 18.7161},
    {0.0000, 0.0000, 18.7161},
    {0.0000, 0.0000, 22.0552},
    {0.0000, 0.0000, 22.0552},
    {-0.0000, -0.0001, 19.2025},
    {-0.0000, -0.0001, 19.2025},
    {-0.0000, 0.0000, 18.6648},
    {-0.0000, 0.0000, 18.6648},
    {0.0000, -0.0001, 13.2546},
    {0.0000, -0.0001, 13.2546},
    {0.0000, 0.0001, 23.9714},
    {0.0000, 0.0001, 23.9714},
    {0.0000, -0.0000, 9.5457},
    {0.0000, -0.0000, 9.5457},
    {0.0000, 0.0000, 11.0500},
    {0.0000, 0.0000, 11.0500},
    {0.0000, 0.0000, 5.5314},
    {0.0000, 0.0000, 5.5314},
    {0.0000, 0.0000, 3.1362},
    {0.0000, 0.0000, 3.1362},
    {0.0000, 0.0000, 10.5997},
    {0.0000, 0.0000, 10.5997},
    {0.0000, 0.0000, 13.6607},
    {0.0000, 0.0000, 13.6607},
    {0.0000, 0.0000, 1.7200},
    {0.0000, 0.0000, 1.7200},
    {0.0000, 0.0000, 1.7345},
    {0.0000, 0.0000, 1.7345},
    {0.0000, 0.0000, 3.8857},
    {0.0000, 0.0000, 3.8857},
    {0.0000, 0.0000, 1.8053},
    {0.0000, 0.0000, 1.8053},
    {0.0000, 0.0000, 1.6314},
    {0.0000, 0.0000, 1.6314},
    {0.0000, 0.0000, 7.5000},
    {0.0000, 0.0000, 7.5000},
    {0.0000, 0.0000, 7.5000},
    {0.0000, 0.0000, 7.5000},
    {0.0000, 0.0000, 7.5000},
    {0.0000, 0.0000, 7.5000},
    {0.0000, 0.0000, 3.2359},
    {0.0000, 0.0000, 3.2359},
    {0.0000, 0.0000, 1.8804},
    {0.0000, 0.0000, 1.8804},
    {0.0000, 0.0000, 1.7646},
    {0.0000, 0.0000, 1.7646},
    {0.0000, 0.0000, 2.8714},
    {0.0000, 0.0000, 2.8714},
    {0.0000, 0.0000, 4.2231},
    {0.0000, 0.0000, 4.2231},
    {0.0000, 0.0000, 7.6267},
    {0.0000, 0.0000, 7.6267},
    {0.0000, 0.0000, 6.2394},
    {0.0000, 0.0000, 6.2394},
    {0.0000, 0.0000, 1.6647},
    {0.0000, 0.0000, 1.6647},
    {0.0000, 0.0000, 4.8231},
    {0.0000, 0.0000, 4.8231},
    {0.0000, 0.0000, 1.7700},
    {0.0000, 0.0000, 1.7700},
    {0.0000, 0.0000, 4.9974},
    {0.0000, 0.0000, 4.9974},
    {0.0000, 0.0000, 2.2012},
    {0.0000, 0.0000, 2.2012},
    {0.0000, 0.0000, 2.7956},
    {0.0000, 0.0000, 2.7956},
    {0.0000, 0.0000, 1.8845},
    {0.0000, 0.0000, 1.8845},
    {0.0000, 0.0000, 1.9531},
    {0.0000, 0.0000, 1.9531},
    {0.0000, 0.0000, 6.4640},
    {0.0000, 0.0000, 6.4640},
    {0.0000, 0.0000, 3.0876},
    {0.0000, 0.0000, 3.0876},
    {0.0000, 0.0000, 3.3123},
    {0.0000, 0.0000, 3.3123},
    {0.0000, 0.0000, 3.0192},
    {0.0000, 0.0000, 3.0192},
    {0.0000, 0.0000, 4.5573},
    {0.0000, 0.0000, 4.5573},
    {0.0000, 0.0000, 3.4852},
    {0.0000, 0.0000, 3.4852},
    {0.0000, 0.0000, 3.0876},
    {0.0000, 0.0000, 3.0876},
    {0.0000, 0.0000, 2.3396},
    {0.0000, 0.0000, 2.3396},
    {0.0000, 0.0000, 1.6359},
    {0.0000, 0.0000, 1.6359},
    {0.0000, 0.0000, 3.1624},
    {0.0000, 0.0000, 3.1624},
    {0.0000, 0.0000, 1.6583},
    {0.0000, 0.0000, 1.6583},
    {0.0000, 0.0000, 1.6486},
    {0.0000, 0.0000, 1.6486},
    {0.0000, 0.0000, 1.7148},
    {0.0000, 0.0000, 1.7148},
    {0.0000, 0.0000, 3.1115},
    {0.0000, 0.0000, 3.1115},
    {0.0000, 0.0000, 1.6893},
    {0.0000, 0.0000, 1.6893},
    {0.0000, 0.0000, 1.5853},
    {0.0000, 0.0000, 1.5853},
    {0.0000, 0.0000, 4.8684},
    {0.0000, 0.0000, 4.8684},
    {0.0000, 0.0000, 3.1197},
    {0.0000, 0.0000, 3.1197},
    {0.0000, 0.0000, 1.6319},
    {0.0000, 0.0000, 1.6319},
    {0.0000, 0.0000, 5.7699},
    {0.0000, 0.0000, 5.7699},
    {-0.0000, 0.0000, 3.8200},
    {-0.0000, 0.0000, 3.8200},
    {0.0000, 0.0000, 1.8411},
    {0.0000, 0.0000, 1.8411},
    {0.0000, -0.0001, 3.1220},
    {0.0000, -0.0001, 3.1220},
    {0.0000, 0.0000, 23.2902},
    {0.0000, 0.0000, 23.2902},
    {0.0000, -0.0001, 7.7898},
    {0.0000, -0.0001, 7.7898},
    {0.0000, 0.0000, 29.9929},
    {0.0000, 0.0000, 29.9929},
    {0.0000, 0.0000, 1.9685},
    {0.0000, 0.0000, 1.9685},
    {0.0000, 0.0000, 4.5000},
    {0.0000, 0.0000, 4.5000},
    {0.0000, 0.0000, 1.7729},
    {0.0000, 0.0000, 1.7729},
    {0.0000, 0.0000, 1.7937},
    {0.0000, 0.0000, 1.7937},
    {0.0000, 0.0000, 3.3491},
    {0.0000, 0.0000, 3.3491},
    {0.0000, 0.0000, 1.8177},
    {0.0000, 0.0000, 1.8177},
    {0.0000, 0.0000, 1.8057},
    {0.0000, 0.0000, 1.8057},
    {0.0000, 0.0000, 1.7255},
    {0.0000, 0.0000, 1.7255},
    {0.0000, 0.0000, 2.9810},
    {0.0000, 0.0000, 2.9810},
    {0.0000, 0.0000, 1.7566},
    {0.0000, 0.0000, 1.7566},
    {0.0000, 0.0000, 1.8306},
    {0.0000, 0.0000, 1.8306},
    {0.0000, 0.0000, 1.7249},
    {0.0000, 0.0000, 1.7249},
    {0.0000, 0.0000, 4.8465},
    {0.0000, 0.0000, 4.8465},
    {0.0000, 0.0000, 4.5000},
    {0.0000, 0.0000, 4.5000},
    {0.0000, 0.0000, 1.8941},
    {0.0000, 0.0000, 1.8941},
    {0.0000, -0.0001, 26.2227},
    {0.0000, -0.0001, 26.2227},
    {0.0000, 0.0000, 1.7676},
    {0.0000, 0.0000, 1.7676},
    {0.0000, 0.0001, 52.0404},
    {0.0000, 0.0001, 52.0404},
    {0.0000, 0.0000, 1.7933},
    {0.0000, 0.0000, 1.7933},
    {0.0000, 0.0001, 28.7686},
    {0.0000, 0.0001, 28.7686},
    {0.0000, 0.0000, 3.4841},
    {0.0000, 0.0000, 3.4841},
    {0.0000, -0.0000, 32.2543},
    {0.0000, -0.0000, 32.2543},
    {0.0000, 0.0000, 1.8307},
    {0.0000, 0.0000, 1.8307},
    {0.0000, -0.0000, 4.2245},
    {0.0000, -0.0000, 4.2245},
    {0.0000, 0.0000, 3.7365},
    {0.0000, 0.0000, 3.7365},
    {0.0000, -0.0000, 4.1281},
    {0.0000, -0.0000, 4.1281},
    {0.0000, 0.0000, 1.8834},
    {0.0000, 0.0000, 1.8834},
    {0.0000, -0.0000, 5.4478},
    {0.0000, -0.0000, 5.4478},
    {0.0000, 0.0000, 1.7600},
    {0.0000, 0.0000, 1.7600},
    {0.0000, -0.0000, 21.1128},
    {0.0000, -0.0000, 21.1128},
    {0.0000, 0.0000, 1.6350},
    {0.0000, 0.0000, 1.6350},
    {0.0000, -0.0000, 23.7796},
    {0.0000, -0.0000, 23.7796},
    {0.0000, 0.0000, 1.5750},
    {0.0000, 0.0000, 1.5750},
    {0.0000, 0.0000, 8.4730},
    {0.0000, 0.0000, 8.4730},
    {0.0000, 0.0000, 1.8902},
    {0.0000, 0.0000, 1.8902},
    {0.0000, -0.0000, 10.7234},
    {0.0000, -0.0000, 10.7234},
    {0.0000, 0.0000, 1.8835},
    {0.0000, 0.0000, 1.8835},
    {-0.0000, -1.4981, 10.1839},
    {-0.0000, -0.0000, 10.1839},
    {0.0000, 0.0000, 1.6597},
    {0.0000, 0.0000, 1.6597},
    {0.0000, -0.0000, 9.3985},
    {0.0000, -0.0000, 9.2679},
    {0.0000, 0.0000, 1.6336},
    {0.0000, 0.0000, 1.6336},
    {-0.0000, 0.0000, 46.1384},
    {-0.0000, 0.0000, 46.1384},
    {0.0000, 0.0000, 1.6485},
    {0.0000, 0.0000, 1.6485},
    {0.0000, 0.0000, 9.6389},
    {0.0000, 0.0000, 9.6389},
    {0.0000, 0.0000, 1.7760},
    {0.0000, 0.0000, 1.7760},
    {-0.0000, -0.0000, 40.7129},
    {-0.0000, -0.0000, 40.7129},
    {0.0000, 0.0000, 1.7649},
    {0.0000, 0.0000, 1.7649},
    {0.0000, 0.0000, 29.7048},
    {0.0000, 0.0000, 29.7048},
    {0.0000, 0.0000, 1.5628},
    {0.0000, 0.0000, 1.5628},
    {0.0000, 0.0000, 11.3493},
    {0.0000, 0.0000, 11.3493},
    {0.0000, 0.0000, 1.6482},
    {0.0000, 0.0000, 1.6482},
    {0.0000, 0.0000, 27.8108},
    {0.0000, 0.0000, 27.8108},
    {0.0000, 0.0000, 1.8052},
    {0.0000, 0.0000, 1.8052},
    {0.0000, 0.0000, 23.8070},
    {0.0000, 0.0000, 23.8070},
    {0.0000, -0.0000, 1.8585},
    {0.0000, -0.0000, 1.8585},
    {0.0000, -0.0000, 51.8206},
    {0.0000, -0.0000, 51.8206},
    {0.0000, 0.0000, 1.8087},
    {0.0000, 0.0000, 1.8087},
    {0.0000, 0.0000, 37.5899},
    {0.0000, 0.0000, 37.5899},
    {0.0000, 0.0000, 1.6212},
    {0.0000, 0.0000, 1.6212},
    {0.0000, -0.0000, 8.7501},
    {0.0000, -0.0000, 8.7501},
    {0.0000, 0.0000, 1.7970},
    {0.0000, 0.0000, 1.7970},
    {0.0000, 0.0000, 15.7330},
    {0.0000, 0.0000, 15.7330},
    {0.0000, 0.0001, 10.5621},
    {0.0000, 0.0001, 10.5621},
    {0.0000, 0.0000, 1.5238},
    {0.0000, 0.0000, 1.5238},
    {0.0000, 0.0000, 40.9510},
    {0.0000, 0.0000, 40.9510},
    {0.0000, -0.0000, 10.2180},
    {0.0000, -0.0000, 10.2180},
    {0.0000, 0.0000, 5.6968},
    {0.0000, 0.0000, 5.6968},
    {0.0000, -0.0000, 45.2810},
    {0.0000, -0.0000, 45.2810},
    {0.0000, -0.0000, 24.8017},
    {0.0000, -0.0000, 24.8017},
    {0.0000, -0.0001, 2.0718},
    {0.0000, -0.0001, 2.0718},
    {0.0000, 0.0000, 22.0527},
    {0.0000, 0.0000, 22.0527},
    {0.0000, -0.0000, 1.9173},
    {0.0000, -0.0000, 1.9173},
    {0.0000, 0.0000, 38.7789},
    {0.0000, 0.0000, 38.7789},
    {0.0000, -0.0000, 5.8106},
    {0.0000, -0.0000, 5.8106},
    {0.0000, 0.0001, 28.8797},
    {0.0000, 0.0001, 28.8797},
    {0.0000, -0.0001, 1.8093},
    {0.0000, -0.0001, 1.8093},
    {0.3805, 0.0330, 10.3398},
    {1.3565, 1.2751, 13.1196},
    {1.8863, -0.0405, 11.4208},
    {-0.1700, -0.4558, 8.7645},
    {-21.3026, -4.3534, 10.2514},
    {0.7351, -1.1371, 10.3154},
    {4.4070, 2.9357, 10.9677},
    {-1.9272, -4.6291, 11.0022},
    {-0.9841, -2.0973, 11.1532},
    {0.1989, 0.0465, 16.8685},
    {0.8729, 0.9267, 2.8191},
    {-0.0848, -0.1282, 18.0632},
    {1.7361, 0.5399, 21.4745},
    {-1.1554, 0.1864, 13.2272},
    {-1.2973, 1.1154, 12.7891},
    {0.2526, 0.1893, 20.0227},
    {-0.4776, -0.0260, 15.1552},
    {0.5459, 1.3468, 20.6131},
    {1.8532, -0.5375, 8.6539},
    {-0.2927, 0.1206, 11.4164},
    {0.2254, -0.2602, 19.6274},
    {-1.1120, 0.3615, 18.6405},
    {-0.4056, 0.7891, 11.2685},
    {-0.4868, -0.7383, 6.4474},
    {0.0457, -0.3700, 8.7728},
    {1.8297, -0.3934, 10.3133},
    {1.0809, 0.7500, 11.0460},
    {1.4401, 0.5030, 14.4255},
    {0.0343, -0.5834, 12.2702},
    {-0.1874, -0.1147, 13.4802},
    {1.7985, 0.5632, 12.8688},
    {0.5277, 0.2544, 14.3052},
    {1.3427, 0.3833, 3.3645},
    {0.0568, -0.8323, 10.5508},
    {0.3299, -1.2854, 8.8429},
    {2.3224, 0.4684, 11.8784},
    {-1.3326, 0.2485, 3.3535},
    {1.4663, 0.6114, 10.5399},
    {-0.9285, 0.6359, 14.7680},
    {0.2083, -0.1946, 12.5905},
    {-0.4287, -0.8987, 12.2079},
    {1.0372, 1.0069, 12.2201},
    {0.1441, 9.0007, 10.7652},
    {-1.7367, -1.6550, 13.4872},
    {0.5549, -0.6564, 18.4088},
    {-0.1406, 0.7669, 19.1439},
    {-1.2182, -0.1235, 10.8950},
    {-1.1107, 0.2170, 11.8411},
    {-0.3216, -0.4694, 11.0418},
    {0.3744, -0.4388, 10.9322},
    {0.1448, -0.1785, 9.5980},
    {0.1666, -0.7908, 12.4011},
    {0.0433, -1.5338, 15.1137},
    {0.7403, -2.6245, 12.1583},
    {-0.4061, 0.6499, 14.9802},
    {1.2193, -2.9352, 13.8264},
    {-0.0579, -0.2477, 9.0577},
    {0.6063, -0.9355, 12.2987},
    {0.2165, 0.4706, 12.8809},
    {0.2471, -1.3248, 6.9137},
    {-1.4768, -0.1191, 10.8204},
    {-0.8711, 0.2342, 12.7921},
    {0.8029, 0.0314, 12.5637},
    {-0.8074, -0.2343, 13.7262},
    {1.6147, 0.2931, 13.9025},
    {0.6557, -0.4965, 10.2702},
    {-0.1433, -0.3107, 8.2408},
    {-0.3745, 0.6421, 10.6690},
    {0.0425, 0.7408, 11.0849},
    {0.1927, 2.8091, 15.3510},
    {-0.0046, 0.0608, 12.9028},
    {0.5915, -0.4333, 15.7030},
    {0.0175, -0.2490, 13.1109},
    {-1.3038, -0.4535, 10.6906},
    {0.1742, -0.0164, 9.5823},
    {-0.6549, 0.9122, 10.4746},
    {0.7608, 0.6414, 9.6472},
    {-0.2986, -0.5123, 12.8267},
    {-0.2044, -0.4302, 9.6717},
    {-0.2646, 1.3006, 10.2886},
    {1.2594, -0.1323, 29.1166},
    {0.1441, 0.2741, 8.6154},
    {-2.2652, -0.6586, 8.5268},
    {0.1932, 0.0627, 10.5463},
    {0.9215, 0.0224, 48.6213},
    {0.5633, -2.1610, 11.8998},
    {-0.3519, 0.6573, 11.1949},
    {-0.6039, 0.7150, 14.9878},
    {0.1285, -0.5229, 14.1976},
    {0.0662, -0.7380, 2.9496},
    {-0.1421, -1.9788, 12.3372},
    {0.1734, 0.2572, 14.0078},
    {-0.0665, 0.3457, 11.9268},
    {-1.0394, -0.1704, 10.9297},
    {-0.7063, -0.0604, 17.0109},
    {0.5839, -0.0865, 7.2679},
    {1.0145, -0.8588, 25.8382},
    {0.3558, -0.2312, 21.1072},
    {0.2614, 0.0733, 14.8433},
    {-0.1801, 2.7075, 11.5700},
    {-2.8837, -1.5081, 16.5361},
    {-0.3924, -0.7038, 18.4806},
    {-0.2858, -0.2693, 50.7251},
    {-0.4183, -0.6299, 9.7705},
    {0.0318, 1.6048, 8.5904},
    {-1.5317, 1.4113, 10.5771},
    {-0.6969, 0.6479, 12.8965},
    {-0.1196, 0.4799, 8.6123},
    {0.4427, 1.3902, 9.3161},
    {1.6309, 1.5445, 13.8602},
    {-0.9960, -0.4575, 12.2487},
    {-1.0583, 0.5200, 12.0843},
    {0.4724, -0.7612, 9.3514},
    {-0.2481, -0.0071, 9.8021},
    {-0.9461, -0.1936, 9.8452},
    {-0.1324, -0.1429, 12.8235},
    {-1.9104, 1.9811, 10.9401},
    {0.1762, 0.2592, 12.3553},
    {-0.1759, 0.1616, 14.5339},
    {0.0109, -0.4928, 12.1309},
    {-0.1492, -0.9156, 13.2090},
    {-0.3398, -0.4414, 16.3294},
    {-0.2913, 0.0107, 28.0843},
    {0.6009, -1.1908, 26.5119},
    {-0.3280, 0.1644, 28.3743},
    {-0.2675, -0.0999, 23.8431},
    {-0.3333, -1.3745, 13.8707},
    {0.4641, -0.7375, 17.5999},
    {-0.0970, -0.0848, 57.8530},
    {0.0926, 0.1729, 16.4921},
    {0.1473, -0.3803, 10.9429},
    {0.1986, 1.4312, 10.7418},
    {0.2098, 0.1403, 10.0692},
    {0.4346, 0.4498, 13.1042},
    {0.3342, 0.6688, 10.5194},
    {0.1420, -0.0888, 2.8330},
    {-0.5448, -1.1885, 14.2818},
    {-1.9813, -0.6726, 11.5161},
    {-0.1755, 0.6749, 12.5030},
    {0.6128, -0.3006, 17.0449},
    {-1.3402, -0.4624, 16.4793},
    {1.0077, 0.1925, 14.0816},
    {0.0716, -3.5149, 12.1269},
    {-0.5329, 0.4237, 10.7860},
    {-0.9934, 0.2926, 13.5570},
    {-0.1390, 2.0145, 18.3353},
    {-0.3137, -0.8095, 18.1272},
    {0.6187, -0.3666, 22.5001},
    {0.1667, -0.3024, 19.5756},
    {0.4493, 0.1864, 34.3601},
    {0.3326, -1.2499, 11.8937},
    {0.3385, 0.4007, 56.2124},
    {0.6348, 0.4221, 13.6905},
    {-0.6527, -0.2568, 10.3225},
    {0.0211, 1.8233, 10.5618},
    {-0.3709, -0.0417, 10.3785},
    {0.0186, 5.9677, 46.6491},
    {-0.6773, -1.5124, 10.9839},
    {-0.0969, 0.1986, 13.3788},
    {-0.5579, 0.2140, 10.3720},
    {2.0400, -0.1238, 14.0650},
    {0.3654, -1.1547, 15.2675},
    {1.6639, -0.6139, 20.0293},
    {0.5457, -0.5496, 8.7627},
    {-0.2244, 0.4872, 13.5356},
    {-0.0109, 1.1239, 12.7996},
    {-0.2948, 0.9667, 21.0509},
    {0.3694, -0.0073, 20.6178},
    {1.1298, -0.1992, 13.3772},
    {0.3940, 1.4724, 11.1151},
    {0.8196, -1.3219, 10.3183},
    {-0.5176, 0.6872, 16.4502},
    {1.0247, 1.3357, 15.4421},
    {-0.4389, -0.7942, 21.6071},
    {0.1503, 0.6713, 21.4072},
    {0.7439, 0.3339, 11.8614},
    {1.9473, -1.8569, 59.9233},
    {0.2036, -0.6219, 12.2797},
    {-2.1316, -1.4718, 12.9952},
    {-0.9411, -1.3318, 10.8652},
    {-0.9698, -1.3693, 10.7628},
    {1.3794, -0.0753, 10.5365},
    {-0.2359, 0.2716, 3.6261},
    {-0.5738, -0.8138, 21.3626},
    {-0.9378, 0.4538, 10.8733},
    {-0.8547, 0.8713, 9.1278},
    {0.7640, -0.2306, 16.7595},
    {0.1510, 0.4191, 10.6447},
    {-0.6621, 0.8300, 9.2625},
    {-0.1723, -0.3157, 10.4507},
    {0.3904, 0.4474, 25.7965},
    {1.5127, -0.6019, 12.6573},
    {-0.3349, 2.5972, 11.9242},
    {0.6763, 1.3100, 9.8190},
    {2.9515, -0.2199, 9.7354},
    {0.1120, -1.3046, 12.2855},
    {-0.2570, 0.6420, 8.6163},
    {0.2074, 11.3748, 10.2842},
    {-0.5206, -0.5828, 14.5651},
    {1.1864, 0.1899, 12.5892},
    {1.3461, -0.1903, 14.2121},
    {0.8051, 0.0257, 15.4102},
    {2.2727, 0.5977, 11.4655},
    {0.3406, -0.4280, 12.1976},
    {-0.0323, -1.2575, 13.0054},
    {0.3097, -1.0959, 13.7046},
    {0.8978, -0.6384, 11.6378},
    {-0.3198, 1.1749, 11.0120},
    {0.3868, -0.1873, 2.3033},
    {-1.5331, -0.6779, 17.6983},
    {-1.4956, 0.6006, 11.3044},
    {-1.9744, -0.5927, 10.4643},
    {0.9388, -0.0032, 12.7964},
    {-0.0787, 1.0532, 13.9154},
    {0.1515, 1.4026, 9.6500},
    {0.2733, -0.3055, 18.5640},
    {0.3756, -1.5092, 22.9276},
    {-0.5596, 0.3456, 9.5815},
    {0.0718, 0.1999, 1.9269},
    {-0.6329, -0.2235, 10.6002},
    {-0.3364, -0.8125, 9.7749},
    {1.2289, 1.2814, 12.9333},
    {0.3904, -0.6915, 10.7224},
    {-0.5750, -3.3361, 11.5942},
    {-0.5920, 0.2045, 14.2630},
    {-0.4821, -0.5035, 13.9889},
    {0.7116, -0.0945, 15.1384},
    {-0.0518, 0.0579, 1.9955},
    {-0.0597, 0.0003, 0.5739},
    {-0.3902, -1.0059, 12.8203},
    {-21.0027, -0.4849, 9.6799},
    {10.4591, -1.8360, 10.5605},
    {1.1448, -0.2395, 11.3149},
    {0.1977, -0.0760, 10.7772},
    {0.7368, 0.9991, 7.1922},
    {-0.0621, -0.0107, 11.3858},
    {-1.5968, 0.3179, 14.2252},
    {-0.8898, 0.5177, 12.5384},
    {-0.8200, -1.8182, 13.2636},
    {0.4478, -0.0205, 12.6064},
    {0.0627, 0.5888, 19.0571},
    {-0.0037, -0.6045, 15.8981},
    {-1.2142, -0.7683, 14.5702},
    {-0.5217, -0.7989, 9.1816},
    {-0.0788, 0.0248, 8.9574},
    {-0.1965, 0.0625, 2.1219},
    {-0.7314, -0.4227, 12.1314},
    {-0.8643, -0.0783, 8.9139},
    {0.4591, 1.7313, 13.4562},
    {0.4208, 1.1718, 13.0542},
    {-0.1905, -0.5220, 10.7216},
    {-1.2935, -1.0549, 10.5435},
    {1.1469, -0.6854, 10.8847},
    {-0.1549, -0.0015, 14.5747},
    {0.0282, -0.1108, 17.6673},
    {-1.4340, 0.9569, 11.5516},
    {2.7995, -0.2169, 11.9186},
    {0.5638, 0.1481, 12.3588},
    {1.1762, 0.0467, 8.5649},
    {-3.4609, 0.3077, 11.5792},
    {-0.5964, 0.1515, 10.4018},
    {-0.0482, 0.1650, 2.5489},
    {0.3190, -0.0177, 10.6595},
    {0.0966, -0.8140, 11.0213},
    {-0.1952, 0.4875, 11.2267},
    {-0.6309, -1.3560, 10.5250},
    {-0.1096, 0.2043, 9.1437},
    {-0.0622, -0.3246, 15.6413},
    {-0.0979, 1.0840, 14.4459},
    {-0.6951, 0.6166, 11.6448},
    {-0.2028, 0.4331, 14.3468},
    {-0.2211, -0.6495, 15.4047},
    {-0.7257, -1.6617, 12.6316},
    {0.5973, 0.0325, 8.2523},
    {0.1022, 0.4444, 12.1332},
    {1.1756, 0.6706, 9.8655},
    {-0.0642, 0.0481, 14.0401},
    {1.2853, 0.9612, 13.5996},
    {0.5670, -0.8304, 12.2221},
    {-0.8562, -0.2001, 9.8342},
    {0.2289, 0.7008, 16.4604},
    {-0.1418, 0.3940, 12.1779},
    {0.4897, -0.0211, 11.3028},
    {-0.5344, 0.3455, 10.2024},
    {0.2367, 1.8539, 12.3079},
    {0.3129, -0.8794, 8.5731},
    {0.3128, -0.3025, 10.5069},
    {-1.9975, -0.0452, 12.0719},
    {-0.3919, 0.3417, 11.3710},
    {-0.5795, 1.3715, 11.3435},
    {-0.6335, -0.0934, 9.7467},
    {-0.3170, 0.2706, 14.0741},
    {0.1856, 0.2764, 18.3547},
    {-1.8017, -0.3175, 16.4553},
    {-0.1202, -0.9002, 9.0953},
    {1.0549, 0.3981, 9.6940},
    {0.2137, -0.7695, 13.7998},
    {-0.7628, -0.1297, 11.1557},
    {-0.0078, -0.1660, 2.2023},
    {-0.1238, 0.2777, 8.7870},
    {0.0159, 0.7104, 13.7810},
    {0.7946, -0.1948, 10.8564},
    {-0.5234, -0.1262, 13.0658},
    {-1.4198, 1.7861, 11.8287},
    {-0.5704, 0.5781, 9.1014},
    {-0.0058, -0.5997, 12.9575},
    {0.5382, -1.5393, 11.2806},
    {0.6636, 0.6778, 10.4624},
    {0.4142, -0.5845, 14.2032},
    {0.1008, -0.0736, 2.3822},
    {0.0565, 0.1578, 1.8088},
    {-0.2515, 0.6424, 11.4215},
    {0.0993, 0.2876, 16.5590},
    {0.1898, -1.2504, 11.6015},
    {-0.0756, 0.7803, 11.8845},
    {0.7467, 0.5682, 10.9364},
    {-0.6246, 0.4271, 14.2403},
    {0.2190, 0.2187, 14.7523},
    {-1.6509, 0.4339, 10.7458},
    {0.0572, 0.0546, 13.2145},
    {1.4062, 1.0841, 9.0238},
    {-1.3647, 1.1728, 7.6134},
    {0.0879, -0.3764, 11.5673},
    {0.1422, -0.1223, 11.6722},
    {0.4347, 0.4127, 11.0985},
    {-0.2703, -0.3339, 11.4281},
    {0.0872, 0.0014, 9.5844},
    {-0.2071, 1.3025, 9.9200},
    {-0.0411, -0.0370, 15.0473},
    {0.7524, -1.5183, 12.5562},
    {-0.0805, -0.8513, 12.3558},
    {0.3892, -0.3602, 9.6108},
    {-0.0221, 0.2440, 6.2580},
    {-0.2699, 0.2377, 7.4454},
    {-0.9139, -0.6379, 10.9641},
    {-0.0829, -0.1022, 10.2889},
    {-1.9885, 1.4329, 3.0055},
    {0.1712, 0.4107, 8.2643},
    {-1.4797, 1.0302, 11.1436},
    {1.1638, 0.0161, 8.6553},
    {-0.5958, -1.3240, 8.6694},
    {0.9306, 0.1385, 13.7910},
    {-1.0200, -0.3659, 11.0281},
    {-1.0977, -1.1049, 15.3793},
    {-0.4605, -0.6687, 14.6088},
    {1.6486, -0.8200, 12.3950},
    {1.2397, -0.2581, 14.6966},
    {0.7225, 0.4684, 14.5082},
    {-0.9384, -1.1829, 12.2919},
    {-0.0109, -1.7253, 7.4303},
    {0.5449, -0.9945, 11.8857},
    {0.0050, 0.0050, -58.5000},
    {0.0274, 0.1012, 10.2140},
    {0.0000, -0.0000, 6.3545},
    {-0.0000, -0.0000, 6.3545},
    {-0.0000, -0.0000, 6.3545},
    {-0.0000, 0.0000, 6.3545},
    {-0.0000, 0.0000, 6.3545},
    {-0.0001, -0.0000, 6.3545},
    {0.0000, -0.0001, 9.6011},
    {0.0000, 0.0000, 8.9811},
    {0.0000, -0.0000, 4.7588},
    {0.0000, -0.0000, 6.3545},
    {0.0000, 0.0000, 4.7588},
    {0.0000, -0.0000, 4.7588},
    {-0.0001, -0.0000, 4.7588},
    {0.0000, 0.0000, 8.0639},
    {0.0001, 0.0000, 7.9559},
    {0.0000, 0.0000, 4.7588},
    {-0.0001, -0.0000, 6.3546},
    {0.0000, -0.0000, 6.3546},
    {0.0000, 0.0000, 9.6250},
    {0.0000, -0.0001, 6.3547},
    {0.0000, 0.0000, 4.7588},
    {0.0000, 0.0000, 4.7588},
    {-0.0000, 0.0001, 6.3545},
    {0.0000, 0.0000, 4.7588},
    {0.0000, -0.0000, 4.7588},
    {-0.0000, -0.0000, 6.4682},
    {0.0000, -0.0000, 7.4896},
    {-0.0000, -0.0000, 4.7588},
    {0.0000, -0.0001, 4.7588},
    {0.0000, 0.0000, 10.2879},
    {0.0000, 0.0000, 10.2879},
    {-0.0000, 0.0000, 4.2872},
    {-0.0000, 0.0000, 4.2872},
    {0.0000, 0.0000, 5.4408},
    {0.0000, 0.0000, 5.4408},
    {0.0000, 0.0000, 6.6914},
    {0.0000, 0.0000, 6.6914},
    {0.0000, 0.0000, 8.1101},
    {0.0000, 0.0000, 8.1101},
    {0.0000, 0.0000, 5.4705},
    {0.0000, 0.0000, 5.4705},
    {0.0000, 0.0000, 2.9269},
    {0.0000, 0.0000, 2.9269},
    {0.0000, 0.0000, 4.2964},
    {0.0000, 0.0000, 4.2964},
    {0.0000, 0.0000, 6.6110},
    {0.0000, 0.0000, 6.6110},
    {0.0000, 0.0000, 6.7949},
    {0.0000, 0.0000, 6.7949},
    {0.0000, 0.0000, 2.4539},
    {0.0000, 0.0000, 2.4539},
    {0.0000, 0.0000, 4.8804},
    {0.0000, 0.0000, 4.8804},
    {0.0000, 0.0000, 2.5729},
    {0.0000, 0.0000, 2.5729},
    {0.0000, 0.0000, 2.6337},
    {0.0000, 0.0000, 2.6337},
    {0.0000, 0.0000, 2.2540},
    {0.0000, 0.0000, 2.2540},
    {0.0000, 0.0000, 2.7447},
    {0.0000, 0.0000, 2.7447},
    {0.0000, 0.0000, 3.9962},
    {0.0000, 0.0000, 3.9962},
    {0.0000, 0.0000, 4.1193},
    {0.0000, 0.0000, 4.1193},
    {0.0000, 0.0000, 3.1188},
    {0.0000, 0.0000, 3.1188},
    {0.0000, 0.0000, 2.7513},
    {0.0000, 0.0000, 2.7513},
    {0.0000, 0.0000, 3.0531},
    {0.0000, 0.0000, 3.0531},
    {0.0000, 0.0000, 2.8841},
    {0.0000, 0.0000, 2.8841},
    {0.0000, 0.0000, 4.3798},
    {0.0000, 0.0000, 4.3798},
    {0.0000, 0.0000, 2.4566},
    {0.0000, 0.0000, 2.4566},
    {0.0000, 0.0000, 2.8639},
    {0.0000, 0.0000, 2.8639},
    {0.0000, 0.0000, 4.1328},
    {0.0000, 0.0000, 4.1328},
    {0.0000, 0.0000, 3.9131},
    {0.0000, 0.0000, 3.9131},
    {0.0000, 0.0000, 4.0338},
    {0.0000, 0.0000, 4.0338},
    {0.0000, 0.0000, 4.1589},
    {0.0000, 0.0000, 4.1589},
    {0.0000, 0.0000, 4.1599},
    {0.0000, 0.0000, 4.1599},
    {0.0000, 0.0000, 3.9159},
    {0.0000, 0.0000, 3.9159},
    {0.0000, 0.0000, 3.9304},
    {0.0000, 0.0000, 3.9304},
    {0.0000, 0.0000, 2.8996},
    {0.0000, 0.0000, 2.8996},
    {0.0000, 0.0000, 2.8709},
    {0.0000, 0.0000, 2.8709},
    {0.0000, 0.0000, 3.7999},
    {0.0000, 0.0000, 3.7999},
    {0.0000, 0.0000, 3.7998},
    {0.0000, 0.0000, 3.7998},
    {-0.0000, 0.0000, 3.0722},
    {-0.0000, 0.0000, 3.0722},
    {0.0000, 0.0000, 3.7998},
    {0.0000, 0.0000, 3.7998},
    {0.0000, 0.0000, 3.7999},
    {0.0000, 0.0000, 3.7999},
    {0.0000, 0.0000, 3.2406},
    {0.0000, 0.0000, 3.2406},
    {0.0000, -0.0000, 2.7555},
    {0.0000, -0.0000, 2.7555},
    {0.0000, 0.0000, 3.6932},
    {0.0000, 0.0000, 3.6932},
    {0.0000, 0.0000, 4.1513},
    {0.0000, 0.0000, 4.1513},
    {0.0000, 0.0000, 4.2000},
    {0.0000, 0.0000, 4.2000},
    {-0.0000, 0.0000, 10.3819},
    {-0.0000, 0.0000, 10.3819},
    {-0.0000, 0.0000, 3.4602},
    {-0.0000, 0.0000, 3.4602},
    {-0.0000, 0.0000, 6.5169},
    {-0.0000, 0.0000, 6.5169},
    {0.0000, -0.0000, 6.9131},
    {0.0000, -0.0000, 6.9131},
    {0.0000, -0.0000, 6.0934},
    {0.0000, -0.0000, 6.0934},
    {0.0000, 0.0000, 6.2489},
    {0.0000, 0.0000, 6.2489},
    {0.0000, -0.0000, 6.0063},
    {0.0000, -0.0000, 6.0063},
    {0.0000, 0.0000, 6.8545},
    {0.0000, 0.0000, 6.8545},
    {-0.0000, -0.0000, 6.7728},
    {-0.0000, -0.0000, 6.7728},
    {0.0000, 0.0000, 5.9968},
    {0.0000, 0.0000, 5.9968},
    {0.0000, 0.0000, 5.1696},
    {0.0000, 0.0000, 5.1696},
    {0.0000, 0.0000, 6.3492},
    {0.0000, 0.0000, 6.3492},
    {0.0000, 0.0000, 7.4368},
    {0.0000, 0.0000, 7.4368},
    {0.0000, 0.0000, 11.2536},
    {0.0000, 0.0000, 11.2536},
    {0.0000, 0.0000, 7.9680},
    {0.0000, 0.0000, 7.9680},
    {0.0000, 0.0000, 6.6762},
    {0.0000, 0.0000, 6.6762},
    {0.0000, 0.0000, 6.3345},
    {0.0000, 0.0000, 6.3345},
    {0.0000, 0.0000, 6.1247},
    {0.0000, 0.0000, 6.1247},
    {0.0000, 0.0000, 12.7248},
    {0.0000, 0.0000, 12.7248},
    {0.0000, 0.0000, 6.0548},
    {0.0000, 0.0000, 6.0548},
    {0.0000, -0.0000, 2.0968},
    {0.0000, -0.0000, 2.0968},
    {0.0000, 0.0000, 6.3657},
    {0.0000, 0.0000, 6.3657},
    {0.0000, 0.0000, 2.4895},
    {0.0000, 0.0000, 2.4895},
    {0.0000, 0.0000, 2.8160},
    {0.0000, 0.0000, 2.8160},
    {0.0000, 0.0000, 3.9152},
    {0.0000, 0.0000, 3.9152},
    {0.0000, 0.0000, 2.3593},
    {0.0000, 0.0000, 2.3593},
    {0.0000, 0.0000, 6.3529},
    {0.0000, 0.0000, 6.3529},
    {0.0000, 0.0000, 2.8125},
    {0.0000, 0.0000, 2.8125},
    {0.0000, 0.0000, 10.7333},
    {0.0000, 0.0000, 10.7333},
    {-0.0000, 0.0000, 7.8504},
    {-0.0000, 0.0000, 7.8504},
    {0.0000, -0.0000, 4.5152},
    {0.0000, -0.0000, 4.5152},
    {0.0000, -0.0000, 3.5871},
    {0.0000, -0.0000, 3.5871},
    {0.0000, 0.0000, 4.6973},
    {0.0000, 0.0000, 4.6973},
    {-0.0000, -0.0000, 4.6323},
    {-0.0000, -0.0000, 4.6323},
    {-0.0000, 0.0000, 3.7826},
    {-0.0000, 0.0000, 3.7826},
    {-0.0000, 0.0000, 6.6564},
    {-0.0000, 0.0000, 6.6564},
    {0.0000, 0.0000, 3.0450},
    {0.0000, 0.0000, 3.0450},
    {-0.0000, -0.0000, 6.5891},
    {-0.0000, -0.0000, 6.5891},
    {0.0000, -0.0000, 6.5891},
    {0.0000, -0.0000, 6.5891},
    {0.0000, -0.0000, 2.0539},
    {0.0000, -0.0000, 2.0539},
    {0.0000, 0.0000, 4.5359},
    {0.0000, 0.0000, 4.5359},
    {-0.0000, 0.0000, 4.8248},
    {-0.0000, 0.0000, 4.8248},
    {0.0000, 0.0000, 4.8224},
    {0.0000, 0.0000, 4.8224},
    {0.0000, 0.0000, 4.8214},
    {0.0000, 0.0000, 4.8214},
    {0.0000, -0.0000, 4.8201},
    {0.0000, -0.0000, 4.8201},
    {0.0000, -0.0000, 8.6845},
    {0.0000, -0.0000, 8.6845},
    {-0.0000, 0.0000, 4.0612},
    {-0.0000, 0.0000, 4.0612},
    {0.0000, 0.0000, 11.6199},
    {0.0000, 0.0000, 11.6199},
    {0.0000, 0.0000, 14.2580},
    {0.0000, 0.0000, 14.2580},
    {0.0000, 0.0000, 11.3777},
    {0.0000, 0.0000, 11.3777},
    {0.0000, 0.0000, 13.6152},
    {0.0000, 0.0000, 13.6152},
    {0.0000, 0.0000, 7.3268},
    {0.0000, 0.0000, 7.3268},
    {0.0000, 0.0000, 9.5630},
    {0.0000, 0.0000, 9.5630},
    {0.0000, 0.0000, 2.1151},
    {0.0000, 0.0000, 2.1151},
    {0.0000, 0.0000, 2.0531},
    {0.0000, 0.0000, 2.0531},
    {0.0000, 0.0000, 2.1394},
    {0.0000, 0.0000, 2.1394},
    {0.0000, 0.0000, 4.1067},
    {0.0000, 0.0000, 4.1067},
    {-0.0000, -0.0000, 3.8062},
    {-0.0000, -0.0000, 3.8062},
    {0.0000, 0.0000, 33.2539},
    {0.0000, 0.0000, 33.2539},
    {-0.0000, 0.0000, 33.2539},
    {-0.0000, 0.0000, 33.2539},
    {0.0000, -0.0000, 33.2539},
    {0.0000, -0.0000, 33.2539},
    {-0.0000, 0.0000, 33.2539},
    {-0.0000, 0.0000, 33.2539},
    {-0.0000, 0.0000, 105.9527},
    {-0.0000, 0.0000, 105.9527},
    {0.0000, 0.0000, 105.9527},
    {0.0000, 0.0000, 105.9527},
    {0.0000, 0.0000, 105.9527},
    {0.0000, 0.0000, 105.9527},
    {0.0000, 0.0000, 105.9527},
    {0.0000, 0.0000, 105.9527},
    {-0.0000, -0.0000, 53.2168},
    {-0.0000, -0.0000, 53.2168},
    {-0.0000, -0.0000, 53.2168},
    {-0.0000, -0.0000, 53.2168},
    {-0.0000, 0.0000, 53.2168},
    {-0.0000, 0.0000, 53.2168},
    {0.0000, 0.0000, 68.3765},
    {0.0000, 0.0000, 68.3765},
    {0.0000, 0.0000, 21.9246},
    {0.0000, 0.0000, 21.9246},
    {0.0000, 0.0000, 68.3765},
    {0.0000, 0.0000, 68.3765},
    {0.0000, 0.0000, 68.3765},
    {0.0000, 0.0000, 68.3765},
    {-0.0000, 0.0000, 21.9246},
    {-0.0000, 0.0000, 21.9246},
    {0.0000, 0.0000, 68.3765},
    {0.0000, 0.0000, 68.3765},
    {-0.0000, 0.0000, 53.2168},
    {-0.0000, 0.0000, 53.2168},
    {0.0000, 0.0000, 53.2168},
    {0.0000, 0.0000, 53.2168},
    {0.0000, -0.0000, 53.2168},
    {0.0000, -0.0000, 53.2168},
    {0.0000, -0.0000, 83.5361},
    {0.0000, -0.0000, 83.5361},
    {0.0000, 0.0000, 83.5361},
    {0.0000, 0.0000, 83.5361},
    {-0.0000, 0.0000, 83.5361},
    {-0.0000, 0.0000, 83.5361},
    {0.0000, -0.0000, 83.5361},
    {0.0000, -0.0000, 83.5361},
    {0.0000, 0.0000, 83.5361},
    {0.0000, 0.0000, 83.5361},
    {0.0000, 0.0000, 83.5361},
    {0.0000, 0.0000, 83.5361},
    {0.0000, 0.0000, 83.5361},
    {0.0000, 0.0000, 83.5361},
    {-0.0000, 0.0000, 83.5361},
    {-0.0000, 0.0000, 83.5361},
    {-0.0000, -0.0000, 83.5361},
    {-0.0000, -0.0000, 83.5361},
    {-0.0000, -0.0000, 83.5361},
    {-0.0000, -0.0000, 83.5361},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {5.3236, -6.9183, 15.2709},
    {-28.9393, 2.7243, 11.5149},
    {73.6739, 0.2909, 15.2718},
    {15.1802, 33.5428, 14.0797},
    {-93.7194, -12.3754, 15.7570},
    {-91.6878, -11.9253, 20.0496},
    {-105.6564, -4.0749, 19.9999},
    {-105.7491, -3.4201, 23.9676},
    {-46.3772, -17.8844, 18.4610},
    {-54.8649, -16.2352, 22.3707},
    {-71.9861, -6.8754, 5.5890},
    {-71.9933, 0.6832, 7.8963},
    {-82.1161, 19.0183, 18.4070},
    {-85.8341, 21.4849, 22.2806},
    {0.9998, -2.1366, 13.8834},
    {4.1310, -12.7765, 17.6579},
    {-28.8947, -11.2089, 16.0615},
    {-23.6995, -2.9176, 19.2405},
    {-13.1297, 14.3869, 3.7681},
    {-44.0495, 24.0619, 18.3708},
    {-43.8666, 27.8763, 22.0202},
    {-72.3014, 30.1525, 13.2200},
    {-73.2102, 30.0262, 16.7237},
    {36.1587, -16.8522, 20.3798},
    {44.2073, -14.1030, 24.5203},
    {0.0000, 0.0000, 18.4757},
    {18.7926, -20.9007, 22.4097},
    {50.0144, -8.0119, 3.9822},
    {-5.6039, -6.0621, 3.9822},
    {21.7855, 14.6527, 3.9822},
    {2.0078, 0.2705, 15.1377},
    {-14.8852, 14.4471, 15.2839},
    {1.4513, 25.9965, 19.2242},
    {-26.6346, 34.5560, 19.2373},
    {-24.5663, 32.2857, 23.3382},
    {73.4864, -5.1710, 19.3524},
    {62.5289, -5.9105, 23.5119},
    {56.4068, 0.2800, 15.2839},
    {39.0762, 14.0191, 20.1996},
    {56.8798, 22.5820, 3.7681},
    {36.1261, 27.8929, 24.5451},
    {23.8722, 25.3876, 17.8860},
    {21.9285, 26.3574, 21.4706},
    {77.3105, 16.4127, 4.6362},
    {72.2327, 23.4801, 6.4822},
    {67.7854, 29.8742, 17.0351},
    {67.6453, 30.2640, 20.4499},
    {-57.3826, -9.7940, 7.0378},
    {-68.6428, 7.1349, 7.0382},
    {-5.6520, 4.2469, 8.9100},
    {-20.4475, 7.1454, 9.3783},
    {-57.0150, 24.0660, 7.0378},
    {45.5847, -8.2349, 4.6301},
    {20.5571, 7.1458, 4.6300},
    {-4.5004, 22.5255, 4.6301},
    {49.9584, 7.3884, 9.3783},
    {40.7579, 23.1485, 4.6301},
    {-8.4587, 7.1704, 4.3100},
    {-8.5642, 7.2759, 4.1746},
    {49.5419, 7.1215, 4.3347},
    {49.5419, 7.1215, 4.1746},
    {-0.0300, -2.8700, 10.8328},
    {-0.0100, 0.0288, 8.7940},
    {-0.0201, 0.0333, 8.7940},
    {0.0341, 0.0334, 8.7940},
    {-0.0300, -0.0300, 8.7940},
    {0.0000, -0.0000, 0.6841},
    {-0.0000, 0.0000, 2.1641},
    {0.0001, -0.0000, 1.6240},
    {-0.0002, 0.0001, -0.1794},
    {8.2506, 0.2587, 0.6328},
    {7.1356, 19.9816, 7.9500},
    {0.0000, -0.0000, 0.6841},
    {-0.0000, 0.0000, 2.1641},
    {0.0001, -0.0000, 1.6240},
    {-0.0002, 0.0001, -0.1794},
    {0.5997, -0.9821, 20.9216},
    {0.0334, 0.7933, 15.9106},
    {0.2839, 0.2612, 11.2965},
    {0.2839, 0.2612, 11.2965},
    {-0.1473, 0.1693, 19.9806},
    {-4.4462, -0.3389, 19.0701},
    {-0.1255, -0.1261, 15.9170},
    {-0.1592, -0.0795, 15.9170},
    {-1.1284, -0.2260, 20.9216},
    {0.5997, -0.9821, 20.9216},
    {0.5997, -0.9821, 20.9216},
    {0.5997, -0.9821, 20.9216},
    {0.5997, -0.9821, 20.9216},
    {0.0334, -0.5737, 21.2410},
    {0.0334, 0.7933, 15.9106},
    {0.0334, 0.7933, 15.9106},
    {0.0334, 0.7933, 15.9106},
    {0.0334, 0.7933, 15.9106},
    {0.0334, 0.7933, 15.9106},
    {0.0334, 0.7933, 15.9106},
    {0.0334, 0.7933, 15.9106},
    {0.2839, 0.2612, 11.2965},
    {0.2839, 0.2612, 11.2965},
    {0.2839, 0.2612, 11.2965},
    {0.0334, 0.7933, 15.9106},
    {0.0334, 0.7933, 15.9106},
    {-0.2132, 0.7649, 15.9106},
    {0.2839, 0.2612, 11.2965},
    {0.2839, 0.2612, 11.2965},
    {-0.1382, -0.1594, 8.5021},
    {-0.1382, -0.1594, 8.5021},
    {0.2244, 0.0805, 9.2479},
    {0.2244, 0.0805, 9.2479},
    {-1.6365, -0.1605, 26.9343},
    {-0.1451, 0.1794, 29.0130},
    {-0.0102, -1.6288, 9.9990},
    {0.0338, -0.0742, 11.7463},
    {0.0338, -0.0742, 11.7463},
    {-0.0000, -0.0001, 8.3149},
    {-0.0000, -0.0001, 8.3149},
    {-0.0000, -0.0001, 8.3149},
    {0.8358, -1.0038, 9.6323},
    {-0.6483, 1.1340, 9.6323},
    {0.0121, -1.3061, 9.6323},
    {0.0121, -1.3061, 9.6323},
    {0.0000, 0.0000, 5.7822},
    {2.3953, -10.5372, 1.4473},
    {-0.5127, -0.0001, 7.5066},
    {1.6046, 6.8938, 3.6886},
    {23.4727, -3.3300, 4.0210},
    {0.0000, 0.0000, 3.0086},
    {-0.0391, 0.0391, 10.3140},
    {-0.0250, 0.0391, 10.0440},
    {0.0000, 0.0097, 13.9940},
    {-0.0207, -0.0500, 47.1204},
    {0.0000, 0.0000, 8.9740},
    {-0.0294, 0.0294, 9.3440},
    {-0.0351, 0.0411, 8.9740},
    {0.0186, 0.0391, 35.8800},
    {0.0500, 0.0024, 48.9940},
    {0.0300, 0.0262, 8.7940},
    {-0.0201, 0.0333, 8.7940},
    {0.0341, 0.0334, 8.7940},
    {-0.0351, 0.0411, 8.9740},
    {0.0000, 0.0000, 8.8240},
    {0.0000, -0.0200, 35.7000},
    {-0.3567, 0.1469, 11.2965},
    {0.3513, -0.1593, 11.2965},
    {0.0000, -0.0500, 11.0800},
    {0.0000, 0.0258, 22.1000},
    {-0.0150, 0.0250, 9.4140},
    {0.0000, 0.0327, 37.9437},
    {-0.0020, 0.0409, 9.3440},
    {-0.0300, -0.0300, 8.7940},
    {-0.0150, -0.0314, 29.4300},
    {-0.0150, -0.0050, 43.0092},
    {-0.0300, -0.0300, 11.2000},
    {0.0000, 0.0000, 28.6000},
    {-0.0053, -0.2384, 9.2479},
    {0.1492, -0.1860, 9.2479},
    {-0.1125, -0.1125, 5.4297},
    {-1.6288, 0.0102, 9.9990},
    {-1.6288, 0.0102, 9.9990},
    {-1.6288, 0.0102, 9.9990},
    {-1.6288, 0.0102, 9.9990},
    {-1.6288, 0.0102, 9.9990},
    {-1.6288, 0.0102, 9.9990},
    {-1.6288, 0.0102, 9.9990},
    {-1.6288, 0.0102, 9.9990},
    {-1.6288, 0.0102, 9.9990},
    {-1.6288, 0.0102, 9.9990},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {23.4271, 8.5268, 41.5187},
    {23.4271, 8.5268, 41.5187},
    {0.0000, 0.0000, 0.9000},
    {0.0098, -0.0344, 6.3200},
    {-0.0000, 0.0000, 11.0500},
    {-0.0000, 0.0000, 10.2125},
    {-0.0000, 0.0000, 11.0500},
    {-0.0000, 0.0000, 10.2125},
    {-12.4033, 10.0363, 16.9570},
    {2.0304, 4.2679, 19.6674},
    {-10.5421, 6.4285, 23.6385},
    {-8.2326, -45.2306, 17.6300},
    {-11.2087, -42.2546, 17.5857},
    {-32.4374, -20.7959, 10.9700},
    {-34.5992, -21.0378, 10.3554},
    {-49.9087, -3.5545, 20.5171},
    {-46.1574, -7.3057, 20.4649},
    {-10.5421, 6.4285, 23.6385},
    {19.2072, 19.6801, 12.4623},
    {23.6990, 8.6258, 3.9700},
    {37.5340, -20.7020, 2.9216},
    {38.0301, -8.5999, 2.9216},
    {35.0711, 46.3459, 2.9216},
    {32.3711, -48.9741, 2.9216},
    {49.7344, -5.5809, 2.9216},
    {42.3012, 26.7806, 2.9216},
    {42.9347, 23.3405, 9.4235},
    {41.7214, 1.8220, 9.3635},
    {42.5813, -1.1048, 9.5025},
    {18.1447, -3.4674, 9.7795},
    {1.5730, -26.0031, 9.4355},
    {43.4324, 33.0074, 2.9216},
    {5.2524, -28.8126, 2.9406},
    {-12.1620, 1.2184, 9.6615},
    {-6.0316, -0.9853, 9.7695},
    {-5.8670, 5.2704, 9.4075},
    {-3.9083, -3.0786, 9.5795},
    {4.1337, -31.2110, 9.2605},
    {27.4001, -44.0001, 2.9446},
    {1.6913, 8.6847, 9.6305},
    {2.6523, 1.1395, 9.6325},
    {9.4897, 5.2310, 9.8055},
    {-0.1147, -7.4181, 9.9435},
    {34.6656, -31.4591, 2.9236},
    {-4.9718, 32.6845, 9.7045},
    {-4.5987, -0.6689, 9.7525},
    {-11.4744, -0.4067, 9.8415},
    {-2.2489, -2.3627, 10.1835},
    {1.5792, 1.3600, 10.0525},
    {2.1950, -34.2622, 2.9216},
    {-24.8034, 35.1104, 9.2915},
    {-22.2785, 14.6381, 9.3745},
    {-1.3916, 5.1509, 9.6435},
    {-1.6785, -9.9839, 9.6735},
    {-8.7296, 13.7893, 9.2755},
    {25.0318, 26.6350, 9.4705},
    {-47.2070, -4.5399, 9.2605},
    {-43.3237, 18.9536, 6.3525},
    {0.0000, 0.0000, 3.7000},
    {0.0000, 0.0000, 3.7000},
    {0.0000, 0.0000, 3.4000},
    {0.0000, 0.0000, 1.5000},
    {0.0000, 0.0000, 3.4000},
    {0.0000, 0.0000, 2.8000},
    {-0.0104, -0.0060, 4.6994},
    {0.0000, 0.0000, 3.4000},
    {0.0000, 0.0000, 4.1000},
    {-0.0001, 0.0002, 4.8991},
    {-0.0000, 0.0000, 3.4000},
    {0.0000, 0.0000, 3.4884},
    {0.0000, 0.0000, 8.0000},
    {0.0000, 0.0000, 1.5000},
    {0.0000, 0.0000, 3.3010},
    {0.0000, 0.0000, 3.2975},
    {0.0000, 0.0000, 3.3010},
    {0.0000, 0.0000, 2.8000},
    {0.0000, 0.0000, 3.4884},
    {0.0000, 0.0000, 1.5000},
    {0.0000, 0.0000, 3.3010},
    {0.0000, 0.0000, 3.2975},
    {0.0000, 0.0000, 3.3010},
    {0.0000, 0.0000, 3.4000},
    {0.0000, 0.0000, 2.7000},
    {0.0000, 0.0000, 4.3000},
    {0.0000, 0.0000, 4.5000},
    {0.0000, 0.0000, 3.7000},
    {0.0000, 0.0000, 8.0000},
    {0.0000, 0.0000, 3.4884},
    {0.0000, 0.0000, 1.5000},
    {0.0000, 0.0000, 3.7000},
    {-0.0002, 0.0005, 2.7499},
    {0.0002, 0.0001, 3.3500},
    {0.0000, 0.0000, 4.3000},
    {0.0000, 0.0000, 7.2752},
    {-0.0046, 0.7454, 4.7107},
    {0.2050, -0.2105, 7.4867},
    {0.0000, 0.1017, 8.3798},
    {0.2050, -0.2105, 7.4867},
    {0.0000, 0.1017, 8.3798},
    {0.4069, 0.0708, 4.2781},
    {0.0000, 0.6000, 1.9680},
    {-0.1881, 0.1801, 2.9969},
    {0.0000, 0.0000, 1.5257},
    {-0.1881, 0.1801, 2.9969},
    {0.0000, 0.0000, 1.5257},
    {-0.1881, 0.1801, 2.9969},
    {0.0000, 0.0000, 1.5257},
    {0.1995, -0.1430, 4.9200},
    {0.0000, -0.6000, 4.8525},
    {0.2047, -0.4269, 4.9200},
    {0.0000, -0.6000, 4.8525},
    {0.1995, -0.1430, 4.9200},
    {0.0000, -0.6000, 4.8525},
    {-0.2047, 0.4269, 4.9200},
    {0.0000, 0.6000, 4.8525},
    {0.2047, -0.4269, 4.9200},
    {0.0000, -0.6000, 4.8525},
    {0.1995, -0.1430, 4.9200},
    {0.0000, -0.6000, 4.8525},
    {-0.2047, 0.4269, 4.9200},
    {0.0000, 0.6000, 4.8525},
    {0.0000, 0.0000, 6.5625},
    {-0.9382, 0.0970, 5.8064},
    {0.0000, 0.0000, 6.5625},
    {0.8548, -0.3986, 5.8064},
    {0.0000, 0.0000, 6.5625},
    {-0.7955, 0.5068, 5.8064},
    {0.0000, 0.0000, 6.5625},
    {-0.6842, -0.6493, 5.8064},
    {0.0000, 0.0000, 6.5625},
    {-0.8289, 0.4501, 5.8064},
    {0.0000, 0.0000, 6.5625},
    {-0.3655, -0.8695, 5.8064},
    {0.0000, 0.0000, 6.5625},
    {0.0165, 0.9431, 5.8064},
    {0.0000, 0.0000, 6.5625},
    {0.0132, -0.9431, 5.8064},
    {0.0000, 0.0000, 6.5625},
    {0.9432, 0.0066, 5.8064},
    {0.0000, 0.0000, 6.5625},
    {-0.9252, -0.1832, 5.8064},
    {0.0000, 0.0000, 6.5625},
    {-0.1019, 0.9377, 5.8064},
    {-0.1430, -0.1995, 4.9200},
    {-0.6000, 0.0000, 4.8525},
    {-0.3272, 0.3422, 4.9200},
    {-0.1864, 0.5703, 4.8525},
    {0.0386, 0.2424, 4.9200},
    {0.5365, 0.2687, 4.8525},
    {-0.2510, 0.4015, 4.9200},
    {-0.0669, 0.5963, 4.8525},
    {-0.1820, 0.1647, 4.9200},
    {0.0679, 0.5961, 4.8525},
    {-0.1504, 0.4490, 4.9200},
    {0.0742, 0.5954, 4.8525},
    {-0.1338, -0.2057, 4.9200},
    {-0.5994, -0.0272, 4.8525},
    {0.2002, -0.4291, 4.9200},
    {-0.0063, -0.6000, 4.8525},
    {0.1949, -0.1492, 4.9200},
    {-0.0188, -0.5997, 4.8525},
    {0.0878, 0.4653, 4.9200},
    {0.3552, 0.4836, 4.8525},
    {0.2316, -0.0813, 4.9200},
    {0.1684, -0.5759, 4.8525},
    {0.4735, -0.0040, 4.9200},
    {0.5388, -0.2640, 4.8525},
    {-0.0789, -0.2324, 4.9200},
    {-0.5741, -0.1744, 4.8525},
    {-0.3569, 0.3111, 4.9200},
    {-0.2373, 0.5511, 4.8525},
    {-0.1402, -0.2014, 4.9200},
    {-0.5999, -0.0084, 4.8525},
    {0.3057, -0.3615, 4.9200},
    {0.1512, -0.5806, 4.8525},
    {0.2241, -0.1000, 4.9200},
    {0.1206, -0.5877, 4.8525},
    {-0.4551, -0.1307, 4.9200},
    {-0.5916, 0.1001, 4.8525},
    {0.2060, -0.1335, 4.9200},
    {0.0283, -0.5993, 4.8525},
    {0.2290, -0.4144, 4.9200},
    {0.0345, -0.5990, 4.8525},
    {0.1550, -0.1903, 4.9200},
    {-0.1573, -0.5790, 4.8525},
    {0.1441, -0.4510, 4.9200},
    {-0.0825, -0.5943, 4.8525},
    {0.1943, 0.1499, 4.9200},
    {0.5747, -0.1724, 4.8525},
    {0.4636, 0.0962, 4.9200},
    {0.5824, -0.1441, 4.8525},
    {0.1302, 0.2080, 4.9200},
    {0.5988, 0.0377, 4.8525},
    {0.2857, -0.3775, 4.9200},
    {0.1196, -0.5880, 4.8525},
    {-0.2207, 0.1074, 4.9200},
    {-0.1011, 0.5914, 4.8525},
    {-0.3416, -0.3278, 4.9200},
    {-0.5700, -0.1874, 4.8525},
    {-0.0558, -0.2390, 4.9200},
    {-0.5543, -0.2296, 4.8525},
    {0.3314, -0.3382, 4.9200},
    {0.1934, -0.5680, 4.8525},
    {-0.3136, -0.3547, 4.9200},
    {-0.5527, -0.2335, 4.8525},
    {0.2320, 0.0801, 4.9200},
    {0.4897, -0.3467, 4.8525},
    {0.4269, 0.2047, 4.9200},
    {0.6000, 0.0000, 4.8525},
    {0.1420, 0.2002, 4.9200},
    {0.6000, 0.0031, 4.8525},
    {-0.4713, 0.0452, 4.9200},
    {-0.5138, 0.3099, 4.8525},
    {-0.0008, -0.1261, 2.6012},
    {-0.1306, -0.2701, 1.8900},
    {-0.0650, 0.1080, 2.6012},
    {-0.0293, 0.2986, 1.8900},
    {-0.1243, 0.0209, 2.6012},
    {-0.2457, 0.1721, 1.8900},
    {0.0542, -0.1138, 2.6012},
    {0.0000, -0.3000, 1.8900},
    {0.1138, 0.0542, 2.6012},
    {0.3000, 0.0000, 1.8900},
    {0.0542, -0.1138, 2.6012},
    {0.0000, -0.3000, 1.8900},
    {-0.0401, -0.1195, 2.6012},
    {-0.2084, -0.2158, 1.8900},
    {0.1188, -0.0422, 2.6012},
    {0.2121, -0.2121, 1.8900},
    {0.0019, -0.1260, 2.6012},
    {-0.1249, -0.2728, 1.8900},
    {0.0542, -0.1138, 2.6012},
    {0.0000, -0.3000, 1.8900},
    {0.0844, 0.0936, 2.6012},
    {0.2772, 0.1148, 1.8900},
    {-0.1144, -0.0530, 2.6012},
    {-0.3000, 0.0031, 1.8900},
    {0.1138, 0.0542, 2.6012},
    {0.3000, 0.0000, 1.8900},
    {0.0542, -0.1138, 2.6012},
    {0.0000, -0.3000, 1.8900},
    {-0.0032, 0.1260, 2.6012},
    {0.1220, 0.2741, 1.8900},
    {-0.0498, -0.1158, 2.6012},
    {-0.2254, -0.1980, 1.8900},
    {0.1198, 0.0393, 2.6012},
    {0.2976, -0.0381, 1.8900},
    {0.0542, -0.1138, 2.6012},
    {0.0000, -0.3000, 1.8900},
    {-0.0565, 0.1127, 2.6012},
    {-0.0063, 0.2999, 1.8900},
    {0.0542, -0.1138, 2.6012},
    {0.0000, -0.3000, 1.8900},
    {0.0542, -0.1138, 2.6012},
    {0.0000, -0.3000, 1.8900},
    {0.0901, 0.0881, 2.6012},
    {0.2838, 0.0972, 1.8900},
    {0.0542, -0.1138, 2.6012},
    {0.0000, -0.3000, 1.8900},
    {0.1138, 0.0542, 2.6012},
    {0.3000, 0.0000, 1.8900},
    {-0.0747, -0.1015, 2.6012},
    {-0.2644, -0.1418, 1.8900},
    {0.1138, 0.0542, 2.6012},
    {0.3000, 0.0000, 1.8900},
    {-0.0008, -0.1261, 2.6012},
    {-0.1306, -0.2701, 1.8900},
    {0.0542, -0.1138, 2.6012},
    {0.0000, -0.3000, 1.8900},
    {0.0032, -0.1260, 2.6012},
    {-0.1220, -0.2741, 1.8900},
    {-0.1138, -0.0542, 2.6012},
    {-0.3000, 0.0000, 1.8900},
    {-0.1188, 0.0422, 2.6012},
    {-0.2121, 0.2121, 1.8900},
    {0.0542, -0.1138, 2.6012},
    {0.0000, -0.3000, 1.8900},
    {-0.0554, 0.1133, 2.6012},
    {-0.0031, 0.3000, 1.8900},
    {0.0724, -0.1032, 2.6012},
    {0.0500, -0.2958, 1.8900},
    {0.0405, -0.1194, 2.6012},
    {-0.0350, -0.2980, 1.8900},
    {-0.1001, -0.0767, 2.6012},
    {-0.2934, -0.0624, 1.8900},
    {0.0569, 0.1125, 2.6012},
    {0.2374, 0.1835, 1.8900},
    {0.0774, 0.0995, 2.6012},
    {0.2680, 0.1348, 1.8900},
    {-0.0542, 0.1138, 2.6012},
    {0.0000, 0.3000, 1.8900},
    {-0.0696, 0.0421, 3.0402},
    {0.0838, -0.3312, 1.9259},
    {-0.0602, -0.0354, 9.8473},
    {0.5075, -0.8616, 10.3854},
    {0.0696, -0.0421, 3.0402},
    {-0.0838, 0.3312, 1.9259},
    {0.2050, -0.2105, 7.4867},
    {0.0000, 0.1017, 8.3798},
    {-0.0220, -0.0662, 9.8473},
    {0.9489, -0.3156, 10.3854},
    {-0.2803, 0.0881, 7.4867},
    {0.0482, -0.0896, 8.3798},
    {-0.0696, 0.0421, 3.0402},
    {0.0838, -0.3312, 1.9259},
    {0.2050, -0.2105, 7.4867},
    {0.0000, 0.1017, 8.3798},
    {-0.0421, -0.0696, 3.0402},
    {0.3312, 0.0838, 1.9259},
    {-0.2422, -0.0399, 4.9200},
    {-0.4243, 0.4243, 4.8525},
    {-0.4466, 0.1571, 4.9200},
    {-0.4243, 0.4243, 4.8525},
    {0.0708, -0.4069, 4.2781},
    {0.6000, 0.0000, 1.9680},
    {0.0000, -0.0698, 9.8473},
    {1.0000, 0.0000, 10.3854},
    {0.0000, 0.0000, 2.0000},
    {0.0000, 0.0000, 2.0000},
    {2.1315, 10.5866, 6.0276},
    {30.2927, 42.7376, 6.0276},
    {39.3006, -4.2177, 6.0276},
    {8.5277, 19.6432, 7.0256},
    {19.6429, 9.7297, 6.0276},
    {-13.5632, -39.7085, 6.0276},
    {-30.9374, 3.5507, 9.3206},
    {-39.4373, -9.5397, 6.0276},
    {-38.9218, -10.3986, 6.0276},
    {16.9570, -24.1380, 6.0276},
    {6.0461, -14.0006, 7.1846},
    {-46.5250, -28.0400, 6.7466},
    {39.1931, 12.5535, 6.0276},
    {4.1059, -23.0003, 6.2136},
    {37.8075, 39.0033, 6.0276},
    {-16.7700, -11.4450, 9.4286},
    {3.4704, -3.8849, 6.0276},
    {10.4507, 1.1713, 7.7766},
    {-22.5140, -12.9243, 6.7566},
    {-33.6169, 21.1870, 6.2126},
    {-24.3221, -20.1710, 6.2466},
    {-18.7050, -10.1478, 6.8216},
    {42.6535, 5.8491, 6.0276},
    {10.9041, 37.1493, 6.0286},
    {18.3877, -38.3826, 6.0276},
    {24.0421, 16.5124, 6.0276},
    {-4.5500, 6.5500, 6.1426},
    {1.5864, -35.1878, 6.0276},
    {6.6832, -5.4583, 12.5786},
    {45.1293, -25.0205, 6.0276},
    {10.1144, -5.7995, 17.7796},
    {38.5428, 25.5295, 6.0276},
    {0.1878, -38.2136, 6.0276},
    {34.1122, 16.1136, 6.0276},
    {3.8851, 13.5227, 6.0536},
    {9.7639, -22.0132, 6.0276},
    {7.6426, 22.4683, 11.5646},
    {37.4831, 17.0321, 6.1556},
    {-1.4400, -43.6676, 6.0276},
    {29.4315, 17.9246, 6.0276},
    {21.6507, -6.2998, 7.3046},
    {35.0122, 44.2136, 6.0276},
    {-4.0298, -39.5735, 6.0276},
    {1.0326, -3.5013, 6.0486},
    {-18.4889, -10.0496, 6.0276},
    {-30.3883, 45.4876, 6.0276},
    {25.1741, 4.9129, 6.2106},
    {27.5555, 13.7773, 6.4456},
    {18.9250, -17.4600, 7.1366},
    {-1.0741, -2.2633, 6.0796},
    {16.8075, 8.6590, 6.2566},
    {48.6337, -29.3533, 6.0276},
    {-0.9498, -9.4292, 6.2066},
    {5.2135, -6.1994, 7.8566},
    {35.2069, -29.3495, 7.2236},
    {4.9922, 4.8238, 6.1766},
    {-3.3106, -46.2020, 6.0276},
    {-32.0579, -38.6976, 6.0276},
    {-16.8815, -13.6937, 10.7956},
    {17.1914, -16.6295, 6.2276},
    {5.6718, -34.8542, 6.0326},
    {19.8821, 25.3432, 6.1426},
    {40.1192, -30.5702, 6.0276},
    {5.5863, -30.4500, 6.0566},
    {-3.0486, -38.2733, 6.0276},
    {34.3632, -13.9618, 6.0276},
    {-11.2645, 18.1157, 6.3026},
    {-1.5490, -8.2571, 6.1596},
    {-24.0776, 11.9290, 7.3126},
    {21.9800, -28.9500, 7.2246},
    {-25.6366, 5.9515, 6.0276},
    {22.0292, -34.9167, 6.0556},
    {-3.7624, 45.6917, 6.0276},
    {-30.8320, 28.4269, 6.0276},
    {16.6813, -38.1269, 6.0276},
    {0.4479, 20.4370, 6.0276},
    {6.4728, -21.5599, 6.0276},
    {-27.2787, 25.1309, 6.0276},
    {-1.4915, -9.7485, 6.0276},
    {-12.2435, -41.5528, 6.0276},
    {30.2041, 4.7983, 6.2796},
    {-5.2515, -1.4152, 6.2796},
    {-2.4523, -26.3944, 6.4066},
    {18.1942, 0.5235, 6.0276},
    {26.4062, 5.6177, 6.0276},
    {-34.7867, 42.4721, 6.0276},
    {26.7646, -8.4174, 6.1046},
    {-18.9023, 34.1231, 12.1376},
    {-9.4302, 0.0081, 6.0276},
    {11.6370, 49.0891, 6.0276},
    {19.0129, -14.7767, 6.0276},
    {31.8550, -16.0250, 6.5456},
    {6.7832, -4.8024, 6.3656},
    {-42.8889, 21.8031, 6.0276},
    {25.7079, 21.6423, 6.0276},
    {32.5120, -26.1269, 6.0276},
    {-13.7543, -1.5884, 7.9286},
    {44.0682, -39.3931, 6.0276},
    {3.7072, 32.5551, 6.2996},
    {-19.5318, 11.5416, 6.0276},
    {-19.1635, 9.9384, 6.0276},
    {0.7308, 7.1552, 14.2376},
    {-32.3085, -33.4485, 6.0276},
    {11.0725, -1.0253, 15.9786},
    {-0.2002, -27.5960, 31.2306},
    {-28.5908, 18.5489, 10.4746},
    {20.1480, -29.6060, 6.2676},
    {-0.9030, 5.1871, 6.9376},
    {46.7368, 43.2878, 6.0276},
    {29.3402, -0.8277, 6.0276},
    {-3.6930, 0.4697, 12.2296},
    {26.2695, -23.4166, 8.0646},
    {0.8573, 5.0451, 6.5986},
    {-31.7499, 33.5349, 6.0276},
    {-22.4480, 5.5600, 6.0276},
    {-33.6618, -3.1602, 6.0646},
    {3.1550, -12.5111, 6.7266},
    {-9.7289, -5.0652, 6.8596},
    {-20.1757, -10.5277, 6.6536},
    {-28.1696, -37.9717, 6.0276},
    {-30.9016, 22.7481, 7.1136},
    {11.5403, -1.6492, 9.5016},
    {9.7865, -11.1148, 14.8376},
    {-24.7989, 31.5203, 6.0276},
    {-9.2153, -20.3861, 7.8826},
    {-30.8200, 13.3750, 8.4976},
    {-6.5850, -23.1450, 8.1406},
    {25.1884, -46.9419, 6.0276},
    {22.1754, 40.5109, 9.5676},
    {-19.3898, 32.5668, 6.0276},
    {-15.7831, 25.0219, 6.0276},
    {26.2845, -19.6761, 6.0276},
    {-15.6494, -7.7709, 6.1406},
    {7.5674, -3.8300, 9.5146},
    {19.6857, -34.5998, 6.0276},
    {49.7683, 16.9910, 6.0276},
    {28.3333, 28.4138, 6.0276},
    {14.9654, -24.6231, 7.2246},
    {9.1229, 0.8408, 6.0276},
    {-2.8265, -16.9793, 6.1516},
    {20.6378, -20.4399, 6.0366},
    {36.1827, 28.8769, 6.0276},
    {-18.7726, -32.4228, 6.7746},
    {24.8440, 32.2533, 6.0276},
    {-23.1469, -23.2450, 7.7136},
    {-34.0013, -46.8392, 6.0276},
    {20.6498, 1.3186, 14.3156},
    {-5.9219, 13.4739, 13.8096},
    {26.9822, 49.5725, 6.0276},
    {-15.2000, -38.1400, 6.3626},
    {4.8045, 2.9341, 6.1186},
    {6.2172, -27.8803, 6.1506},
    {15.0899, 39.8282, 6.0276},
    {-15.3609, -45.3661, 6.0456},
    {14.1314, -43.4414, 6.0276},
    {25.7341, 5.5925, 7.2656},
    {18.4808, 30.9416, 6.0276},
    {1.8988, 2.7881, 6.0276},
    {18.5895, 33.9657, 10.5256},
    {-48.1994, -32.7884, 6.0276},
    {3.7386, -37.8245, 8.2066},
    {46.6796, 49.1610, 6.0276},
    {-8.1472, -15.2833, 7.2016},
    {9.0602, 37.4723, 6.0276},
    {3.2210, -42.8374, 10.7576},
    {-32.9687, 43.1015, 6.0276},
    {4.3255, 15.5262, 6.0276},
    {-33.0776, -3.1490, 6.0276},
    {-12.6977, -12.2082, 6.0276},
    {38.8287, -11.5320, 6.7136},
    {9.2985, -25.2124, 8.5306},
    {6.8907, -48.1410, 6.0276},
    {-32.4176, 46.2108, 6.0276},
    {19.9444, -34.3321, 6.0276},
    {-3.0092, -5.1678, 6.1136},
    {-39.1066, 1.6920, 6.0566},
    {-10.3677, 6.9224, 6.3146},
    {-0.4698, 5.6753, 8.0026},
    {-6.7550, 11.7429, 6.7136},
    {-41.7006, -30.3289, 6.0276},
    {11.0825, -39.1305, 7.0426},
    {-5.0700, 11.0050, 6.9716},
    {12.7951, -31.8497, 6.0276},
    {-42.3954, -5.3233, 6.3166},
    {-0.1916, 17.7888, 6.3776},
    {-16.8370, 46.5534, 6.0276},
    {0.4027, -34.2465, 10.9776},
    {-7.2218, -17.9825, 8.6036},
    {0.7425, -28.6193, 6.0276},
    {8.1878, -1.5136, 6.0276},
    {0.3606, -30.3073, 9.3326},
    {27.3120, 36.1516, 6.0276},
    {-22.6919, -30.1416, 6.0276},
    {-0.0511, -12.0350, 6.0276},
    {-8.1951, 1.0829, 7.2926},
    {45.4181, 25.5523, 6.0276},
    {-11.8648, 38.9282, 6.0276},
    {-14.6164, -8.1881, 8.4346},
    {32.3600, -16.3850, 6.3076},
    {-12.1915, 43.6585, 6.0276},
    {3.6323, 0.1000, 6.0286},
    {-22.0765, 24.4415, 9.1906},
    {31.6750, -11.0050, 7.6696},
    {-3.1125, 29.4172, 6.0276},
    {39.4425, 38.5865, 6.0276},
    {-26.0610, 0.6051, 6.8296},
    {-12.2895, 6.3750, 9.3906},
    {-18.5722, 33.4202, 6.0276},
    {-23.4701, 26.6533, 8.5846},
    {-21.7822, -26.3581, 6.0276},
    {-17.1101, 45.4433, 6.0276},
    {1.7726, 16.6132, 8.6606},
    {21.9299, -8.6116, 6.2776},
    {48.5936, 14.5144, 6.1396},
    {-12.5433, 7.8357, 18.1306},
    {-17.6660, -12.8085, 26.8056},
    {19.1893, 39.5892, 6.0276},
    {-3.0375, -32.3386, 6.6856},
    {-36.5314, 15.5513, 6.0276},
    {-40.6734, 6.2582, 6.0956},
    {5.2452, -7.3969, 6.3246},
    {-12.6619, -4.5363, 6.4266},
    {21.7050, -34.3117, 6.0276},
    {28.8239, 19.9387, 8.4886},
    {-6.0042, -8.1683, 6.0276},
    {-38.0836, -24.5299, 6.0276},
    {12.0003, 0.5803, 6.1226},
    {3.3739, -20.0611, 6.2366},
    {-17.9315, 37.1397, 6.0276},
    {14.5570, -49.8024, 6.0276},
    {-17.4549, -7.0721, 6.1806},
    {19.8742, -27.5004, 6.4076},
    {18.2556, 0.3791, 6.2836},
    {-28.6050, -40.0150, 10.1576},
    {21.3582, -46.1431, 6.0276},
    {6.2608, -24.4391, 6.0276},
    {1.6273, 19.8495, 6.0276},
    {-49.5009, 1.6398, 6.0276},
    {-9.8422, -22.1387, 6.2646},
    {-0.8571, 42.4886, 8.3196},
    {-39.7879, 2.3709, 6.0276},
    {-47.1640, -5.4297, 6.0276},
    {17.3352, 7.7900, 6.0276},
    {0.5455, 31.0227, 6.4136},
    {-47.0532, 32.2307, 6.0276},
    {-8.2600, -18.5300, 6.8896},
    {8.2395, 8.8473, 15.4436},
    {-20.7647, -6.4116, 10.8196},
    {36.2776, -19.7585, 13.6846},
    {-5.1684, -30.6427, 6.0316},
    {-1.9275, 3.9418, 6.5436},
    {1.4908, -7.1062, 26.4046},
    {-39.9350, -26.3800, 6.0276},
    {-0.0149, 42.3389, 6.0276},
    {13.0114, 1.4815, 7.6466},
    {-9.8726, -48.6778, 6.0276},
    {2.0725, 2.6854, 7.2056},
    {11.7694, 35.0627, 6.1346},
    {2.3011, -21.4631, 6.0276},
    {-5.2857, 26.5350, 6.1296},
    {-12.5604, 34.4072, 6.0276},
    {-4.9226, 3.3181, 11.8726},
    {47.2835, 20.7716, 6.0276},
    {1.1805, 8.4619, 7.1466},
    {-46.1515, -37.1883, 6.0276},
    {-21.7850, -29.3640, 4.8186},
    {45.6140, -6.1700, 1.7386},
    {6.4850, 23.8390, 19.0186},
    {21.4570, -8.1700, 7.8086},
    {-2.6050, 1.8000, 30.5886},
    {16.6859, 4.1530, 20.7486},
    {16.3180, -21.9509, 1.7386},
    {-27.9690, 15.6300, 1.7486},
    {2.4500, -23.7490, 19.1686},
    {-25.9791, -9.8710, 19.3286},
    {-36.6160, -21.3900, 1.7386},
    {19.8183, 42.3682, 18.6967},
    {6.9169, 5.3511, 42.4062},
    {20.6957, 8.7577, 40.2296},
    {-15.8340, 2.0130, 38.7353},
    {5.0369, 1.8842, 41.3291},
    {43.2415, -37.2411, 20.3628},
    {6.4688, -10.6647, 38.0187},
    {9.5493, 17.4313, 40.7256},
    {35.1312, 23.4290, 23.2424},
    {17.0428, 35.4712, 41.2102},
    {-35.9104, -42.8275, 21.2434},
    {-47.4733, 49.4395, 16.9370},
    {-3.4012, -11.7604, 38.1363},
    {-39.5462, 33.9341, 15.9456},
    {-23.4573, -0.4037, 40.3229},
    {-28.7344, -19.4030, 39.6158},
    {-3.3921, -3.0600, 23.1420},
    {-20.6907, -18.0921, 38.4718},
    {41.1466, 19.5179, 24.3895},
    {37.2434, -43.1616, 21.4702},
    {0.5901, 23.0876, 27.5105},
    {4.1601, -16.2486, 28.0024},
    {15.7206, 38.7000, 38.7781},
    {-0.1831, -22.0185, 41.9631},
    {-28.2639, 0.9498, 42.8230},
    {-20.6195, -8.7193, 33.2904},
    {-4.7582, -42.5593, 24.9768},
    {-13.6493, 49.7887, 19.4567},
    {3.6257, -4.8015, 42.2107},
    {36.9273, -5.2882, 26.8968},
    {23.9794, 45.3723, 26.9343},
    {-4.4574, -23.9519, 41.8728},
    {-43.1988, 28.0521, 16.8015},
    {0.8749, 17.8103, 36.6431},
    {13.0009, 0.3687, 21.3873},
    {3.1931, -10.9101, 21.6381},
    {-42.2043, 0.1477, 18.9471},
    {49.3488, -4.9130, 16.7218},
    {45.2336, -6.3252, 15.9826},
    {24.4549, 1.7340, 16.8657},
    {2.0922, -32.5707, 15.4782},
    {-30.8994, -2.0299, 15.8712},
    {8.4008, -38.6855, 16.9870},
    {-27.2929, 13.2255, 11.4371},
    {3.4186, 0.9462, 17.6354},
    {-28.2448, -9.4379, 14.8442},
    {6.4091, 4.6769, 16.1642},
    {-20.4276, -25.2727, 14.9432},
    {3.4650, -31.0096, 17.7528},
    {47.0344, 31.0937, 2.1394},
    {48.8024, 5.4911, 3.7735},
    {38.1527, -19.2056, 3.9052},
    {-0.5430, -2.1839, 14.1020},
    {-16.3436, -8.3455, 16.7920},
    {0.5509, -11.4829, 17.1188},
    {-1.2620, -7.6504, 23.6898},
    {-26.1135, -21.5945, 3.6653},
    {-43.1934, -12.8513, 2.0675},
    {-15.6662, 32.8508, 16.2132},
    {-12.5399, 21.8927, 17.4195},
    {-43.6228, -25.7359, 16.2159},
    {96.4732, 24.5024, 4.5477},
    {66.7257, -80.2931, 17.6897},
    {-65.6620, 15.1683, 94.3744},
    {0.0007, -0.0037, 112.7619},
    {0.0055, 0.0074, 9.7132},
    {-0.0060, -0.0081, 3.0214},
    {-0.0055, -0.0068, 9.6860},
    {0.0060, 0.0074, 2.9919},
    {-0.0159, -0.0177, 10.1523},
    {0.0174, 0.0193, 3.8377},
    {-0.8284, -0.6251, 10.6374},
    {0.0273, 0.0270, 4.4758},
    {-0.8103, -0.6589, 10.7362},
    {0.0302, 0.0277, 4.6038},
    {-0.8313, -0.6120, 10.2559},
    {0.0211, 0.0186, 3.9463},
    {-0.0094, -0.0081, 9.7569},
    {0.0102, 0.0089, 3.1982},
    {0.0028, 0.0024, 9.1501},
    {-0.0031, -0.0027, 2.7141},
    {0.0000, 0.0000, 21.5000},
    {0.0000, 0.0000, 21.5000},
    {24.8062, 3.0750, 24.8014},
    {45.4026, -2.2915, 29.6059},
    {18.2891, -6.8960, 7.2165},
    {1.5752, 36.3950, 29.0168},
    {-21.6829, -28.9535, 21.3048},
    {-40.1975, 9.3508, 40.9605},
    {-14.4329, -2.6764, 28.3736},
    {-13.9212, -28.8545, 18.7781},
    {-8.7005, 3.1274, 61.8685},
    {17.2563, -16.4562, 19.8071},
    {17.1970, -40.6910, 3.4632},
    {-46.6864, -4.0008, 22.5565},
    {1.5147, 25.4812, 27.7656},
    {-0.1208, -26.3284, 36.5124},
    {46.7984, -18.7814, 2.2973},
    {24.1762, -20.2313, 26.8160},
    {-11.0452, 22.4091, 32.7283},
    {34.8742, -24.6788, 26.8851},
    {42.4520, 12.4229, 3.0590},
    {42.2032, -3.2955, 32.6767},
    {3.2954, 40.3237, 3.1808},
    {-22.6819, -34.7327, 14.8832},
    {17.7674, 21.7964, 15.2751},
    {-34.9301, 34.0843, 8.7997},
    {46.4796, -48.4994, 19.3615},
    {-9.7611, 8.6645, 29.9652},
    {40.7273, -1.0784, 3.5154},
    {-0.8398, -6.3060, 32.4209},
    {-18.5225, -24.0925, 23.2385},
    {16.3642, 6.0139, 15.4001},
    {29.3230, 21.9092, 26.0302},
    {-24.6734, -18.1206, 3.4241},
    {13.0858, 1.3486, 35.7651},
    {34.2959, -24.1884, 31.9504},
    {-5.7238, -8.6676, 17.1718},
    {17.4800, 36.4384, 31.7428},
    {-20.6333, -38.6217, 14.5010},
    {0.1295, 17.9899, 40.1624},
    {-0.3953, 19.1474, 28.8887},
    {35.9318, 8.0600, 20.9045},
    {23.3895, -14.4461, 16.8099},
    {30.1768, 29.2102, 2.4578},
    {1.8530, -13.2718, 13.1840},
    {2.8581, 38.3368, 3.6232},
    {-2.2074, -15.7574, 33.4106},
    {32.1200, 10.8470, 31.4366},
    {38.2993, -28.6259, 13.0186},
    {12.6704, -31.3679, 26.6342},
    {30.8443, -12.2134, 29.5373},
    {-20.7503, 22.4442, 6.5275},
    {-47.3456, 13.0482, 3.6464},
    {-13.5840, 10.0556, 38.6499},
    {-46.8867, -37.8984, 2.1063},
    {31.7785, 31.4944, 17.7843},
    {27.6236, 22.8464, 29.0710},
    {-16.5666, -30.0301, 3.4510},
    {-31.9856, 48.9150, 14.2911},
    {12.5831, -4.2723, 47.1598},
    {33.3816, -39.8852, 40.5801},
    {-35.6582, 20.8903, 28.4754},
    {-41.6521, -40.8008, 2.4271},
    {0.7561, -26.6455, 28.8442},
    {22.0667, 39.5855, 17.6918},
    {40.0778, -5.8721, 28.0330},
    {-21.7996, 26.9070, 26.7840},
    {-0.5704, 2.9090, 30.2389},
    {11.3308, -14.1463, 38.6301},
    {0.6517, 34.6125, 20.3899},
    {47.6456, -5.6760, 1.9375},
    {-5.0373, 35.8237, 33.8978},
    {-40.1313, -28.6894, 2.7721},
    {-7.3618, 25.4951, 32.8552},
    {9.9256, 14.7832, 3.3032},
    {-27.8772, -6.6759, 46.5700},
    {-23.1652, 9.1564, 24.8442},
    {2.0442, 39.8690, 16.4074},
    {-27.2212, -14.1194, 1.8264},
    {9.0634, 42.7417, 3.9722},
    {-17.9612, -7.6417, 16.1522},
    {19.8274, -16.2144, 29.5426},
    {-32.3993, 33.7175, 11.6339},
    {1.4447, 4.5623, 36.0461},
    {34.0787, -0.9296, 45.8129},
    {-32.4506, 3.3928, 3.5417},
    {28.9580, -25.0091, 27.1933},
    {2.7403, 6.0702, 23.1744},
    {6.8629, 9.0303, 21.7889},
    {-17.8787, -18.8988, 29.1294},
    {39.5376, 26.6069, 14.0676},
    {-22.4046, -7.0319, 52.9920},
    {-21.5644, 42.2050, 31.5062},
    {-48.5257, 9.2982, 12.6730},
    {38.3831, 17.7801, 34.0404},
    {-23.9485, 5.0059, 33.5798},
    {21.8960, -36.0590, 16.1409},
    {-3.9075, 29.5122, 28.2221},
    {-35.7900, 6.8147, 16.2972},
    {42.1503, 34.8460, 28.0103},
    {12.0947, -8.2539, 29.3641},
    {-8.7429, -40.7043, 2.3117},
    {14.9912, 36.2114, 33.0598},
    {-1.2232, -4.2958, 17.1006},
    {21.3924, 11.4601, 39.8998},
    {-47.1138, -20.3885, 1.9053},
    {25.0329, 16.7452, 33.0664},
    {45.1341, 26.8168, 15.7080},
    {0.6517, -13.7372, 24.2546},
    {-22.8833, -36.9319, 13.3390},
    {-16.6294, 44.5609, 7.7059},
    {39.6837, -28.9764, 1.9029},
    {-31.9440, -13.0551, 11.9711},
    {7.6114, 46.5034, 16.2328},
    {45.1088, 39.8651, 2.2918},
    {43.7013, 9.9823, 11.3721},
    {19.0680, 25.2542, 25.0758},
    {-3.8035, -16.0647, 31.9966},
    {9.6526, -8.5101, 39.3347},
    {30.8431, -21.4783, 17.4442},
    {-14.8620, 8.4286, 14.7300},
    {-13.3507, -19.6403, 29.0495},
    {-23.7907, 1.7685, 32.2901},
    {-26.1134, 17.3716, 3.1874},
    {2.2760, 7.0814, 29.3139},
    {16.7677, -0.2273, 28.7532},
    {-6.9691, -15.5755, 23.1371},
    {40.8142, -21.8593, 18.0747},
    {-16.8115, 5.0068, 13.5958},
    {-8.7221, -5.6953, 31.7032},
    {35.7738, -15.4628, 31.9515},
    {21.6380, 28.7302, 31.6586},
    {-45.4435, -25.6728, 3.1214},
    {-36.1201, -39.5816, 21.3304},
    {45.4673, 16.0536, 17.0708},
    {-5.2335, 13.1693, 29.5427},
    {45.3335, 49.6289, 1.8868},
    {16.5364, 34.4998, 13.9982},
    {-1.6291, -40.5646, 21.1816},
    {-19.2887, 51.0863, 36.1690},
    {1.0405, 4.6784, 46.1101},
    {-13.5524, -15.8708, 50.1795},
    {35.2235, 27.4068, 42.6469},
    {5.9806, 5.7954, 42.2335},
    {-21.2044, -50.3980, 25.6995},
    {0.4024, 23.3665, 36.4855},
    {37.2593, 49.2163, 2.4271},
    {-42.0418, 31.3491, 3.2644},
    {3.0072, -39.0540, 23.6882},
    {43.5937, -7.9644, 13.3329},
    {-2.3210, 5.3869, 29.6112},
    {2.6075, 47.0653, 25.9134},
    {-28.9637, -48.3010, 1.9198},
    {21.0191, 1.6315, 25.3720},
    {3.4970, 4.0467, 35.2957},
    {-8.1694, -0.1669, 31.3097},
    {3.9112, -1.8326, 42.1175},
    {-34.2827, -19.7382, 51.1714},
    {12.9794, -18.7315, 29.1270},
    {-4.7998, 35.4919, 22.0093},
    {34.5338, -30.8767, 12.5471},
    {28.1081, -21.0074, 19.2583},
    {-34.3594, 26.1492, 2.2858},
    {40.2817, 12.9571, 11.9802},
    {37.6559, 27.4648, 29.0862},
    {-4.9811, 18.8855, 4.3328},
    {-7.0380, -9.8872, 38.4445},
    {-6.3113, -4.8230, 34.2245},
    {-7.5612, 2.0479, 28.2076},
    {22.7342, -35.5203, 30.6588},
    {-43.4067, -25.6333, 10.1211},
    {13.2167, -5.7277, 29.5839},
    {-39.6075, 42.9640, 2.4830},
    {4.2781, -6.7926, 28.9809},
    {11.6987, 34.9269, 45.3667},
    {20.1845, 2.8885, 25.7882},
    {0.9123, -28.3677, 63.2841},
    {-7.7156, 2.4478, 36.7669},
    {17.2005, -1.1294, 40.2328},
    {7.5317, -16.6236, 7.7438},
    {-42.1342, 18.1135, 3.2188},
    {-39.0303, 17.5244, 4.2514},
    {-39.1974, 39.8259, 28.4066},
    {6.4412, -5.3651, 50.7156},
    {6.2717, 1.0311, 22.2465},
    {-6.9375, 7.3524, 35.6385},
    {-2.6608, 0.7834, 65.3102},
    {9.1950, 33.1693, 15.6806},
    {-6.2221, -10.1731, 41.1465},
    {-11.7460, -13.3859, 3.6057},
    {12.4964, 19.8100, 55.5359},
    {10.3297, -3.7573, 16.4170},
    {-4.0872, -12.5387, 16.5895},
    {-14.6565, -6.0998, 25.9240},
    {-37.2197, -37.0259, 24.3392},
    {-3.1639, 1.0805, 36.2371},
    {-28.0168, 3.5136, 28.8672},
    {10.9537, 30.6279, 2.2989},
    {-40.5106, 30.2275, 33.4568},
    {15.8322, -23.6401, 27.9468},
    {0.3368, -0.9987, 59.3837},
    {44.8991, -29.0466, 21.4588},
    {4.4789, 8.6106, 27.2557},
    {-15.9292, -41.5920, 19.8611},
    {30.4256, 23.1458, 11.7341},
    {47.8756, -42.5872, 15.3144},
    {7.1164, 2.8665, 2.7929},
    {-20.6907, 12.7157, 32.6404},
    {-15.2980, -37.7249, 26.1470},
    {-1.3236, 18.3641, 98.0148},
    {17.1175, -15.0044, 28.2956},
    {-41.4909, 5.6304, 26.4814},
    {-24.3653, -27.5135, 2.8776},
    {39.6785, 48.7244, 2.9906},
    {-40.9152, 25.5556, 2.9906},
    {-29.6980, 27.1645, 21.2540},
    {5.6074, 30.0954, 22.6684},
    {2.9067, 11.4202, 28.7283},
    {42.5176, 39.0881, 13.0973},
    {46.5982, 41.9387, 31.0483},
    {41.7511, -46.5903, 7.5671},
    {-12.4810, 13.1473, 82.0735},
    {41.4329, -23.7783, 13.9982},
    {17.9189, -22.0554, 25.1627},
    {-20.6001, 12.1981, 15.9931},
    {40.3981, -15.6665, 20.9480},
    {2.7957, -27.1602, 43.3326},
    {13.5884, 0.5466, 25.5688},
    {-35.6034, -13.9934, 19.2019},
    {-26.6355, 24.7069, 30.1880},
    {-34.0967, 17.0155, 25.2350},
    {31.6004, 20.9370, 16.3771},
    {29.5516, 24.7540, 24.6609},
    {9.5479, 19.8747, 25.7733},
    {25.8494, 24.2993, 57.1196},
    {1.4648, -6.1001, 65.7736},
    {13.8925, 0.9238, 131.8415},
    {6.3291, 0.8419, 71.6721},
    {-10.1706, 34.6123, 21.4747},
    {12.2022, -14.7178, 46.2757},
    {4.5048, 24.1445, 52.1572},
    {7.0454, -17.3669, 40.9790},
    {47.0545, 0.5764, 12.2446},
    {17.6772, 19.7387, 28.7132},
    {38.7153, -42.6393, 21.4071},
    {-4.0010, -7.2788, 31.7908},
    {-1.7764, -14.3460, 54.2030},
    {-5.8062, 20.0531, 55.5625},
    {-7.6583, -20.3170, 43.4804},
    {9.1196, -20.0976, 27.3381},
    {49.5108, 6.6725, 1.9980},
    {47.8291, 31.3486, 20.8055},
    {-9.0606, 6.4611, 49.5700},
    {28.7391, 1.3284, 33.0402},
    {-4.9689, 4.1412, 55.5861},
    {-0.4760, 1.9996, 40.2065},
    {-1.9300, -17.2350, 16.3500},
    {34.9284, 5.3394, 2.3243},
    {10.3068, -1.7209, 65.2883},
    {32.6460, 32.4120, 36.4932},
    {-14.4918, -4.8328, 30.4054},
    {0.8064, 4.5605, 17.3745},
    {16.2963, 2.1986, 14.8990},
    {-29.4645, -10.6439, 34.1479},
    {-9.3426, 2.9223, 28.6100},
    {5.7442, 7.9900, 26.7120},
    {-17.0957, -34.7464, 29.1412},
    {-18.6458, 7.7931, 16.0491},
    {-37.8124, -17.6244, 27.6542},
    {-21.5948, -39.2894, 16.1803},
    {-2.8185, 24.3578, 4.2689},
    {6.8928, -5.7182, 27.2844},
    {19.0040, -7.6788, 14.8943},
    {-12.0745, -32.8518, 14.7110},
    {14.5591, 15.0980, 2.9896},
    {5.5879, 9.1104, 31.8567},
    {-15.2284, 3.3414, 74.7958},
    {14.8931, 30.0692, 5.8688},
    {3.8899, -46.8716, 16.5607},
    {-32.0751, 42.0379, 12.2839},
    {46.4287, -19.3658, 15.1701},
    {0.0071, 0.0202, 9.8363},
    {-0.0077, -0.0221, 3.6512},
    {0.0071, 0.0202, 9.8782},
    {-0.0077, -0.0221, 3.6512},
    {0.0071, 0.0202, 9.9201},
    {-0.0077, -0.0221, 3.6512},
    {0.0071, 0.0202, 9.9621},
    {-0.0077, -0.0221, 3.6512},
    {0.0000, 0.0000, 21.5000},
    {-19.9757, 29.8185, 5.6590},
    {-14.0377, 0.0708, 14.4182},
    {11.9898, -8.1053, 24.4835},
    {30.3267, 3.6219, 4.9851},
    {32.4332, -39.1682, 2.5923},
    {-3.2549, 27.3900, 5.5376},
    {4.5221, 2.2450, 36.7652},
    {2.4409, 1.8618, 32.7449},
    {-1.4888, 0.6496, 34.6482},
    {2.2793, -17.5298, 11.5101},
    {-14.4845, 27.6000, 4.1079},
    {-11.3602, -1.9192, 36.3848},
    {-5.4820, -0.8107, 36.1391},
    {0.0965, -4.0133, 40.5241},
    {-7.4338, -19.5871, 7.4681},
    {2.1994, 26.3904, 33.4270},
    {-1.4835, -2.7078, 35.5425},
    {-5.4712, -2.2718, 26.8230},
    {-7.9353, -0.1223, 30.9801},
    {-41.6168, -27.1586, 2.5941},
    {4.2925, 28.2692, 32.3488},
    {-1.3024, -1.2343, 37.4803},
    {0.7784, -1.4099, 36.3146},
    {-16.9233, -24.8027, 4.2651},
    {-43.8428, 33.0962, 3.0576},
    {-17.6133, 1.4041, 4.0182},
    {-21.5677, -10.2122, 4.9326},
    {-34.4314, -30.0415, 3.3486},
    {66.3364, -50.8089, 15.7605},
    {21.0286, 7.9900, 29.1186},
    {0.0000, -0.3333, 6.4839},
    {0.0000, 1.4560, 9.3987},
    {0.0000, 0.0000, 9.5449},
    {0.0000, 0.0000, 8.3650},
    {1.7909, 0.0000, 6.0405},
    {-2.2003, 0.0000, 5.6362},
    {-0.0000, -0.0000, 2.8683},
    {2.9149, -4.2816, 6.8593},
    {-3.7439, 6.1379, 23.5392},
    {0.0000, 0.0000, 2.4185},
    {-0.2890, 0.0000, 5.8466},
    {-0.0821, 0.0000, 5.8784},
    {0.3047, 0.0000, 5.8891},
    {0.0192, -0.8000, 4.2387},
    {-49.6964, 14.7389, 12.1935},
    {3.3336, -0.6137, 33.7877},
    {-0.1076, 0.3466, 9.9000},
    {-0.0463, 0.3658, 13.0500},
    {-1.1533, 1.8664, 13.0132},
    {0.0125, 6.0000, 6.0000},
    {3.0000, 6.6000, 9.9000},
    {-2.6200, 11.3575, 5.2000},
    {3.0059, 6.6059, 9.9000},
    {19.1016, 4.0276, 12.1935},
    {-4.2624, -6.9639, 25.8228},
    {-2.6511, 10.1179, 26.3806},
    {2.9069, 3.9640, 15.1000},
    {2.9050, 3.9241, 15.4500},
    {4.1062, 6.0833, 15.4000},
    {-1.9875, 6.0000, 5.9000},
    {2.0000, 8.0000, 9.9000},
    {-1.5600, 12.1450, 4.7500},
    {2.0000, 8.0000, 9.9000},
    {0.0000, 0.0000, 12.2039},
    {-0.0000, -0.0000, 9.8801},
    {-0.0752, 0.1011, 2.6012},
    {-0.0583, 0.2943, 1.8900},
    {-0.0752, 0.1011, 2.6012},
    {-0.0583, 0.2943, 1.8900},
    {-0.1016, -0.2234, 4.9200},
    {-0.5886, -0.1165, 4.8525},
    {-0.3790, -0.2838, 4.9200},
    {-0.5886, -0.1165, 4.8525},
    {-0.3790, -0.2838, 4.9200},
    {-0.5886, -0.1165, 4.8525},
    {-0.1016, -0.2234, 4.9200},
    {-0.5886, -0.1165, 4.8525},
    {-0.0752, 0.1011, 2.6012},
    {-0.0583, 0.2943, 1.8900},
    {-0.0752, 0.1011, 2.6012},
    {-0.0583, 0.2943, 1.8900},
    {-0.2195, 0.1401, 2.9969},
    {0.0000, 0.0000, 1.5257},
    {0.0225, 0.0661, 9.8473},
    {-0.9466, 0.3223, 10.3854},
    {0.0765, -0.0278, 3.0402},
    {-0.1465, 0.3086, 1.9259},
    {0.2420, -0.1666, 7.4867},
    {-0.0198, 0.0998, 8.3798},
    {-0.0641, -0.4080, 4.2781},
    {0.5680, -0.1934, 1.9680},
    {0.2420, -0.1666, 7.4867},
    {-0.0198, 0.0998, 8.3798},
    {0.0000, 0.0000, 7.2752},
    {0.7303, 0.1493, 4.7107}
};
new const EditorSetaGeometriaIC[EDITOR_MAPA_TOTAL] = {
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 1, 1, 1, 1, 0, 0, 0,
    0, 0, 0, 0, 1, 1, 1, 1, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 1, 1, 0, 1, 1,
    1, 1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 1, 0, 1, 1, 1, 1, 0, 0, 0, 0, 0,
    0, 0, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 1, 1, 0, 0, 1, 1, 0, 1, 1, 1, 1, 1, 1,
    0, 0, 0, 1, 1, 1, 1, 1, 0, 0, 1, 1, 1, 1, 0, 0, 0, 0, 1, 1, 1, 0, 0, 0, 1,
    1, 1, 1, 0, 0, 0, 1, 1, 0, 0, 0, 0, 1, 1, 0, 1, 0, 0, 1, 0, 1, 1, 0, 0, 0,
    1, 1, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 1, 1, 1,
    0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0,
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
    1, 1, 1, 1, 1, 1, 1, 1
};
new EditorSetaObjIC[MAX_PLAYERS];
new PlayerText3D:EditorSetaLabelIC[MAX_PLAYERS];
new bool:EditorSetaTemObjIC[MAX_PLAYERS], bool:EditorSetaTemLabelIC[MAX_PLAYERS];
new EditorSetaTimerIC[MAX_PLAYERS];
forward EditorSetaExpirarIC(playerid);
stock EditorSetaLimparIC(playerid)
{
    if(EditorSetaTimerIC[playerid]) {KillTimer(EditorSetaTimerIC[playerid]);EditorSetaTimerIC[playerid]=0;}
    if(EditorSetaTemObjIC[playerid]) {DestroyPlayerObject(playerid,EditorSetaObjIC[playerid]);EditorSetaTemObjIC[playerid]=false;}
    if(EditorSetaTemLabelIC[playerid]) {DeletePlayer3DTextLabel(playerid,EditorSetaLabelIC[playerid]);EditorSetaTemLabelIC[playerid]=false;}
    return 1;
}
public EditorSetaExpirarIC(playerid) {EditorSetaTimerIC[playerid]=0;return EditorSetaLimparIC(playerid);}
stock EditorSetaCriarIC(playerid,indice)
{
    if(!EditorMapaPodeUsarIC(playerid) || indice<0 || indice>=EDITOR_MAPA_TOTAL || EditorMapaIntIC[indice]!=0) return 0;
    EditorSetaLimparIC(playerid);
    new Float:x=EditorMapaPosIC[indice][0]+EditorSetaOffsetIC[indice][0];
    new Float:y=EditorMapaPosIC[indice][1]+EditorSetaOffsetIC[indice][1];
    new Float:z=EditorMapaPosIC[indice][2]+EditorSetaOffsetIC[indice][2];
    new id=CreatePlayerObject(playerid,1318,x,y,z,0.0,0.0,0.0,300.0);
    if(id!=INVALID_OBJECT_ID) {EditorSetaObjIC[playerid]=id;EditorSetaTemObjIC[playerid]=true;}
    new texto[120];
    if(EditorSetaGeometriaIC[indice]) format(texto,sizeof(texto),"{FFD268}OBJETO #%d\n{FFFFFF}Modelo %d",indice,EditorMapaModelIC[indice]);
    else format(texto,sizeof(texto),"{FFD268}OBJETO #%d\n{FFFFFF}Modelo %d\n{CCCCCC}Local aproximado",indice,EditorMapaModelIC[indice]);
    new PlayerText3D:label=CreatePlayer3DTextLabel(playerid,texto,0xFFFFFFFF,x,y,z+1.3,300.0,INVALID_PLAYER_ID,INVALID_VEHICLE_ID,0);
    if(label!=PlayerText3D:0xFFFF) {EditorSetaLabelIC[playerid]=label;EditorSetaTemLabelIC[playerid]=true;}
    if(EditorSetaTemObjIC[playerid] || EditorSetaTemLabelIC[playerid]) {
        EditorSetaTimerIC[playerid]=SetTimerEx("EditorSetaExpirarIC",120000,false,"i",playerid);
        SCM(playerid,-1,"[EDITOR] Seta e ID apontam o objeto aproximadamente por 2 minutos. /semseta para limpar.");
        return 1;
    }
    return SCM(playerid,-1,"[EDITOR] Nao foi possivel criar a seta; limite de marcadores do cliente.");
}
CMD:semseta(playerid,params[])
{
    #pragma unused params
    if(!EditorMapaPodeUsarIC(playerid)) return SCM(playerid,-1,"[EDITOR] Apenas administradores logados.");
    EditorSetaLimparIC(playerid);return SCM(playerid,-1,"[EDITOR] Seta removida.");
}

#define D_EDITOR_MAPA_IC (9493)
CMD:editarmapa(playerid, params[])
{
    #pragma unused params
    if(!EditorMapaPodeUsarIC(playerid)) return SCM(playerid, -1, "[EDITOR] Apenas administradores logados.");
    return EditorMapaAbrirIC(playerid);
}

// O HUD envia apenas este comando; nunca concede nem cria armas.
CMD:proximaarma(playerid, params[])
{
    if(!VerificarLogin[playerid] || GetPlayerState(playerid) != PLAYER_STATE_ONFOOT) return 1;
    new agora = GetTickCount();
    if(ArmaTrocaUltimoIC[playerid] && (agora - ArmaTrocaUltimoIC[playerid]) >= 0 && (agora - ArmaTrocaUltimoIC[playerid]) < 300) return 1;
    ArmaTrocaUltimoIC[playerid] = agora;
    new atual=GetPlayerWeapon(playerid), atualSlot=0, arma, municao;
    for(new i=1;i<13;i++) {
        GetPlayerWeaponData(playerid,i,arma,municao);
        if(arma == atual && atual != 0) {atualSlot=i;break;}
    }
    for(new passo=1;passo<=13;passo++) {
        new slot=(atualSlot+passo)%13;
        if(slot == 0) {SetPlayerArmedWeapon(playerid,0);return 1;}
        GetPlayerWeaponData(playerid,slot,arma,municao);
        if(arma > 0 && municao > 0) {SetPlayerArmedWeapon(playerid,arma);return 1;}
    }
    return 1;
}

// Migracao PARCIAL de objetos estaticos inequivocos; nao cobre todas arvores/mapas.
// Execucao unica e reversivel na mesma lixeira do editor existente.
new const ObjetosParciaisIC[] = {
    3004, 3005, 3006, 3020, 3090, 3091, 3092, 3103, 3104, 3105, 3106, 3107, 3108, 3109, 3110, 3111, 3112, 3113, 3114, 3115,
    3116, 3117, 3118, 3119, 3120, 3121, 3122, 3123, 3124, 3125, 3126, 3127, 3128, 3129, 3130, 3131, 3132, 3133, 3134, 3135,
    3136, 3137, 3138, 3139, 3140, 3141, 3176, 3177, 3178, 3179, 3180, 3181, 3182, 3183, 3184, 3185, 3186, 3187, 3188, 3189,
    3190, 3191, 3197, 3198, 3199, 3200, 3201, 3202, 3203, 3245, 5964, 5973, 5974, 5979, 5980, 5981, 5982, 5983, 5984, 5985,
    5986, 5987, 5988, 5989, 5990, 5991, 5992, 5993, 5994, 5995, 5996, 5997, 5998, 5999, 6000, 6001, 6002, 6003, 6004, 6005,
    6006, 6007, 6008, 6009, 6010, 6011, 6012, 6013, 6032, 6033, 6037, 6038, 6044, 6045, 6046, 6047, 6048, 6050, 6053, 6054,
    6056, 6057, 6058, 6174, 6175, 6176, 6177, 6178, 6179, 6180, 6181, 6182, 6183, 6184, 6185, 6186, 6187, 6192, 6193, 6194,
    6195, 6394, 6395, 6398, 6399, 6402, 6403, 6406, 6407, 6408, 6409, 6410, 6411, 6412, 6413, 7150, 7151, 7154, 7155
};
stock ObjetosParciaisAplicarIC()
{
    if(!EditorMapaDBOk) return 0;
    // O editor antigo pode remover a mesma instancia; bloquear migracao se houver
    // dados antigos, inclusive arquivo existente mas ainda nao carregado.
    if(MapaOffTotal>0 || fexist("mapa_off.txt") || fexist("scriptfiles/mapa_off.txt")) {
        print("[MAPA] Lote parcial NAO aplicado: ha arquivo de remocao anterior. Nao remova o arquivo; peca revisao."); return 0;
    }
    if(!EditorMapaExecutarSQLIC("CREATE TABLE IF NOT EXISTS imperio_migracoes (nome TEXT PRIMARY KEY)")) return 0;
    new DBResult:r=db_query(EditorMapaDB,"SELECT nome FROM imperio_migracoes WHERE nome='parcial_arvores_areas_1'");
    if(!r) return 0;
    new ja=db_num_rows(r);db_free_result(r);if(ja) return 1;
    new total=0;
    for(new i=0;i<sizeof(ObjetosParciaisIC);i++) if(!EditorMapaRemovidoIC[ObjetosParciaisIC[i]]) total++;
    if(EditorMapaQtdOffIC+total>EDITOR_MAPA_LIMITE_OFF) {
        print("[MAPA] Lote parcial NAO aplicado: limite do editor excedido. Banco original preservado.");return 0;
    }
    if(!EditorMapaExecutarSQLIC("BEGIN IMMEDIATE TRANSACTION"))return 0;
    new sql[120];
    for(new i=0;i<sizeof(ObjetosParciaisIC);i++) {
        new idx=ObjetosParciaisIC[i];if(EditorMapaRemovidoIC[idx])continue;
        format(sql,sizeof(sql),"INSERT INTO removidos (idx) VALUES (%d)",idx);
        if(!EditorMapaExecutarSQLIC(sql)) {EditorMapaExecutarSQLIC("ROLLBACK");print("[MAPA] Lote cancelado: banco inalterado.");return 0;}
    }
    if(!EditorMapaExecutarSQLIC("INSERT INTO imperio_migracoes (nome) VALUES ('parcial_arvores_areas_1')") || !EditorMapaExecutarSQLIC("COMMIT")) {
        EditorMapaExecutarSQLIC("ROLLBACK");print("[MAPA] Lote cancelado: banco inalterado.");return 0;
    }
    for(new i=0;i<sizeof(ObjetosParciaisIC);i++) {
        new idx=ObjetosParciaisIC[i];if(!EditorMapaRemovidoIC[idx]) {EditorMapaRemovidoIC[idx]=true;EditorMapaQtdOffIC++;}
    }
    printf("[MAPA] Lote PARCIAL de %d instancias registrado, preservando o banco. Nao representa todas as arvores ou toda a area.",total);
    return 1;
}


#include "velocimetro.inc"

#include "controles_veiculo.inc"

#include "banco_rio.inc"
