<?php

use PHPUnit\Framework\TestCase;

class AuthBasicTest extends TestCase {

    private $auth;

    protected function setUp() : void {
        $this->auth = new AuthBasic();
    }

    protected function tearDown() : void {
        unset($this->auth);
    }

    public function testBuildCode() {
        $code = $this->auth->buildCode();
        $this->assertSame(6, strlen($code));

        $code = $this->auth->buildCode(8);
        $this->assertSame(8, strlen($code));
    }

    public function testMakeAuthToken() {
        $expected = [
            'emlAuth' => 'test@example.com',
            'authCode' => '131313',
            'authDate' => date('Y-m-d'),
            'authHour' => date('H:i:s'),
            'addrIp'   => '127.0.0.1',
            'reqOs'    => 'Linux',
            'reqBrw'   => 'FF'
        ];

        $result = $this->auth->makeAuthToken('test@example.com', 1);
        $result['authCode'] = '131313';

        $this->assertEquals($expected, $result);
    }

    public function testCheckQuickRegCode() {
        $this->assertTrue($this->auth->checkQuickRegCode('123456'));
        $this->assertFalse($this->auth->checkQuickRegCode('12'));
        $this->assertFalse($this->auth->checkQuickRegCode('99999999'));
        $this->assertFalse($this->auth->checkQuickRegCode('abcdef'));
    }
}
