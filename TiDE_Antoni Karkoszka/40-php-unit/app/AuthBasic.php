<?php

/**
 * Prosta klasa do jednorazowej autoryzacji użytkownika.
 */
class AuthBasic {

    /**
     * Tworzy fingerprint na podstawie user agenta.
     *
     * @param string $algo Algorytm skrótu, domyślnie SHA-256.
     * @return string
     */
    public function generateFingerprint(string $algo = 'sha256') : string {
        $agent = $_SERVER['HTTP_USER_AGENT'] ?? 'unknown-agent';
        return hash($algo, $agent);
    }

    /**
     * Generuje numeryczny kod o określonej długości.
     *
     * @param int $digits Ilość cyfr (domyślnie 6).
     * @param int $min Minimalna wartość losowania.
     * @param int $max Maksymalna wartość losowania.
     * @return string
     */
    public function buildCode(int $digits = 6, int $min = 1, int $max = 999999) : string {
        $value = random_int($min, $max);
        return sprintf('%0' . $digits . 'd', $value);
    }

    /**
     * Buduje token autoryzacyjny dla podanego użytkownika.
     *
     * @param string $email
     * @param int $id
     * @return array<string,string>
     */
    public function makeAuthToken(string $email, int $id) : array {
        return [
            'emlAuth' => $email,
            'authCode' => $this->buildCode(),
            'authDate' => date('Y-m-d'),
            'authHour' => date('H:i:s'),
            'addrIp'   => '127.0.0.1',
            'reqOs'    => 'Linux',
            'reqBrw'   => 'FF'
        ];
    }

    /**
     * Sprawdza poprawność kodu rejestracyjnego.
     *
     * @param mixed $code
     * @return bool
     */
    public function checkQuickRegCode($code) : bool {
        return (ctype_digit((string)$code) && strlen((string)$code) === 6);
    }
}
