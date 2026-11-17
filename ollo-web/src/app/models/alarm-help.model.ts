export interface AlarmHelp {
  cause: string;
  actions: string[];
}
export interface AlarmHelp {
  cause: string;
  actions: string[];
}

export const ALARM_HELP: Record<string, AlarmHelp> = {
  'TT-101_LOW': {
    cause:
      'Falta de aporte de calor, por una válvula de vapor dañada o por la válvula reguladora cerrada. También puede ser una fuga en las placas, que deja pasar agua al lado del producto y hace bajar la temperatura.',
    actions: [
      'Comprueba que se ha activado la válvula de desvío: el producto por debajo de la temperatura mínima no es válido y no puede seguir adelante.',
      'Revisa la valvulería de vapor y la presión de vapor.',
      'Revisa si hay fugas en las placas.',
    ],
  },
  'TT-101_HIGH': {
    cause:
      'Condensados acumulados en el circuito de vapor. Provocan picos en la temperatura, y alguno puede llegar a ser alto.',
    actions: [
      'Revisa los condensados del circuito de vapor (purgadores).',
      'Revisa el aporte de vapor.',
    ],
  },
  'PT-101_LOW': {
    cause:
      'Bomba de impulsión débil o averiada, o una fuga. Las tres cosas bajan el caudal de envío y, con él, la presión.',
    actions: [
      'Comprueba que la bomba está activada y sin fugas, y que el variador de la bomba funciona correctamente.',
    ],
  },
  'PT-101_HIGH': {
    cause: 'Válvulas cerradas en la salida, o suciedad por ensuciamiento de las placas.',
    actions: [
      'Comprueba la salida de producto (que las válvulas estén abiertas).',
      'Revisa el ensuciamiento de las placas.',
    ],
  },
  'FT-101_LOW': {
    cause: 'Bomba de impulsión débil o averiada, o una fuga.',
    actions: [
      'Comprueba que la bomba está activada y sin fugas, y que el variador de la bomba funciona correctamente.',
    ],
  },
  'FT-101_HIGH': {
    cause:
      'Caudal demasiado alto, con el variador de la bomba pasado de vueltas o la consigna de caudal mal puesta.',
    actions: [
      'Activa la válvula de desvío. El producto está en peligro: con el caudal pasado no se pasteuriza bien.',
      'Revisa la bomba y el variador.',
    ],
  },
  'RT-101_LOW': {
    cause:
      'Caudal demasiado alto. El tiempo de retención es volumen / caudal: a más caudal, menos retención. Variador de la bomba pasado o consigna mal puesta.',
    actions: [
      'Activa la válvula de desvío. Con la retención por debajo del mínimo, el producto no está correctamente pasteurizado y no puede seguir adelante.',
      'Revisa la bomba y el variador.',
    ],
  },
};
